package mir.routines.io2hvac;

import java.io.IOException;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.xbase.lib.Exceptions;
import org.eclipse.xtext.xbase.lib.Extension;
import org.eclipse.xtext.xbase.lib.IterableExtensions;
import tools.vitruv.dsls.reactions.runtime.routines.AbstractRoutine;
import tools.vitruv.dsls.reactions.runtime.state.ReactionExecutionState;
import tools.vitruv.dsls.reactions.runtime.structure.CallHierarchyHaving;
import tools.vitruv.methodologisttemplate.consistency.SymbolicHooks;
import tools.vitruv.methodologisttemplate.model.hvac.AirSystem;
import tools.vitruv.methodologisttemplate.model.hvac.Duct;
import tools.vitruv.methodologisttemplate.model.hvac.Position;
import tools.vitruv.methodologisttemplate.model.hvac.Room;
import tools.vitruv.methodologisttemplate.model.hvac.Size;
import tools.vitruv.methodologisttemplate.model.io.AutomationSystem;
import tools.vitruv.methodologisttemplate.model.io.FireDamper;

@SuppressWarnings("all")
public class CreateAndInsertFireDamperRoutine extends AbstractRoutine {
    private CreateAndInsertFireDamperRoutine.InputValues inputValues;

    private CreateAndInsertFireDamperRoutine.Match.RetrievedValues retrievedValues;

    private CreateAndInsertFireDamperRoutine.Create.CreatedValues createdValues;

    public class InputValues {
        public final AutomationSystem automationsystem;

        public final FireDamper firedamper;

        public InputValues(final AutomationSystem automationsystem, final FireDamper firedamper) {
            this.automationsystem = automationsystem;
            this.firedamper = firedamper;
        }
    }

    private static class Match extends AbstractRoutine.Match {
        public class RetrievedValues {
            public final AirSystem mRoot;

            public RetrievedValues(final AirSystem mRoot) {
                this.mRoot = mRoot;
            }
        }

        public Match(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public EObject getCorrepondenceSource1(final AutomationSystem automationsystem, final FireDamper firedamper) {
            return firedamper;
        }

        public EObject getCorrepondenceSourceMRoot(
                final AutomationSystem automationsystem, final FireDamper firedamper) {
            return automationsystem;
        }

        public CreateAndInsertFireDamperRoutine.Match.RetrievedValues match(
                final AutomationSystem automationsystem, final FireDamper firedamper) throws IOException {
            if (hasCorrespondingElements(
                    getCorrepondenceSource1(automationsystem, firedamper), // correspondence source supplier
                    tools.vitruv.methodologisttemplate.model.hvac.FireDamper.class,
                    null, // correspondence precondition checker
                    null)) {
                return null;
            }
            tools.vitruv.methodologisttemplate.model.hvac.AirSystem mRoot = getCorrespondingElement(
                    getCorrepondenceSourceMRoot(automationsystem, firedamper), // correspondence source supplier
                    tools.vitruv.methodologisttemplate.model.hvac.AirSystem.class,
                    null, // correspondence precondition checker
                    null,
                    false // asserted
                    );
            if (mRoot == null) {
                return null;
            }
            return new mir.routines.io2hvac.CreateAndInsertFireDamperRoutine.Match.RetrievedValues(mRoot);
        }
    }

    private static class Create extends AbstractRoutine.Create {
        public class CreatedValues {
            public final tools.vitruv.methodologisttemplate.model.hvac.FireDamper hfireDamper;

            public final Position position;

            public CreatedValues(
                    final tools.vitruv.methodologisttemplate.model.hvac.FireDamper hfireDamper,
                    final Position position) {
                this.hfireDamper = hfireDamper;
                this.position = position;
            }
        }

        public Create(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public CreateAndInsertFireDamperRoutine.Create.CreatedValues createElements() {
            tools.vitruv.methodologisttemplate.model.hvac.FireDamper hfireDamper = createObject(() -> {
                return tools.vitruv.methodologisttemplate.model.hvac.impl.HvacFactoryImpl.eINSTANCE.createFireDamper();
            });
            tools.vitruv.methodologisttemplate.model.hvac.Position position = createObject(() -> {
                return tools.vitruv.methodologisttemplate.model.hvac.impl.HvacFactoryImpl.eINSTANCE.createPosition();
            });
            return new CreateAndInsertFireDamperRoutine.Create.CreatedValues(hfireDamper, position);
        }
    }

