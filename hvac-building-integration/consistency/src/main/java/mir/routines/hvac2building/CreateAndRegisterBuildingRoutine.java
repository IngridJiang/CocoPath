package mir.routines.hvac2building;

import java.io.File;
import java.io.IOException;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.xbase.lib.Extension;
import tools.vitruv.dsls.reactions.runtime.routines.AbstractRoutine;
import tools.vitruv.dsls.reactions.runtime.state.ReactionExecutionState;
import tools.vitruv.dsls.reactions.runtime.structure.CallHierarchyHaving;
import tools.vitruv.methodologisttemplate.model.building.Building;
import tools.vitruv.methodologisttemplate.model.building.FireWall;
import tools.vitruv.methodologisttemplate.model.hvac.AirSystem;

@SuppressWarnings("all")
public class CreateAndRegisterBuildingRoutine extends AbstractRoutine {
    private CreateAndRegisterBuildingRoutine.InputValues inputValues;

    private CreateAndRegisterBuildingRoutine.Match.RetrievedValues retrievedValues;

    private CreateAndRegisterBuildingRoutine.Create.CreatedValues createdValues;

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

        public CreateAndRegisterBuildingRoutine.Match.RetrievedValues match(final AirSystem airSystem)
                throws IOException {
            if (hasCorrespondingElements(
                    getCorrepondenceSource1(airSystem), // correspondence source supplier
                    tools.vitruv.methodologisttemplate.model.building.Building.class,
                    null, // correspondence precondition checker
                    null)) {
                return null;
            }
            return new mir.routines.hvac2building.CreateAndRegisterBuildingRoutine.Match.RetrievedValues();
        }
    }

    private static class Create extends AbstractRoutine.Create {
        public class CreatedValues {
            public final Building bRoot;

            public final FireWall wall;

            public CreatedValues(final Building bRoot, final FireWall wall) {
                this.bRoot = bRoot;
                this.wall = wall;
            }
        }

        public Create(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public CreateAndRegisterBuildingRoutine.Create.CreatedValues createElements() {
            tools.vitruv.methodologisttemplate.model.building.Building bRoot = createObject(() -> {
                return tools.vitruv.methodologisttemplate.model.building.impl.BuildingFactoryImpl.eINSTANCE
                        .createBuilding();
            });
            tools.vitruv.methodologisttemplate.model.building.FireWall wall = createObject(() -> {
                return tools.vitruv.methodologisttemplate.model.building.impl.BuildingFactoryImpl.eINSTANCE
                        .createFireWall();
            });
            return new CreateAndRegisterBuildingRoutine.Create.CreatedValues(bRoot, wall);
        }
    }

    private static class Update extends AbstractRoutine.Update {
        public Update(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public void updateModels(
                final AirSystem airSystem,
                final Building bRoot,
                final FireWall wall,
                @Extension final Hvac2buildingRoutinesFacade _routinesFacade) {
            bRoot.setName(airSystem.getName());
            wall.setId("default-firewall");
            wall.setPositionX(0);
            wall.setThickness(0);
            wall.setFireResistanceMinutes(90);
            bRoot.getWalls().add(wall);
            String _string = new File("").toString();
            String _plus = (_string + "example.building");
            this.persistProjectRelative(airSystem, bRoot, _plus);
            this.addCorrespondenceBetween(airSystem, bRoot);
        }
    }

    public CreateAndRegisterBuildingRoutine(
            final Hvac2buildingRoutinesFacade routinesFacade,
            final ReactionExecutionState reactionExecutionState,
            final CallHierarchyHaving calledBy,
            final AirSystem airSystem) {
        super(routinesFacade, reactionExecutionState, calledBy);
        this.inputValues = new CreateAndRegisterBuildingRoutine.InputValues(airSystem);
    }

    protected boolean executeRoutine() throws IOException {
        if (getLogger().isTraceEnabled()) {
            getLogger().trace("Called routine CreateAndRegisterBuildingRoutine with input:");
            getLogger().trace("   inputValues.airSystem: " + inputValues.airSystem);
        }
        retrievedValues = new mir.routines.hvac2building.CreateAndRegisterBuildingRoutine.Match(getExecutionState())
                .match(inputValues.airSystem);
        if (retrievedValues == null) {
            return false;
        }
        createdValues = new mir.routines.hvac2building.CreateAndRegisterBuildingRoutine.Create(getExecutionState())
                .createElements();
        new mir.routines.hvac2building.CreateAndRegisterBuildingRoutine.Update(getExecutionState())
                .updateModels(inputValues.airSystem, createdValues.bRoot, createdValues.wall, getRoutinesFacade());
        return true;
    }
}
