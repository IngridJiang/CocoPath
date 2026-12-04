package mir.reactions.hvac2building;

import java.util.Set;
import tools.vitruv.change.composite.MetamodelDescriptor;
import tools.vitruv.change.propagation.ChangePropagationSpecification;
import tools.vitruv.dsls.reactions.runtime.reactions.AbstractReactionsChangePropagationSpecification;
import tools.vitruv.dsls.reactions.runtime.routines.RoutinesFacadesProvider;
import tools.vitruv.dsls.reactions.runtime.state.ReactionExecutionState;
import tools.vitruv.dsls.reactions.runtime.structure.ReactionsImportPath;

@SuppressWarnings("all")
public class Hvac2buildingChangePropagationSpecification extends AbstractReactionsChangePropagationSpecification
        implements ChangePropagationSpecification {
    public Hvac2buildingChangePropagationSpecification() {
        super(
                MetamodelDescriptor.with(Set.of("http://vitruv.tools/methodologisttemplate/hvac")),
                MetamodelDescriptor.with(Set.of("http://vitruv.tools/methodologisttemplate/building")));
    }

    protected RoutinesFacadesProvider createRoutinesFacadesProvider(final ReactionExecutionState executionState) {
        return new mir.routines.hvac2building.Hvac2buildingRoutinesFacadesProvider(executionState);
    }

    protected void setup() {
        org.eclipse.emf.ecore.EPackage.Registry.INSTANCE.putIfAbsent(
                tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl.eNS_URI,
                tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl.eINSTANCE);
        org.eclipse.emf.ecore.EPackage.Registry.INSTANCE.putIfAbsent(
                tools.vitruv.methodologisttemplate.model.building.impl.BuildingPackageImpl.eNS_URI,
                tools.vitruv.methodologisttemplate.model.building.impl.BuildingPackageImpl.eINSTANCE);
        addReaction(new mir.reactions.hvac2building.AirSystemInsertedAsRootReaction(
                (executionState) -> createRoutinesFacadesProvider(executionState)
                        .getRoutinesFacade(ReactionsImportPath.fromPathString("hvac2building"))));
        addReaction(new mir.reactions.hvac2building.HvacFireDamperInsertedIntoAirSystemReaction(
                (executionState) -> createRoutinesFacadesProvider(executionState)
                        .getRoutinesFacade(ReactionsImportPath.fromPathString("hvac2building"))));
    }
}
