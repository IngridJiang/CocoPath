package mir.routines.hvac2ducts;

import java.io.File;
import java.io.IOException;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.xbase.lib.Extension;
import tools.vitruv.dsls.reactions.runtime.routines.AbstractRoutine;
import tools.vitruv.dsls.reactions.runtime.state.ReactionExecutionState;
import tools.vitruv.dsls.reactions.runtime.structure.CallHierarchyHaving;
import tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork;
import tools.vitruv.methodologisttemplate.model.hvac.AirSystem;

@SuppressWarnings("all")
public class CreateAndRegisterDuctNetworkRoutine extends AbstractRoutine {
    private CreateAndRegisterDuctNetworkRoutine.InputValues inputValues;

    private CreateAndRegisterDuctNetworkRoutine.Match.RetrievedValues retrievedValues;

    private CreateAndRegisterDuctNetworkRoutine.Create.CreatedValues createdValues;

    public class InputValues {
        public final AirSystem airSystem;

        public InputValues(final AirSystem airSystem) {
            this.airSystem = airSystem;
        }
    }

    private static class Match extends AbstractRoutine.Match {
        public class RetrievedValues {
            public RetrievedValues() {}
        }

        public Match(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public EObject getCorrepondenceSource1(final AirSystem airSystem) {
            return airSystem;
        }

        public CreateAndRegisterDuctNetworkRoutine.Match.RetrievedValues match(final AirSystem airSystem)
                throws IOException {
            if (hasCorrespondingElements(
                    getCorrepondenceSource1(airSystem), // correspondence source supplier
                    tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork.class,
                    null, // correspondence precondition checker
                    null)) {
                return null;
            }
            return new mir.routines.hvac2ducts.CreateAndRegisterDuctNetworkRoutine.Match.RetrievedValues();
        }
    }

    private static class Create extends AbstractRoutine.Create {
        public class CreatedValues {
            public final DuctNetwork network;

            public CreatedValues(final DuctNetwork network) {
                this.network = network;
            }
        }

        public Create(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public CreateAndRegisterDuctNetworkRoutine.Create.CreatedValues createElements() {
            tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork network = createObject(() -> {
                return tools.vitruv.methodologisttemplate.model.ducts.impl.DuctsFactoryImpl.eINSTANCE
                        .createDuctNetwork();
            });
            return new CreateAndRegisterDuctNetworkRoutine.Create.CreatedValues(network);
        }
    }

    private static class Update extends AbstractRoutine.Update {
        public Update(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public void updateModels(
                final AirSystem airSystem,
                final DuctNetwork network,
                @Extension final Hvac2ductsRoutinesFacade _routinesFacade) {
            network.setName(airSystem.getName());
            String _string = new File("").toString();
            String _plus = (_string + "example.ducts");
            this.persistProjectRelative(airSystem, network, _plus);
            this.addCorrespondenceBetween(airSystem, network);
        }
    }

    public CreateAndRegisterDuctNetworkRoutine(
            final Hvac2ductsRoutinesFacade routinesFacade,
            final ReactionExecutionState reactionExecutionState,
            final CallHierarchyHaving calledBy,
            final AirSystem airSystem) {
        super(routinesFacade, reactionExecutionState, calledBy);
        this.inputValues = new CreateAndRegisterDuctNetworkRoutine.InputValues(airSystem);
    }

    protected boolean executeRoutine() throws IOException {
        if (getLogger().isTraceEnabled()) {
            getLogger().trace("Called routine CreateAndRegisterDuctNetworkRoutine with input:");
            getLogger().trace("   inputValues.airSystem: " + inputValues.airSystem);
        }
        retrievedValues = new mir.routines.hvac2ducts.CreateAndRegisterDuctNetworkRoutine.Match(getExecutionState())
                .match(inputValues.airSystem);
        if (retrievedValues == null) {
            return false;
        }
        createdValues = new mir.routines.hvac2ducts.CreateAndRegisterDuctNetworkRoutine.Create(getExecutionState())
                .createElements();
        new mir.routines.hvac2ducts.CreateAndRegisterDuctNetworkRoutine.Update(getExecutionState())
                .updateModels(inputValues.airSystem, createdValues.network, getRoutinesFacade());
        return true;
    }
}
