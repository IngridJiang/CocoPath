package mir.reactions.hvac2building;

import java.util.function.Function;
import mir.routines.hvac2building.Hvac2buildingRoutinesFacade;
import org.eclipse.xtext.xbase.lib.Extension;
import tools.vitruv.change.atomic.EChange;
import tools.vitruv.change.atomic.root.InsertRootEObject;
import tools.vitruv.dsls.reactions.runtime.reactions.AbstractReaction;
import tools.vitruv.dsls.reactions.runtime.routines.AbstractRoutine;
import tools.vitruv.dsls.reactions.runtime.routines.RoutinesFacade;
import tools.vitruv.dsls.reactions.runtime.state.ReactionExecutionState;
import tools.vitruv.methodologisttemplate.model.hvac.AirSystem;

@SuppressWarnings("all")
public class AirSystemInsertedAsRootReaction extends AbstractReaction {
    private InsertRootEObject<AirSystem> insertChange;

    public AirSystemInsertedAsRootReaction(
            final Function<ReactionExecutionState, RoutinesFacade> routinesFacadeGenerator) {
        super(routinesFacadeGenerator);
    }

    private static class Call extends AbstractRoutine.Update {
        public Call(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public void updateModels(
                final InsertRootEObject insertChange,
                final AirSystem newValue,
                final int index,
                @Extension final Hvac2buildingRoutinesFacade _routinesFacade) {
            _routinesFacade.createAndRegisterBuilding(newValue);
        }
    }

    public boolean isCurrentChangeMatchingTrigger(final EChange change) {
        if (!(change instanceof InsertRootEObject<?>)) {
            return false;
        }

        InsertRootEObject<tools.vitruv.methodologisttemplate.model.hvac.AirSystem> _localTypedChange =
                (InsertRootEObject<tools.vitruv.methodologisttemplate.model.hvac.AirSystem>) change;
        if (!(_localTypedChange.getNewValue() instanceof tools.vitruv.methodologisttemplate.model.hvac.AirSystem)) {
            return false;
        }
        this.insertChange = (InsertRootEObject<tools.vitruv.methodologisttemplate.model.hvac.AirSystem>) change;
        return true;
    }

    public void executeReaction(
            final EChange change,
            final ReactionExecutionState executionState,
            final RoutinesFacade routinesFacadeUntyped) {
        mir.routines.hvac2building.Hvac2buildingRoutinesFacade routinesFacade =
                (mir.routines.hvac2building.Hvac2buildingRoutinesFacade) routinesFacadeUntyped;
        if (!isCurrentChangeMatchingTrigger(change)) {
            return;
        }
        tools.vitruv.methodologisttemplate.model.hvac.AirSystem newValue =
                (tools.vitruv.methodologisttemplate.model.hvac.AirSystem) insertChange.getNewValue();
        int index = insertChange.getIndex();
        if (getLogger().isTraceEnabled()) {
            getLogger()
                    .trace("Passed complete precondition check of Reaction "
                            + this.getClass().getName());
        }

        new mir.reactions.hvac2building.AirSystemInsertedAsRootReaction.Call(executionState)
                .updateModels(insertChange, newValue, index, routinesFacade);
    }
}