    private static class Update extends AbstractRoutine.Update {
        public Update(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public void updateModels(
                final AutomationSystem automationsystem,
                final FireDamper firedamper,
                final AirSystem mRoot,
                final tools.vitruv.methodologisttemplate.model.hvac.FireDamper hfireDamper,
                final Position position,
                @Extension final Io2hvacRoutinesFacade _routinesFacade) {
            final Duct chosenDuct = IterableExtensions.<Duct>head(mRoot.getDucts());
            final Size ductSize = chosenDuct.getSize();
            final Position ductPos = chosenDuct.getPosition();
            final Room room = IterableExtensions.<Room>head(mRoot.getRooms());
            final Size roomSize = room.getSize();
            final String X_MSG = "Enter X-coordinate of the Fire Damper";
            final String Y_MSG = "Enter Y-coordinate of the Fire Damper";
            final String Z_MSG = "Enter Z-coordinate of the Fire Damper";
            String xInput = this.executionState
                    .getUserInteractor()
                    .getTextInputDialogBuilder()
                    .message(X_MSG)
                    .startInteraction();
            String yInput = this.executionState
                    .getUserInteractor()
                    .getTextInputDialogBuilder()
                    .message(Y_MSG)
                    .startInteraction();
            String zInput = this.executionState
                    .getUserInteractor()
                    .getTextInputDialogBuilder()
                    .message(Z_MSG)
                    .startInteraction();
            int xVal = 0;
            int yVal = 0;
            int zVal = 0;
            // [CocoPath, hand-edited] x is the symbolic user input. Domain [-1, room.length + 1] also
            // covers the two out-of-room cases. Each evaluated comparison of the && chain records the
            // branch taken; the value written to hvac::Position.x keeps the taint tag (hop 1 -> hop 2).
            try {
                final int parsedX = Integer.parseInt(xInput);
                final Integer Val = SymbolicHooks.makeSymbolicInt(
                        "CreateAndInsertFireDamperRoutine:execute:fireDamperX_" + firedamper.getId(),
                        parsedX,
                        -1,
                        roomSize.getLength() + 1);
                // X-axis domain: x >= 0 AND x <= roomSize.length AND x >= ductPos.x AND x <= (ductPos.x +
                // ductSize.length)
                if (SymbolicHooks.branch(Val, "GE", 0)
                        && SymbolicHooks.branch(Val, "LE", roomSize.getLength())
                        && SymbolicHooks.branch(Val, "GE", ductPos.getX())
                        && SymbolicHooks.branch(Val, "LE", ductPos.getX() + ductSize.getLength())) {
                    xVal = Val;
                }
            } catch (final Throwable _t) {
                if (_t instanceof Exception) {
                } else {
                    throw Exceptions.sneakyThrow(_t);
                }
            }
            try {
                final int Val = Integer.parseInt(yInput);
                if (((((Val >= 0) && (Val <= roomSize.getWidth())) && (Val >= ductPos.getY()))
                        && (Val <= (ductPos.getY() + ductSize.getWidth())))) {
                    yVal = Val;
                }
            } catch (final Throwable _t) {
                if (_t instanceof Exception) {
                } else {
                    throw Exceptions.sneakyThrow(_t);
                }
            }
            try {
                final int Val = Integer.parseInt(zInput);
                if (((((Val >= 0) && (Val <= roomSize.getHeight())) && (Val >= ductPos.getZ()))
                        && (Val <= (ductPos.getZ() + ductSize.getHeight())))) {
                    zVal = Val;
                }
            } catch (final Throwable _t) {
                if (_t instanceof Exception) {
                } else {
                    throw Exceptions.sneakyThrow(_t);
                }
            }
            position.setX(xVal);
            position.setY(yVal);
            position.setZ(zVal);
            hfireDamper.setId(firedamper.getId());
            hfireDamper.setPosition(position);
            hfireDamper.setInstalledIn(chosenDuct);
            mRoot.getComponents().add(hfireDamper);
            this.addCorrespondenceBetween(firedamper, hfireDamper);
        }
    }

    public CreateAndInsertFireDamperRoutine(
            final Io2hvacRoutinesFacade routinesFacade,
            final ReactionExecutionState reactionExecutionState,
            final CallHierarchyHaving calledBy,
            final AutomationSystem automationsystem,
            final FireDamper firedamper) {
        super(routinesFacade, reactionExecutionState, calledBy);
        this.inputValues = new CreateAndInsertFireDamperRoutine.InputValues(automationsystem, firedamper);
    }

    protected boolean executeRoutine() throws IOException {
        if (getLogger().isTraceEnabled()) {
            getLogger().trace("Called routine CreateAndInsertFireDamperRoutine with input:");
            getLogger().trace("   inputValues.automationsystem: " + inputValues.automationsystem);
            getLogger().trace("   inputValues.firedamper: " + inputValues.firedamper);
        }
        retrievedValues = new mir.routines.io2hvac.CreateAndInsertFireDamperRoutine.Match(getExecutionState())
                .match(inputValues.automationsystem, inputValues.firedamper);
        if (retrievedValues == null) {
            return false;
        }
        createdValues =
                new mir.routines.io2hvac.CreateAndInsertFireDamperRoutine.Create(getExecutionState()).createElements();
        new mir.routines.io2hvac.CreateAndInsertFireDamperRoutine.Update(getExecutionState())
                .updateModels(
                        inputValues.automationsystem,
                        inputValues.firedamper,
                        retrievedValues.mRoot,
                        createdValues.hfireDamper,
                        createdValues.position,
                        getRoutinesFacade());
        return true;
    }
}
