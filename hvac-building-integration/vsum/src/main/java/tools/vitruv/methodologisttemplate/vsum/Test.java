package tools.vitruv.methodologisttemplate.vsum;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import mir.reactions.hvac2ducts.Hvac2ductsChangePropagationSpecification;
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
import tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement;
import tools.vitruv.methodologisttemplate.model.ducts.DuctKind;
import tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork;
import tools.vitruv.methodologisttemplate.model.ducts.DuctSegment;
import tools.vitruv.methodologisttemplate.model.ducts.DuctsFactory;
import tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage;
import tools.vitruv.methodologisttemplate.model.ducts.FireWall;
import tools.vitruv.methodologisttemplate.model.ducts.Room;
import tools.vitruv.methodologisttemplate.model.hvac.AirSystem;
import tools.vitruv.methodologisttemplate.model.hvac.Duct;
import tools.vitruv.methodologisttemplate.model.hvac.HvacPackage;
import tools.vitruv.methodologisttemplate.model.io.AutomationSystem;
import tools.vitruv.methodologisttemplate.model.io.FireDamper;
import tools.vitruv.methodologisttemplate.model.io.IoFactory;
import tools.vitruv.methodologisttemplate.model.io.IoPackage;

/**
 * Entry point for the io -> hvac -> ducts case study.
 *
 * <p>One io::FireDamper insertion is propagated transitively. io2hvac asks for the x-coordinate, checks it
 * against room and duct of the hvac model and writes it to hvac::Position.x. hvac2ducts reads it and places
 * the damper in the duct network (installation view): it must sit at a fire wall, in a duct that is not a
 * smoke extraction duct and has no damper at that wall yet. If no duct runs there, hvac2ducts asks a second
 * question: extend the nearest compatible duct (0) or lay a new duct from the room border to an outlet (1).
 *
 * <p>The hvac model is the same in every scenario (room 1000, hvac duct [100, 700]); y and z are concrete
 * (50, 50). The duct network differs per scenario (see {@link #SCENARIOS}); rooms lie between the fire walls.
 * Each scenario has 4 fire walls with W3 outside every segment, so the paths have the same structure and
 * only the outcomes differ:
 *
 * <pre>
 *   baseline     walls 200, 300, 450, 600 (thickness 20)
 *                S1 supply air [100,380], damper fd0 at W1;  S2 smoke extraction [520,700]
 *   smoke-first  walls as baseline
 *                S1 smoke extraction [100,380];  S2 supply air [520,700]
 *   tight        walls 200, 300, 450, 490 (room between W3 and W4 too short for an outlet)
 *                S1 exhaust air [100,340], damper fd0 at W2 (110 from W3, too far to merge);
 *                S2 exhaust air [480,700]
 * </pre>
 */
public class Test {

    public static final int ROOM_SIZE = 1000;
    public static final int DUCT_X = 100;
    public static final int DUCT_LENGTH = 600;
    public static final int WALL_THICKNESS = 20;

    /** Duct segment of a scenario; {@code occupiedWall} is the index of the wall with damper fd0, or -1. */
    public static final class SegmentSpec {
        final String id;
        final DuctKind kind;
        final int startX;
        final int endX;
        final int occupiedWall;

        SegmentSpec(String id, DuctKind kind, int startX, int endX, int occupiedWall) {
            this.id = id;
            this.kind = kind;
            this.startX = startX;
            this.endX = endX;
            this.occupiedWall = occupiedWall;
        }
    }

    /** Duct network layout: fire wall positions (x) and segments. */
    public static final class Scenario {
        final String name;
        final int[] wallX;
        final List<SegmentSpec> segments;

        Scenario(String name, int[] wallX, List<SegmentSpec> segments) {
            this.name = name;
            this.wallX = wallX;
            this.segments = segments;
        }
    }

    public static final List<Scenario> SCENARIOS = List.of(
            new Scenario(
                    "baseline",
                    new int[] {200, 300, 450, 600},
                    List.of(
                            new SegmentSpec("S1", DuctKind.SUPPLY_AIR, 100, 380, 0),
                            new SegmentSpec("S2", DuctKind.SMOKE_EXTRACTION, 520, 700, -1))),
            new Scenario(
                    "smoke-first",
                    new int[] {200, 300, 450, 600},
                    List.of(
                            new SegmentSpec("S1", DuctKind.SMOKE_EXTRACTION, 100, 380, -1),
                            new SegmentSpec("S2", DuctKind.SUPPLY_AIR, 520, 700, -1))),
            new Scenario(
                    "tight",
                    new int[] {200, 300, 450, 490},
                    List.of(
                            new SegmentSpec("S1", DuctKind.EXHAUST_AIR, 100, 340, 1),
                            new SegmentSpec("S2", DuctKind.EXHAUST_AIR, 480, 700, -1))));

    /** Scenario names in {@link #SCENARIOS} order (used by the exploration driver via reflection). */
    public static List<String> scenarioNames() {
        return SCENARIOS.stream().map(s -> s.name).toList();
    }

