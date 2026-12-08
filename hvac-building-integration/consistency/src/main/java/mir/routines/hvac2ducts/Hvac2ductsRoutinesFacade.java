package mir.routines.hvac2ducts;

import tools.vitruv.dsls.reactions.runtime.routines.AbstractRoutinesFacade;
import tools.vitruv.dsls.reactions.runtime.routines.RoutinesFacadesProvider;
import tools.vitruv.dsls.reactions.runtime.state.ReactionExecutionState;
import tools.vitruv.dsls.reactions.runtime.structure.CallHierarchyHaving;
import tools.vitruv.dsls.reactions.runtime.structure.ReactionsImportPath;
import tools.vitruv.methodologisttemplate.model.hvac.AirSystem;
import tools.vitruv.methodologisttemplate.model.hvac.FireDamper;

@SuppressWarnings("all")
public class Hvac2ductsRoutinesFacade extends AbstractRoutinesFacade {
    public Hvac2ductsRoutinesFacade(
            final RoutinesFacadesProvider routinesFacadesProvider, final ReactionsImportPath reactionsImportPath) {
        super(routinesFacadesProvider, reactionsImportPath);
    }

    public boolean createAndRegisterDuctNetwork(final AirSystem airSystem) {
        Hvac2ductsRoutinesFacade _routinesFacade = this;
        ReactionExecutionState _executionState = _getExecutionState();
        CallHierarchyHaving _caller = this._getCurrentCaller();
        CreateAndRegisterDuctNetworkRoutine routine =
                new CreateAndRegisterDuctNetworkRoutine(_routinesFacade, _executionState, _caller, airSystem);
        return routine.execute();
    }

    public boolean placeFireDamper(final AirSystem airSystem, final FireDamper damper) {
        Hvac2ductsRoutinesFacade _routinesFacade = this;
        ReactionExecutionState _executionState = _getExecutionState();
        CallHierarchyHaving _caller = this._getCurrentCaller();
        PlaceFireDamperRoutine routine =
                new PlaceFireDamperRoutine(_routinesFacade, _executionState, _caller, airSystem, damper);
        return routine.execute();
    }
}
