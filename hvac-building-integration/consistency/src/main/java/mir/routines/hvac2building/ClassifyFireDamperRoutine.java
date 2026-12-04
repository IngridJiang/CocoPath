package mir.routines.hvac2building;

import java.io.IOException;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.xbase.lib.Extension;
import org.eclipse.xtext.xbase.lib.IterableExtensions;
import tools.vitruv.dsls.reactions.runtime.routines.AbstractRoutine;
import tools.vitruv.dsls.reactions.runtime.state.ReactionExecutionState;
import tools.vitruv.dsls.reactions.runtime.structure.CallHierarchyHaving;
import tools.vitruv.methodologisttemplate.consistency.SymbolicHooks;
import tools.vitruv.methodologisttemplate.model.building.Building;
import tools.vitruv.methodologisttemplate.model.building.FireWall;
import tools.vitruv.methodologisttemplate.model.hvac.AirSystem;
import tools.vitruv.methodologisttemplate.model.hvac.FireDamper;

@SuppressWarnings("all")
public class ClassifyFireDamperRoutine extends AbstractRoutine {
    private ClassifyFireDamperRoutine.InputValues inputValues;

    private ClassifyFireDamperRoutine.Match.RetrievedValues retrievedValues;

    public class InputValues {
        public final AirSystem airSystem;

        public final FireDamper damper;

        public InputValues(final AirSystem airSystem, final FireDamper damper) {
            this.airSystem = airSystem;
            this.damper = damper;
        }
    }

    private static class Match extends AbstractRoutine.Match {
        public class RetrievedValues {
            public final Building bRoot;

            public RetrievedValues(final Building bRoot) {
                this.bRoot = bRoot;
            }
        }

        public Match(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public EObject getCorrepondenceSourceBRoot(final AirSystem airSystem, final FireDamper damper) {
            return airSystem;
        }

        public ClassifyFireDamperRoutine.Match.RetrievedValues match(final AirSystem airSystem, final FireDamper damper)
                throws IOException {
            tools.vitruv.methodologisttemplate.model.building.Building bRoot = getCorrespondingElement(
                    getCorrepondenceSourceBRoot(airSystem, damper), // correspondence source supplier
                    tools.vitruv.methodologisttemplate.model.building.Building.class,
                    null, // correspondence precondition checker
                    null,
                    false // asserted
                    );
            if (bRoot == null) {
                return null;
            }
            return new mir.routines.hvac2building.ClassifyFireDamperRoutine.Match.RetrievedValues(bRoot);
        }
    }

    private static class Update extends AbstractRoutine.Update {
        public Update(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public void updateModels(
                final AirSystem airSystem,
                final FireDamper damper,
                final Building bRoot,
                @Extension final Hvac2buildingRoutinesFacade _routinesFacade) {
            final FireWall wall = IterableExtensions.<FireWall>head(bRoot.getWalls());
            // [CocoPath, hand-edited] x is read from hvac::Position.x. If Galette propagated the tag of the
            // io2hvac user input through the hvac model, these comparisons add constraints on the SAME
            // symbolic variable (transitive: one interaction, two target metamodels). If hop 1 fell back
            // to x = 0, the value is concrete and nothing is recorded.
            final Integer x = Integer.valueOf(damper.getPosition().getX());
            // Hop-2 domain: x >= wall.positionX AND x <= (wall.positionX + wall.thickness)
            if (SymbolicHooks.branch(x, "GE", wall.getPositionX())
                    && SymbolicHooks.branch(x, "LE", wall.getPositionX() + wall.getThickness())) {
                _routinesFacade.createWallPenetration(damper, wall);
            } else {
                _routinesFacade.createComplianceIssue(damper, bRoot);
            }
        }
    }

    public ClassifyFireDamperRoutine(
            final Hvac2buildingRoutinesFacade routinesFacade,
            final ReactionExecutionState reactionExecutionState,
            final CallHierarchyHaving calledBy,
            final AirSystem airSystem,
            final FireDamper damper) {
        super(routinesFacade, reactionExecutionState, calledBy);
        this.inputValues = new ClassifyFireDamperRoutine.InputValues(airSystem, damper);
    }

    protected boolean executeRoutine() throws IOException {
        if (getLogger().isTraceEnabled()) {
            getLogger().trace("Called routine ClassifyFireDamperRoutine with input:");
            getLogger().trace("   inputValues.airSystem: " + inputValues.airSystem);
            getLogger().trace("   inputValues.damper: " + inputValues.damper);
        }
        retrievedValues = new mir.routines.hvac2building.ClassifyFireDamperRoutine.Match(getExecutionState())
                .match(inputValues.airSystem, inputValues.damper);
        if (retrievedValues == null) {
            return false;
        }
        // This execution step is empty
        new mir.routines.hvac2building.ClassifyFireDamperRoutine.Update(getExecutionState())
                .updateModels(inputValues.airSystem, inputValues.damper, retrievedValues.bRoot, getRoutinesFacade());
        return true;
    }
}
