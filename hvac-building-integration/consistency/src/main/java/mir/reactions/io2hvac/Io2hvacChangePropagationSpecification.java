package mir.reactions.io2hvac;

import java.util.Set;
import tools.vitruv.change.composite.MetamodelDescriptor;
import tools.vitruv.change.propagation.ChangePropagationSpecification;
import tools.vitruv.dsls.reactions.runtime.reactions.AbstractReactionsChangePropagationSpecification;
import tools.vitruv.dsls.reactions.runtime.routines.RoutinesFacadesProvider;
import tools.vitruv.dsls.reactions.runtime.state.ReactionExecutionState;
import tools.vitruv.dsls.reactions.runtime.structure.ReactionsImportPath;

@SuppressWarnings("all")
public class Io2hvacChangePropagationSpecification extends AbstractReactionsChangePropagationSpecification
        implements ChangePropagationSpecification {
    public Io2hvacChangePropagationSpecification() {
        super(
                MetamodelDescriptor.with(Set.of("http://vitruv.tools/methodologisttemplate/io")),
                MetamodelDescriptor.with(Set.of("http://vitruv.tools/methodologisttemplate/hvac")));
    }

    protected RoutinesFacadesProvider createRoutinesFacadesProvider(final ReactionExecutionState executionState) {
        return new mir.routines.io2hvac.Io2hvacRoutinesFacadesProvider(executionState);
    }

    protected void setup() {
        org.eclipse.emf.ecore.EPackage.Registry.INSTANCE.putIfAbsent(
                tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl.eNS_URI,
                tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl.eINSTANCE);
        org.eclipse.emf.ecore.EPackage.Registry.INSTANCE.putIfAbsent(
                tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl.eNS_URI,
                tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl.eINSTANCE);
        addReaction(new mir.reactions.io2hvac.AutomationSystemInsertedAsRootReaction(
                (executionState) -> createRoutinesFacadesProvider(executionState)
                        .getRoutinesFacade(ReactionsImportPath.fromPathString("io2hvac"))));
        addReaction(new mir.reactions.io2hvac.FireDamperInsertedIntoAutomationSystemReaction(
                (executionState) -> createRoutinesFacadesProvider(executionState)
                        .getRoutinesFacade(ReactionsImportPath.fromPathString("io2hvac"))));
    }
}
