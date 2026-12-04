package mir.routines.io2hvac;

import tools.vitruv.dsls.reactions.runtime.routines.AbstractRoutinesFacade;
import tools.vitruv.dsls.reactions.runtime.routines.RoutinesFacadesProvider;
import tools.vitruv.dsls.reactions.runtime.state.ReactionExecutionState;
import tools.vitruv.dsls.reactions.runtime.structure.CallHierarchyHaving;
import tools.vitruv.dsls.reactions.runtime.structure.ReactionsImportPath;
import tools.vitruv.methodologisttemplate.model.io.AutomationSystem;
import tools.vitruv.methodologisttemplate.model.io.FireDamper;

@SuppressWarnings("all")
public class Io2hvacRoutinesFacade extends AbstractRoutinesFacade {
    public Io2hvacRoutinesFacade(
            final RoutinesFacadesProvider routinesFacadesProvider, final ReactionsImportPath reactionsImportPath) {
        super(routinesFacadesProvider, reactionsImportPath);
    }

    public boolean createAndRegisterAirSystem(final AutomationSystem automationsystem) {
        Io2hvacRoutinesFacade _routinesFacade = this;
        ReactionExecutionState _executionState = _getExecutionState();
        CallHierarchyHaving _caller = this._getCurrentCaller();
        CreateAndRegisterAirSystemRoutine routine =
                new CreateAndRegisterAirSystemRoutine(_routinesFacade, _executionState, _caller, automationsystem);
        return routine.execute();
    }

    public boolean createAndInsertFireDamper(final AutomationSystem automationsystem, final FireDamper firedamper) {
        Io2hvacRoutinesFacade _routinesFacade = this;
        ReactionExecutionState _executionState = _getExecutionState();
        CallHierarchyHaving _caller = this._getCurrentCaller();
        CreateAndInsertFireDamperRoutine routine = new CreateAndInsertFireDamperRoutine(
                _routinesFacade, _executionState, _caller, automationsystem, firedamper);
        return routine.execute();
    }
}
