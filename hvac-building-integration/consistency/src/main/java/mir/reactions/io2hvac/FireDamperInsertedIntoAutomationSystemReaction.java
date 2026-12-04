package mir.reactions.io2hvac;

import java.util.function.Function;
import mir.routines.io2hvac.Io2hvacRoutinesFacade;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.xtext.xbase.lib.Extension;
import tools.vitruv.change.atomic.EChange;
import tools.vitruv.change.atomic.feature.reference.InsertEReference;
import tools.vitruv.dsls.reactions.runtime.reactions.AbstractReaction;
import tools.vitruv.dsls.reactions.runtime.routines.AbstractRoutine;
import tools.vitruv.dsls.reactions.runtime.routines.RoutinesFacade;
import tools.vitruv.dsls.reactions.runtime.state.ReactionExecutionState;
import tools.vitruv.methodologisttemplate.model.io.AutomationSystem;
import tools.vitruv.methodologisttemplate.model.io.FireDamper;

@SuppressWarnings("all")
public class FireDamperInsertedIntoAutomationSystemReaction extends AbstractReaction {
    private InsertEReference<EObject> insertChange;

    public FireDamperInsertedIntoAutomationSystemReaction(
            final Function<ReactionExecutionState, RoutinesFacade> routinesFacadeGenerator) {
        super(routinesFacadeGenerator);
    }

    private static class Call extends AbstractRoutine.Update {
        public Call(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public void updateModels(
                final InsertEReference insertChange,
                final AutomationSystem affectedEObject,
                final EReference affectedFeature,
                final FireDamper newValue,
                final int index,
                @Extension final Io2hvacRoutinesFacade _routinesFacade) {
            _routinesFacade.createAndInsertFireDamper(affectedEObject, newValue);
        }
    }

    public boolean isCurrentChangeMatchingTrigger(final EChange change) {
        if (!(change instanceof InsertEReference<?>)) {
            return false;
        }

        InsertEReference<org.eclipse.emf.ecore.EObject> _localTypedChange =
                (InsertEReference<org.eclipse.emf.ecore.EObject>) change;
        if (!(_localTypedChange.getAffectedElement()
                instanceof tools.vitruv.methodologisttemplate.model.io.AutomationSystem)) {
            return false;
        }
        if (!_localTypedChange.getAffectedFeature().getName().equals("components")) {
            return false;
        }
        if (!(_localTypedChange.getNewValue() instanceof tools.vitruv.methodologisttemplate.model.io.FireDamper)) {
            return false;
        }
        this.insertChange = (InsertEReference<org.eclipse.emf.ecore.EObject>) change;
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
        tools.vitruv.methodologisttemplate.model.io.AutomationSystem affectedEObject =
                (tools.vitruv.methodologisttemplate.model.io.AutomationSystem) insertChange.getAffectedElement();
        EReference affectedFeature = insertChange.getAffectedFeature();
        tools.vitruv.methodologisttemplate.model.io.FireDamper newValue =
                (tools.vitruv.methodologisttemplate.model.io.FireDamper) insertChange.getNewValue();
        int index = insertChange.getIndex();
        if (getLogger().isTraceEnabled()) {
            getLogger()
                    .trace("Passed complete precondition check of Reaction "
                            + this.getClass().getName());
        }

        new mir.reactions.io2hvac.FireDamperInsertedIntoAutomationSystemReaction.Call(executionState)
                .updateModels(insertChange, affectedEObject, affectedFeature, newValue, index, routinesFacade);
    }
}
