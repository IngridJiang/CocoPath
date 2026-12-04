package tools.vitruv.methodologisttemplate.vsum;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import mir.reactions.hvac2building.Hvac2buildingChangePropagationSpecification;
import mir.reactions.io2hvac.Io2hvacChangePropagationSpecification;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.XMLResource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import tools.vitruv.change.propagation.ChangePropagationMode;
import tools.vitruv.change.testutils.TestUserInteraction;
import tools.vitruv.framework.views.CommittableView;
import tools.vitruv.framework.views.View;
import tools.vitruv.framework.views.ViewTypeFactory;
import tools.vitruv.framework.vsum.VirtualModel;
import tools.vitruv.framework.vsum.VirtualModelBuilder;
import tools.vitruv.framework.vsum.internal.InternalVirtualModel;
import tools.vitruv.methodologisttemplate.model.building.Building;
import tools.vitruv.methodologisttemplate.model.building.BuildingPackage;
import tools.vitruv.methodologisttemplate.model.building.FireWall;
import tools.vitruv.methodologisttemplate.model.hvac.AirSystem;
import tools.vitruv.methodologisttemplate.model.hvac.Duct;
import tools.vitruv.methodologisttemplate.model.hvac.HvacPackage;
import tools.vitruv.methodologisttemplate.model.hvac.Room;
import tools.vitruv.methodologisttemplate.model.io.AutomationSystem;
import tools.vitruv.methodologisttemplate.model.io.FireDamper;
import tools.vitruv.methodologisttemplate.model.io.IoFactory;
import tools.vitruv.methodologisttemplate.model.io.IoPackage;

/**
 * Entry point for the io -> hvac -> building case study.
 *
 * <p>One user interaction (x-coordinate of a fire damper, asked by io2hvac) is propagated transitively:
 * io2hvac checks x against room and duct and writes it to hvac::Position.x; hvac2building reads it and
 * creates a building::WallPenetration (x inside the fire wall) or a building::ComplianceIssue.
 *
 * <p>Fixed scenario: room 1000 x 1000 x 1000, duct x in [100, 700], fire wall x in [400, 420];
 * y and z are concrete (50, 50).
 */
public class Test {

    public static final int ROOM_SIZE = 1000;
    public static final int DUCT_X = 100;
    public static final int DUCT_LENGTH = 600;
    public static final int WALL_X = 400;
    public static final int WALL_THICKNESS = 20;

    static {
        IoPackage.eINSTANCE.eClass();
        HvacPackage.eINSTANCE.eClass();
        BuildingPackage.eINSTANCE.eClass();
        Map<String, Object> factories = Resource.Factory.Registry.INSTANCE.getExtensionToFactoryMap();
        for (String ext : List.of("io", "hvac", "building", "xmi")) {
            factories.put(ext, new XMIResourceFactoryImpl());
        }
    }

    /**
     * Inserts one io::FireDamper; the user input for its x-coordinate is {@code x}.
     *
     * @return "WallPenetration" or "ComplianceIssue", read back from the building model
     */
    public String insertFireDamper(Path projectDir, int x) {
        TestUserInteraction ui = new TestUserInteraction();
        ui.addNextTextInput(Integer.toString(x));
        ui.addNextTextInput("50");
        ui.addNextTextInput("50");

        InternalVirtualModel vsum = new VirtualModelBuilder()
                .withStorageFolder(projectDir)
                .withUserInteractorForResultProvider(new TestUserInteraction.ResultProvider(ui))
                .withChangePropagationSpecifications(
                        new Io2hvacChangePropagationSpecification(), new Hvac2buildingChangePropagationSpecification())
                .buildAndInitialize();
        vsum.setChangePropagationMode(ChangePropagationMode.TRANSITIVE_CYCLIC);

        // 1. io root -> hvac AirSystem -> building Building (transitive, no interaction)
        registerIoAutomationSystem(vsum, projectDir);
        // 2. constraints of both target domains, set before the interaction
        defineRoomAndDuct(vsum);
        defineFireWall(vsum);
        // 3. one user interaction, propagated io -> hvac -> building
        insertIoFireDamper(vsum);

        Building building = getDefaultView(vsum, List.of(Building.class))
                .getRootObjects(Building.class)
                .iterator()
                .next();
        int penetrations = building.getWalls().stream()
                .mapToInt(w -> w.getPenetrations().size())
                .sum();
        String outcome =
                penetrations > 0 ? "WallPenetration" : (building.getIssues().isEmpty() ? "None" : "ComplianceIssue");
        System.out.println("[HvacTest] input x = " + x + " -> building outcome: " + outcome);

        try {
            Path outDir = projectDir.resolve("galette-test-output");
            mergeAndSave(vsum, outDir, "vsum-output.xmi");
            Files.writeString(outDir.resolve("outcome.txt"), "x=" + x + " outcome=" + outcome + System.lineSeparator());
        } catch (IOException e) {
            throw new RuntimeException("Could not persist VSUM result", e);
        }
        return outcome;
    }

