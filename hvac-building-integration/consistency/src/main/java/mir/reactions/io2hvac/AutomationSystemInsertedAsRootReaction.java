package mir.reactions.io2hvac;

import java.util.function.Function;
import mir.routines.io2hvac.Io2hvacRoutinesFacade;
import org.eclipse.xtext.xbase.lib.Extension;
import tools.vitruv.change.atomic.EChange;
import tools.vitruv.change.atomic.root.InsertRootEObject;
import tools.vitruv.dsls.reactions.runtime.reactions.AbstractReaction;
import tools.vitruv.dsls.reactions.runtime.routines.AbstractRoutine;
import tools.vitruv.dsls.reactions.runtime.routines.RoutinesFacade;
import tools.vitruv.dsls.reactions.runtime.state.ReactionExecutionState;
import tools.vitruv.methodologisttemplate.model.io.AutomationSystem;

@SuppressWarnings("all")
public class AutomationSystemInsertedAsRootReaction extends AbstractReaction {
    private InsertRootEObject<AutomationSystem> insertChange;

    public AutomationSystemInsertedAsRootReaction(
            final Function<ReactionExecutionState, RoutinesFacade> routinesFacadeGenerator) {
        super(routinesFacadeGenerator);
    }

    private static class Call extends AbstractRoutine.Update {
        public Call(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public void updateModels(
                final InsertRootEObject insertChange,
                final AutomationSystem newValue,
                final int index,
                @Extension final Io2hvacRoutinesFacade _routinesFacade) {
            _routinesFacade.createAndRegisterAirSystem(newValue);
        }
    }

    public boolean isCurrentChangeMatchingTrigger(final EChange change) {
        if (!(change instanceof InsertRootEObject<?>)) {
            return false;
        }

        InsertRootEObject<tools.vitruv.methodologisttemplate.model.io.AutomationSystem> _localTypedChange =
                (InsertRootEObject<tools.vitruv.methodologisttemplate.model.io.AutomationSystem>) change;
        if (!(_localTypedChange.getNewValue()
                instanceof tools.vitruv.methodologisttemplate.model.io.AutomationSystem)) {
            return false;
        }
        this.insertChange = (InsertRootEObject<tools.vitruv.methodologisttemplate.model.io.AutomationSystem>) change;
        return true;
    }

    public void executeReaction(
            final EChange change,
            final ReactionExecutionState executionState,
            final RoutinesFacade routinesFacadeUntyped) {
        mir.routines.io2hvac.Io2hvacRoutinesFacade routinesFacade =
                (mir.routines.io2hvac.Io2hvacRoutinesFacade) routinesFacadeUntyped;
        if (!isCurrentChangeMatchingTrigger(change)) {
            return;
        }
        tools.vitruv.methodologisttemplate.model.io.AutomationSystem newValue =
                (tools.vitruv.methodologisttemplate.model.io.AutomationSystem) insertChange.getNewValue();
        int index = insertChange.getIndex();
        if (getLogger().isTraceEnabled()) {
            getLogger()
                    .trace("Passed complete precondition check of Reaction "
                            + this.getClass().getName());
        }

        new mir.reactions.io2hvac.AutomationSystemInsertedAsRootReaction.Call(executionState)
                .updateModels(insertChange, newValue, index, routinesFacade);
    }
}
