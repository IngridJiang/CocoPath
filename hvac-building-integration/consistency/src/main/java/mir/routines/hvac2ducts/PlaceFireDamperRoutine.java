package mir.routines.hvac2ducts;

import java.io.IOException;
import java.util.Objects;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.xbase.lib.Extension;
import tools.vitruv.dsls.reactions.runtime.routines.AbstractRoutine;
import tools.vitruv.dsls.reactions.runtime.state.ReactionExecutionState;
import tools.vitruv.dsls.reactions.runtime.structure.CallHierarchyHaving;
import tools.vitruv.methodologisttemplate.consistency.SymbolicHooks;
import tools.vitruv.methodologisttemplate.model.ducts.ComplianceIssue;
import tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement;
import tools.vitruv.methodologisttemplate.model.ducts.DuctKind;
import tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork;
import tools.vitruv.methodologisttemplate.model.ducts.DuctSegment;
import tools.vitruv.methodologisttemplate.model.ducts.DuctsFactory;
import tools.vitruv.methodologisttemplate.model.ducts.FireWall;
import tools.vitruv.methodologisttemplate.model.ducts.Room;
import tools.vitruv.methodologisttemplate.model.hvac.AirSystem;
import tools.vitruv.methodologisttemplate.model.hvac.FireDamper;

@SuppressWarnings("all")
public class PlaceFireDamperRoutine extends AbstractRoutine {
    private PlaceFireDamperRoutine.InputValues inputValues;

    private PlaceFireDamperRoutine.Match.RetrievedValues retrievedValues;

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
            public final DuctNetwork network;

