package mir.reactions.hvac2ducts;

import java.util.Set;
import tools.vitruv.change.composite.MetamodelDescriptor;
import tools.vitruv.change.propagation.ChangePropagationSpecification;
import tools.vitruv.dsls.reactions.runtime.reactions.AbstractReactionsChangePropagationSpecification;
import tools.vitruv.dsls.reactions.runtime.routines.RoutinesFacadesProvider;
import tools.vitruv.dsls.reactions.runtime.state.ReactionExecutionState;
import tools.vitruv.dsls.reactions.runtime.structure.ReactionsImportPath;

@SuppressWarnings("all")
public class Hvac2ductsChangePropagationSpecification extends AbstractReactionsChangePropagationSpecification
        implements ChangePropagationSpecification {
    public Hvac2ductsChangePropagationSpecification() {
        super(
                MetamodelDescriptor.with(Set.of("http://vitruv.tools/methodologisttemplate/hvac")),
                MetamodelDescriptor.with(Set.of("http://vitruv.tools/methodologisttemplate/ducts")));
    }

    protected RoutinesFacadesProvider createRoutinesFacadesProvider(final ReactionExecutionState executionState) {
        return new mir.routines.hvac2ducts.Hvac2ductsRoutinesFacadesProvider(executionState);
    }

    protected void setup() {
        org.eclipse.emf.ecore.EPackage.Registry.INSTANCE.putIfAbsent(
                tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl.eNS_URI,
                tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl.eINSTANCE);
        org.eclipse.emf.ecore.EPackage.Registry.INSTANCE.putIfAbsent(
                tools.vitruv.methodologisttemplate.model.ducts.impl.DuctsPackageImpl.eNS_URI,
                tools.vitruv.methodologisttemplate.model.ducts.impl.DuctsPackageImpl.eINSTANCE);
        addReaction(new mir.reactions.hvac2ducts.AirSystemInsertedAsRootReaction(
                (executionState) -> createRoutinesFacadesProvider(executionState)
                        .getRoutinesFacade(ReactionsImportPath.fromPathString("hvac2ducts"))));
        addReaction(new mir.reactions.hvac2ducts.HvacFireDamperInsertedIntoAirSystemReaction(
                (executionState) -> createRoutinesFacadesProvider(executionState)
                        .getRoutinesFacade(ReactionsImportPath.fromPathString("hvac2ducts"))));
    }
}
