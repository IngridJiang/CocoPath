package mir.routines.hvac2building;

import tools.vitruv.dsls.reactions.runtime.routines.AbstractRoutinesFacade;
import tools.vitruv.dsls.reactions.runtime.routines.RoutinesFacadesProvider;
import tools.vitruv.dsls.reactions.runtime.state.ReactionExecutionState;
import tools.vitruv.dsls.reactions.runtime.structure.CallHierarchyHaving;
import tools.vitruv.dsls.reactions.runtime.structure.ReactionsImportPath;
import tools.vitruv.methodologisttemplate.model.building.Building;
import tools.vitruv.methodologisttemplate.model.building.FireWall;
import tools.vitruv.methodologisttemplate.model.hvac.AirSystem;
import tools.vitruv.methodologisttemplate.model.hvac.FireDamper;

@SuppressWarnings("all")
public class Hvac2buildingRoutinesFacade extends AbstractRoutinesFacade {
    public Hvac2buildingRoutinesFacade(
            final RoutinesFacadesProvider routinesFacadesProvider, final ReactionsImportPath reactionsImportPath) {
        super(routinesFacadesProvider, reactionsImportPath);
    }

    public boolean createAndRegisterBuilding(final AirSystem airSystem) {
        Hvac2buildingRoutinesFacade _routinesFacade = this;
        ReactionExecutionState _executionState = _getExecutionState();
        CallHierarchyHaving _caller = this._getCurrentCaller();
        CreateAndRegisterBuildingRoutine routine =
                new CreateAndRegisterBuildingRoutine(_routinesFacade, _executionState, _caller, airSystem);
        return routine.execute();
    }

    public boolean classifyFireDamper(final AirSystem airSystem, final FireDamper damper) {
        Hvac2buildingRoutinesFacade _routinesFacade = this;
        ReactionExecutionState _executionState = _getExecutionState();
        CallHierarchyHaving _caller = this._getCurrentCaller();
        ClassifyFireDamperRoutine routine =
                new ClassifyFireDamperRoutine(_routinesFacade, _executionState, _caller, airSystem, damper);
        return routine.execute();
    }

    public boolean createWallPenetration(final FireDamper damper, final FireWall wall) {
        Hvac2buildingRoutinesFacade _routinesFacade = this;
        ReactionExecutionState _executionState = _getExecutionState();
        CallHierarchyHaving _caller = this._getCurrentCaller();
        CreateWallPenetrationRoutine routine =
                new CreateWallPenetrationRoutine(_routinesFacade, _executionState, _caller, damper, wall);
        return routine.execute();
    }

    public boolean createComplianceIssue(final FireDamper damper, final Building bRoot) {
        Hvac2buildingRoutinesFacade _routinesFacade = this;
        ReactionExecutionState _executionState = _getExecutionState();
        CallHierarchyHaving _caller = this._getCurrentCaller();
        CreateComplianceIssueRoutine routine =
                new CreateComplianceIssueRoutine(_routinesFacade, _executionState, _caller, damper, bRoot);
        return routine.execute();
    }
}