    /* ------------------------------------------------- helpers ------------------------------------------------- */

    private void registerIoAutomationSystem(VirtualModel vsum, Path projectDir) {
        try {
            Files.createDirectories(projectDir);
        } catch (IOException e) {
            // directory exists
        }
        CommittableView view =
                getDefaultView(vsum, List.of(AutomationSystem.class)).withChangeDerivingTrait();
        modifyView(view, v -> {
            AutomationSystem system = IoFactory.eINSTANCE.createAutomationSystem();
            system.setName("Plant");
            v.registerRoot(
                    system, URI.createFileURI(projectDir.resolve("example.io").toString()));
        });
    }

    private void defineRoomAndDuct(VirtualModel vsum) {
        CommittableView view = getDefaultView(vsum, List.of(AirSystem.class)).withChangeDerivingTrait();
        modifyView(view, v -> {
            AirSystem air = v.getRootObjects(AirSystem.class).iterator().next();
            Room room = air.getRooms().get(0);
            room.getSize().setWidth(ROOM_SIZE);
            room.getSize().setHeight(ROOM_SIZE);
            room.getSize().setLength(ROOM_SIZE);
            Duct duct = air.getDucts().get(0);
            duct.getSize().setWidth(100);
            duct.getSize().setHeight(100);
            duct.getSize().setLength(DUCT_LENGTH);
            duct.getPosition().setX(DUCT_X);
            duct.getPosition().setY(0);
            duct.getPosition().setZ(0);
        });
    }

    private void defineFireWall(VirtualModel vsum) {
        CommittableView view = getDefaultView(vsum, List.of(Building.class)).withChangeDerivingTrait();
        modifyView(view, v -> {
            FireWall wall = v.getRootObjects(Building.class)
                    .iterator()
                    .next()
                    .getWalls()
                    .get(0);
            wall.setPositionX(WALL_X);
            wall.setThickness(WALL_THICKNESS);
        });
    }

    private void insertIoFireDamper(VirtualModel vsum) {
        CommittableView view =
                getDefaultView(vsum, List.of(AutomationSystem.class)).withChangeDerivingTrait();
        modifyView(view, v -> {
            FireDamper fd = IoFactory.eINSTANCE.createFireDamper();
            fd.setId("fd1");
            v.getRootObjects(AutomationSystem.class)
                    .iterator()
                    .next()
                    .getComponents()
                    .add(fd);
        });
    }

    private View getDefaultView(VirtualModel vsum, Collection<Class<?>> rootTypes) {
        var selector = vsum.createSelector(ViewTypeFactory.createIdentityMappingViewType("default"));
        selector.getSelectableElements().stream()
                .filter(e -> rootTypes.stream().anyMatch(t -> t.isInstance(e)))
                .forEach(e -> selector.setSelected(e, true));
        return selector.createView();
    }

    private void modifyView(CommittableView view, Consumer<CommittableView> change) {
        change.accept(view);
        view.commitChanges();
    }

    private static void mergeAndSave(InternalVirtualModel vm, Path outDir, String fileName) throws IOException {
        Files.createDirectories(outDir);
        ResourceSet rs = new ResourceSetImpl();
        Resource merged =
                rs.createResource(URI.createFileURI(outDir.resolve(fileName).toString()));
        for (Resource src : vm.getViewSourceModels()) {
            for (EObject obj : src.getContents()) {
                merged.getContents().add(EcoreUtil.copy(obj));
            }
        }
        merged.save(Map.of(
                XMLResource.OPTION_ENCODING, "UTF-8",
                XMLResource.OPTION_FORMATTED, Boolean.TRUE,
                XMLResource.OPTION_SCHEMA_LOCATION, Boolean.TRUE));
    }
}
