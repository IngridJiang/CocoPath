package mir.routines.io2hvac;

import java.io.File;
import java.io.IOException;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.xbase.lib.Extension;
import tools.vitruv.dsls.reactions.runtime.routines.AbstractRoutine;
import tools.vitruv.dsls.reactions.runtime.state.ReactionExecutionState;
import tools.vitruv.dsls.reactions.runtime.structure.CallHierarchyHaving;
import tools.vitruv.methodologisttemplate.model.hvac.AirSystem;
import tools.vitruv.methodologisttemplate.model.hvac.Duct;
import tools.vitruv.methodologisttemplate.model.hvac.Position;
import tools.vitruv.methodologisttemplate.model.hvac.Room;
import tools.vitruv.methodologisttemplate.model.hvac.Size;
import tools.vitruv.methodologisttemplate.model.io.AutomationSystem;

@SuppressWarnings("all")
public class CreateAndRegisterAirSystemRoutine extends AbstractRoutine {
    private CreateAndRegisterAirSystemRoutine.InputValues inputValues;

    private CreateAndRegisterAirSystemRoutine.Match.RetrievedValues retrievedValues;

    private CreateAndRegisterAirSystemRoutine.Create.CreatedValues createdValues;

    public class InputValues {
        public final AutomationSystem automationsystem;

        public InputValues(final AutomationSystem automationsystem) {
            this.automationsystem = automationsystem;
        }
    }

    private static class Match extends AbstractRoutine.Match {
        public class RetrievedValues {
            public RetrievedValues() {}
        }

        public Match(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public EObject getCorrepondenceSource1(final AutomationSystem automationsystem) {
            return automationsystem;
        }

        public CreateAndRegisterAirSystemRoutine.Match.RetrievedValues match(final AutomationSystem automationsystem)
                throws IOException {
            if (hasCorrespondingElements(
                    getCorrepondenceSource1(automationsystem), // correspondence source supplier
                    tools.vitruv.methodologisttemplate.model.hvac.AirSystem.class,
                    null, // correspondence precondition checker
                    null)) {
                return null;
            }
            return new mir.routines.io2hvac.CreateAndRegisterAirSystemRoutine.Match.RetrievedValues();
        }
    }

    private static class Create extends AbstractRoutine.Create {
        public class CreatedValues {
            public final AirSystem aRoot;

            public final Room aRoom;

            public final Size roomSz;

            public final Duct aDuct;

            public final Size ductSz;

            public final Position ductPos;

            public CreatedValues(
                    final AirSystem aRoot,
                    final Room aRoom,
                    final Size roomSz,
                    final Duct aDuct,
                    final Size ductSz,
                    final Position ductPos) {
                this.aRoot = aRoot;
                this.aRoom = aRoom;
                this.roomSz = roomSz;
                this.aDuct = aDuct;
                this.ductSz = ductSz;
                this.ductPos = ductPos;
            }
        }

        public Create(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public CreateAndRegisterAirSystemRoutine.Create.CreatedValues createElements() {
            tools.vitruv.methodologisttemplate.model.hvac.AirSystem aRoot = createObject(() -> {
                return tools.vitruv.methodologisttemplate.model.hvac.impl.HvacFactoryImpl.eINSTANCE.createAirSystem();
            });
            tools.vitruv.methodologisttemplate.model.hvac.Room aRoom = createObject(() -> {
                return tools.vitruv.methodologisttemplate.model.hvac.impl.HvacFactoryImpl.eINSTANCE.createRoom();
            });
            tools.vitruv.methodologisttemplate.model.hvac.Size roomSz = createObject(() -> {
                return tools.vitruv.methodologisttemplate.model.hvac.impl.HvacFactoryImpl.eINSTANCE.createSize();
            });
            tools.vitruv.methodologisttemplate.model.hvac.Duct aDuct = createObject(() -> {
                return tools.vitruv.methodologisttemplate.model.hvac.impl.HvacFactoryImpl.eINSTANCE.createDuct();
            });
            tools.vitruv.methodologisttemplate.model.hvac.Size ductSz = createObject(() -> {
                return tools.vitruv.methodologisttemplate.model.hvac.impl.HvacFactoryImpl.eINSTANCE.createSize();
            });
            tools.vitruv.methodologisttemplate.model.hvac.Position ductPos = createObject(() -> {
                return tools.vitruv.methodologisttemplate.model.hvac.impl.HvacFactoryImpl.eINSTANCE.createPosition();
            });
            return new CreateAndRegisterAirSystemRoutine.Create.CreatedValues(
                    aRoot, aRoom, roomSz, aDuct, ductSz, ductPos);
        }
    }

    private static class Update extends AbstractRoutine.Update {
        public Update(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public void updateModels(
                final AutomationSystem automationsystem,
                final AirSystem aRoot,
                final Room aRoom,
                final Size roomSz,
                final Duct aDuct,
                final Size ductSz,
                final Position ductPos,
                @Extension final Io2hvacRoutinesFacade _routinesFacade) {
            aRoot.setName(automationsystem.getName());
            aRoom.setName("DefaultRoom");
            roomSz.setWidth(0);
            roomSz.setHeight(0);
            roomSz.setLength(0);
            aRoom.setSize(roomSz);
            aRoot.getRooms().add(aRoom);
            ductSz.setWidth(0);
            ductSz.setHeight(0);
            ductSz.setLength(0);
            aDuct.setSize(ductSz);
            ductPos.setX(0);
            ductPos.setY(0);
            ductPos.setZ(0);
            aDuct.setId("default-duct");
            aDuct.setPosition(ductPos);
            aDuct.setLocatedIn(aRoom);
            aRoot.getDucts().add(aDuct);
            String _string = new File("").toString();
            String _plus = (_string + "example.hvac");
            this.persistProjectRelative(automationsystem, aRoot, _plus);
            this.addCorrespondenceBetween(automationsystem, aRoot);
        }
    }

    public CreateAndRegisterAirSystemRoutine(
            final Io2hvacRoutinesFacade routinesFacade,
            final ReactionExecutionState reactionExecutionState,
            final CallHierarchyHaving calledBy,
            final AutomationSystem automationsystem) {
        super(routinesFacade, reactionExecutionState, calledBy);
        this.inputValues = new CreateAndRegisterAirSystemRoutine.InputValues(automationsystem);
    }

    protected boolean executeRoutine() throws IOException {
        if (getLogger().isTraceEnabled()) {
            getLogger().trace("Called routine CreateAndRegisterAirSystemRoutine with input:");
            getLogger().trace("   inputValues.automationsystem: " + inputValues.automationsystem);
        }
        retrievedValues = new mir.routines.io2hvac.CreateAndRegisterAirSystemRoutine.Match(getExecutionState())
                .match(inputValues.automationsystem);
        if (retrievedValues == null) {
            return false;
        }
        createdValues =
                new mir.routines.io2hvac.CreateAndRegisterAirSystemRoutine.Create(getExecutionState()).createElements();
        new mir.routines.io2hvac.CreateAndRegisterAirSystemRoutine.Update(getExecutionState())
                .updateModels(
                        inputValues.automationsystem,
                        createdValues.aRoot,
                        createdValues.aRoom,
                        createdValues.roomSz,
                        createdValues.aDuct,
                        createdValues.ductSz,
                        createdValues.ductPos,
                        getRoutinesFacade());
        return true;
    }
}