    private static Scenario scenario(String name) {
        return SCENARIOS.stream()
                .filter(s -> s.name.equals(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown scenario " + name));
    }

    static {
        IoPackage.eINSTANCE.eClass();
        HvacPackage.eINSTANCE.eClass();
        DuctsPackage.eINSTANCE.eClass();
        Map<String, Object> factories = Resource.Factory.Registry.INSTANCE.getExtensionToFactoryMap();
        for (String ext : List.of("io", "hvac", "ducts", "xmi")) {
            factories.put(ext, new XMIResourceFactoryImpl());
        }
    }

    /** Inserts one io::FireDamper in the baseline scenario. */
    public String insertFireDamper(Path projectDir, int x, int ductChoice) {
        return insertFireDamper(projectDir, "baseline", x, ductChoice);
    }

    /**
     * Inserts one io::FireDamper.
     *
     * @param scenarioName duct network layout, one of {@link #scenarioNames()}
     * @param x user input for the x-coordinate (asked by io2hvac)
     * @param ductChoice user input for the new-duct question (asked by hvac2ducts only if no duct runs at x)
     * @return outcome read back from the duct network
     */
    public String insertFireDamper(Path projectDir, String scenarioName, int x, int ductChoice) {
        Scenario scenario = scenario(scenarioName);
        TestUserInteraction ui = new TestUserInteraction();
        ui.addNextTextInput(Integer.toString(x));
        ui.addNextTextInput("50");
        ui.addNextTextInput("50");
        ui.addNextTextInput(Integer.toString(ductChoice));

        InternalVirtualModel vsum = new VirtualModelBuilder()
                .withStorageFolder(projectDir)
                .withUserInteractorForResultProvider(new TestUserInteraction.ResultProvider(ui))
                .withChangePropagationSpecifications(
                        new Io2hvacChangePropagationSpecification(), new Hvac2ductsChangePropagationSpecification())
                .buildAndInitialize();
        vsum.setChangePropagationMode(ChangePropagationMode.TRANSITIVE_CYCLIC);

        // 1. io root -> hvac AirSystem -> ducts DuctNetwork (transitive, no interaction)
        registerIoAutomationSystem(vsum, projectDir);
        // 2. constraints of both target domains, set before the interaction
        defineRoomAndDuct(vsum);
        defineDuctNetwork(vsum, scenario);
        // 3. user interaction(s), propagated io -> hvac -> ducts
        insertIoFireDamper(vsum);

        DuctNetwork network = getDefaultView(vsum, List.of(DuctNetwork.class))
                .getRootObjects(DuctNetwork.class)
                .iterator()
                .next();
        String outcome = outcome(network, "fd1");
        System.out.println("[HvacTest] scenario " + scenarioName + ", input x = " + x + ", ductChoice = " + ductChoice
                + " -> ducts outcome: " + outcome);

        try {
            Path outDir = projectDir.resolve("galette-test-output");
            mergeAndSave(vsum, outDir, "vsum-output.xmi");
            Files.writeString(
                    outDir.resolve("outcome.txt"),
                    "scenario=" + scenarioName + " x=" + x + " ductChoice=" + ductChoice + " outcome=" + outcome
                            + System.lineSeparator());
        } catch (IOException e) {
            throw new RuntimeException("Could not persist VSUM result", e);
        }
        return outcome;
    }

    /** DamperInExistingDuct, DamperInMergedDuct, DamperInNewDuct, or "ComplianceIssue: message". */
    private static String outcome(DuctNetwork network, String damperId) {
        for (DuctSegment segment : network.getSegments()) {
            for (DamperPlacement placement : segment.getDampers()) {
                if (damperId.equals(placement.getHvacElementId())) {
                    if (!segment.getId().equals("seg-" + damperId)) {
                        return "DamperInExistingDuct";
                    }
                    return segment.getConnectedTo().isEmpty() ? "DamperInNewDuct" : "DamperInMergedDuct";
                }
            }
        }
        return network.getIssues().stream()
                .filter(i -> damperId.equals(i.getElementId()))
                .map(i -> "ComplianceIssue: " + i.getMessage())
                .findFirst()
                .orElse("None");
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
            tools.vitruv.methodologisttemplate.model.hvac.Room room =
                    air.getRooms().get(0);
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

    private void defineDuctNetwork(VirtualModel vsum, Scenario scenario) {
        CommittableView view = getDefaultView(vsum, List.of(DuctNetwork.class)).withChangeDerivingTrait();
        modifyView(view, v -> {
            DuctNetwork network = v.getRootObjects(DuctNetwork.class).iterator().next();
            DuctsFactory f = DuctsFactory.eINSTANCE;

            int[] wallX = scenario.wallX;
            int roomStart = 0;
            for (int i = 0; i < wallX.length; i++) {
                FireWall wall = f.createFireWall();
                wall.setId("W" + (i + 1));
                wall.setPositionX(wallX[i]);
                wall.setThickness(WALL_THICKNESS);
                network.getFireWalls().add(wall);
                network.getRooms().add(room(f, "R" + (i + 1), roomStart, wallX[i]));
                roomStart = wallX[i] + WALL_THICKNESS;
            }
            network.getRooms().add(room(f, "R" + (wallX.length + 1), roomStart, ROOM_SIZE));

            for (SegmentSpec spec : scenario.segments) {
                DuctSegment segment = segment(f, spec.id, spec.kind, spec.startX, spec.endX);
                if (spec.occupiedWall >= 0) {
                    DamperPlacement existing = f.createDamperPlacement();
                    existing.setHvacElementId("fd0");
                    existing.setX(wallX[spec.occupiedWall] + WALL_THICKNESS / 2);
                    existing.setWall(network.getFireWalls().get(spec.occupiedWall));
                    segment.getDampers().add(existing);
                }
                network.getSegments().add(segment);
            }
        });
    }

    private static Room room(DuctsFactory f, String name, int startX, int endX) {
        Room room = f.createRoom();
        room.setName(name);
        room.setStartX(startX);
        room.setEndX(endX);
        return room;
    }

    private static DuctSegment segment(DuctsFactory f, String id, DuctKind kind, int startX, int endX) {
        DuctSegment segment = f.createDuctSegment();
        segment.setId(id);
        segment.setKind(kind);
        segment.setStartX(startX);
        segment.setEndX(endX);
        return segment;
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