            public RetrievedValues(final DuctNetwork network) {
                this.network = network;
            }
        }

        public Match(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public EObject getCorrepondenceSourceNetwork(final AirSystem airSystem, final FireDamper damper) {
            return airSystem;
        }

        public PlaceFireDamperRoutine.Match.RetrievedValues match(final AirSystem airSystem, final FireDamper damper)
                throws IOException {
            tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork network = getCorrespondingElement(
                    getCorrepondenceSourceNetwork(airSystem, damper), // correspondence source supplier
                    tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork.class,
                    null, // correspondence precondition checker
                    null,
                    false // asserted
                    );
            if (network == null) {
                return null;
            }
            return new mir.routines.hvac2ducts.PlaceFireDamperRoutine.Match.RetrievedValues(network);
        }
    }

    private static class Update extends AbstractRoutine.Update {
        public Update(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public void updateModels(
                final AirSystem airSystem,
                final FireDamper damper,
                final DuctNetwork network,
                @Extension final Hvac2ductsRoutinesFacade _routinesFacade) {
            // Hand-edited (CocoPath): explicit loops instead of findFirst lambdas, so that every comparison on
            // the user input is recorded as a path constraint via SymbolicHooks.
            final Integer x = Integer.valueOf(damper.getPosition().getX());
            final int MAX_MERGE_GAP = 100;
            final int OUTLET_LENGTH = 30;
            // Rule 1: damper at a fire wall
            FireWall wall = null;
            for (final FireWall w : network.getFireWalls()) {
                if (SymbolicHooks.branch(x, "GE", w.getPositionX())
                        && SymbolicHooks.branch(x, "LE", w.getPositionX() + w.getThickness())) {
                    wall = w;
                    break;
                }
            }
            if ((wall == null)) {
                final ComplianceIssue issue = DuctsFactory.eINSTANCE.createComplianceIssue();
                issue.setElementId(damper.getId());
                issue.setMessage("Fire damper not located at a fire wall");
                network.getIssues().add(issue);
                this.addCorrespondenceBetween(damper, issue);
                return;
            }
            final int wallEnd = wall.getPositionX() + wall.getThickness();
            DuctSegment segment = null;
            for (final DuctSegment s : network.getSegments()) {
                if (SymbolicHooks.branch(x, "GE", s.getStartX()) && SymbolicHooks.branch(x, "LE", s.getEndX())) {
                    segment = s;
                    break;
                }
            }
            DuctSegment target = null;
            String problem = null;
            if ((segment != null)) {
                // Rules 2 and 3: right kind, not yet occupied at this wall
                boolean occupied = false;
                for (final DamperPlacement d : segment.getDampers()) {
                    occupied |= Objects.equals(d.getWall(), wall);
                }
                if (Objects.equals(segment.getKind(), DuctKind.SMOKE_EXTRACTION)) {
                    problem = "Smoke extraction duct needs a smoke control damper";
                } else if (occupied) {
                    problem = "Duct already has a damper at this fire wall";
                } else {
                    target = segment;
                }
            } else {
                // Rule 4: no duct at x; a second user interaction decides how the new segment is laid out
                final String CHOICE_MSG =
                        "No duct at the damper position. 0 = extend the nearest compatible duct, 1 = new duct from the room border to an outlet";
                final String choiceInput = this.executionState
                        .getUserInteractor()
                        .getTextInputDialogBuilder()
                        .message(CHOICE_MSG)
                        .startInteraction();
                int parsedChoice = (-1);
                try {
                    parsedChoice = Integer.parseInt(choiceInput);
                } catch (final Exception e) {
                    // invalid input: handled as invalid choice
                }
                final Integer choice = SymbolicHooks.makeSymbolicInt(
                        "PlaceFireDamperRoutine:updateModels:ductChoice_" + damper.getId(), parsedChoice, -1, 2);
                if (SymbolicHooks.branch(choice, "EQ", 0)) {
                    DuctSegment base = null;
                    for (final DuctSegment s : network.getSegments()) {
                        if (!Objects.equals(s.getKind(), DuctKind.SMOKE_EXTRACTION)
                                && s.getEndX() <= wall.getPositionX()
                                && (wall.getPositionX() - s.getEndX()) <= MAX_MERGE_GAP) {
                            base = s;
                            break;
                        }
                    }
                    if ((base == null)) {
                        problem = "No compatible duct to merge with";
                    } else {
                        final DuctSegment merged = DuctsFactory.eINSTANCE.createDuctSegment();
                        merged.setId("seg-" + damper.getId());
                        merged.setKind(base.getKind());
                        merged.setStartX(base.getEndX());
                        merged.setEndX((wallEnd + OUTLET_LENGTH));
                        merged.getConnectedTo().add(base);
                        network.getSegments().add(merged);
                        target = merged;
                    }
                } else if (SymbolicHooks.branch(choice, "EQ", 1)) {
                    Room room = null;
                    for (final Room r : network.getRooms()) {
                        if (r.getStartX() == wallEnd) {
                            room = r;
                            break;
                        }
                    }
                    if (((room == null) || ((wallEnd + OUTLET_LENGTH) > room.getEndX()))) {
                        problem = "New duct must run from a room border to an outlet in the room";
                    } else {
                        final DuctSegment fresh = DuctsFactory.eINSTANCE.createDuctSegment();
                        fresh.setId("seg-" + damper.getId());
                        fresh.setKind(DuctKind.SUPPLY_AIR);
                        fresh.setStartX(wall.getPositionX());
                        fresh.setEndX((wallEnd + OUTLET_LENGTH));
                        network.getSegments().add(fresh);
                        target = fresh;
                    }
                } else {
                    problem = "Invalid choice for the new duct";
                }
            }
            if ((target != null)) {
                final DamperPlacement placement = DuctsFactory.eINSTANCE.createDamperPlacement();
                placement.setHvacElementId(damper.getId());
                placement.setX(x);
                placement.setWall(wall);
                target.getDampers().add(placement);
                this.addCorrespondenceBetween(damper, placement);
            } else {
                final ComplianceIssue issue_1 = DuctsFactory.eINSTANCE.createComplianceIssue();
                issue_1.setElementId(damper.getId());
                issue_1.setMessage(problem);
                network.getIssues().add(issue_1);
                this.addCorrespondenceBetween(damper, issue_1);
            }
        }
    }

    public PlaceFireDamperRoutine(
            final Hvac2ductsRoutinesFacade routinesFacade,
            final ReactionExecutionState reactionExecutionState,
            final CallHierarchyHaving calledBy,
            final AirSystem airSystem,
            final FireDamper damper) {
        super(routinesFacade, reactionExecutionState, calledBy);
        this.inputValues = new PlaceFireDamperRoutine.InputValues(airSystem, damper);
    }

    protected boolean executeRoutine() throws IOException {
        if (getLogger().isTraceEnabled()) {
            getLogger().trace("Called routine PlaceFireDamperRoutine with input:");
            getLogger().trace("   inputValues.airSystem: " + inputValues.airSystem);
            getLogger().trace("   inputValues.damper: " + inputValues.damper);
        }
        retrievedValues = new mir.routines.hvac2ducts.PlaceFireDamperRoutine.Match(getExecutionState())
                .match(inputValues.airSystem, inputValues.damper);
        if (retrievedValues == null) {
            return false;
        }
        // This execution step is empty
        new mir.routines.hvac2ducts.PlaceFireDamperRoutine.Update(getExecutionState())
                .updateModels(inputValues.airSystem, inputValues.damper, retrievedValues.network, getRoutinesFacade());
        return true;
    }
}
