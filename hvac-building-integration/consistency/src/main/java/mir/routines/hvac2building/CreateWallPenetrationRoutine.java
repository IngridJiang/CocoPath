package mir.routines.hvac2building;

import java.io.IOException;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.xbase.lib.Extension;
import tools.vitruv.dsls.reactions.runtime.routines.AbstractRoutine;
import tools.vitruv.dsls.reactions.runtime.state.ReactionExecutionState;
import tools.vitruv.dsls.reactions.runtime.structure.CallHierarchyHaving;
import tools.vitruv.methodologisttemplate.model.building.FireWall;
import tools.vitruv.methodologisttemplate.model.building.WallPenetration;
import tools.vitruv.methodologisttemplate.model.hvac.FireDamper;

@SuppressWarnings("all")
public class CreateWallPenetrationRoutine extends AbstractRoutine {
    private CreateWallPenetrationRoutine.InputValues inputValues;

    private CreateWallPenetrationRoutine.Match.RetrievedValues retrievedValues;

    private CreateWallPenetrationRoutine.Create.CreatedValues createdValues;

    public class InputValues {
        public final FireDamper damper;

        public final FireWall wall;

        public InputValues(final FireDamper damper, final FireWall wall) {
            this.damper = damper;
            this.wall = wall;
        }
    }

    private static class Match extends AbstractRoutine.Match {
        public class RetrievedValues {
            public RetrievedValues() {}
        }

        public Match(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public EObject getCorrepondenceSource1(final FireDamper damper, final FireWall wall) {
            return damper;
        }

        public CreateWallPenetrationRoutine.Match.RetrievedValues match(final FireDamper damper, final FireWall wall)
                throws IOException {
            if (hasCorrespondingElements(
                    getCorrepondenceSource1(damper, wall), // correspondence source supplier
                    tools.vitruv.methodologisttemplate.model.building.WallPenetration.class,
                    null, // correspondence precondition checker
                    null)) {
                return null;
            }
            return new mir.routines.hvac2building.CreateWallPenetrationRoutine.Match.RetrievedValues();
        }
    }

    private static class Create extends AbstractRoutine.Create {
        public class CreatedValues {
            public final WallPenetration penetration;

            public CreatedValues(final WallPenetration penetration) {
                this.penetration = penetration;
            }
        }

        public Create(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public CreateWallPenetrationRoutine.Create.CreatedValues createElements() {
            tools.vitruv.methodologisttemplate.model.building.WallPenetration penetration = createObject(() -> {
                return tools.vitruv.methodologisttemplate.model.building.impl.BuildingFactoryImpl.eINSTANCE
                        .createWallPenetration();
            });
            return new CreateWallPenetrationRoutine.Create.CreatedValues(penetration);
        }
    }

    private static class Update extends AbstractRoutine.Update {
        public Update(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public void updateModels(
                final FireDamper damper,
                final FireWall wall,
                final WallPenetration penetration,
                @Extension final Hvac2buildingRoutinesFacade _routinesFacade) {
            penetration.setHvacElementId(damper.getId());
            penetration.setY(damper.getPosition().getY());
            penetration.setZ(damper.getPosition().getZ());
            wall.getPenetrations().add(penetration);
            this.addCorrespondenceBetween(damper, penetration);
        }
    }

    public CreateWallPenetrationRoutine(
            final Hvac2buildingRoutinesFacade routinesFacade,
            final ReactionExecutionState reactionExecutionState,
            final CallHierarchyHaving calledBy,
            final FireDamper damper,
            final FireWall wall) {
        super(routinesFacade, reactionExecutionState, calledBy);
        this.inputValues = new CreateWallPenetrationRoutine.InputValues(damper, wall);
    }

    protected boolean executeRoutine() throws IOException {
        if (getLogger().isTraceEnabled()) {
            getLogger().trace("Called routine CreateWallPenetrationRoutine with input:");
            getLogger().trace("   inputValues.damper: " + inputValues.damper);
            getLogger().trace("   inputValues.wall: " + inputValues.wall);
        }
        retrievedValues = new mir.routines.hvac2building.CreateWallPenetrationRoutine.Match(getExecutionState())
                .match(inputValues.damper, inputValues.wall);
        if (retrievedValues == null) {
            return false;
        }
        createdValues = new mir.routines.hvac2building.CreateWallPenetrationRoutine.Create(getExecutionState())
                .createElements();
        new mir.routines.hvac2building.CreateWallPenetrationRoutine.Update(getExecutionState())
                .updateModels(inputValues.damper, inputValues.wall, createdValues.penetration, getRoutinesFacade());
        return true;
    }
}
