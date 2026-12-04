package mir.routines.hvac2building;

import java.io.IOException;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.xbase.lib.Extension;
import tools.vitruv.dsls.reactions.runtime.routines.AbstractRoutine;
import tools.vitruv.dsls.reactions.runtime.state.ReactionExecutionState;
import tools.vitruv.dsls.reactions.runtime.structure.CallHierarchyHaving;
import tools.vitruv.methodologisttemplate.model.building.Building;
import tools.vitruv.methodologisttemplate.model.building.ComplianceIssue;
import tools.vitruv.methodologisttemplate.model.hvac.FireDamper;

@SuppressWarnings("all")
public class CreateComplianceIssueRoutine extends AbstractRoutine {
    private CreateComplianceIssueRoutine.InputValues inputValues;

    private CreateComplianceIssueRoutine.Match.RetrievedValues retrievedValues;

    private CreateComplianceIssueRoutine.Create.CreatedValues createdValues;

    public class InputValues {
        public final FireDamper damper;

        public final Building bRoot;

        public InputValues(final FireDamper damper, final Building bRoot) {
            this.damper = damper;
            this.bRoot = bRoot;
        }
    }

    private static class Match extends AbstractRoutine.Match {
        public class RetrievedValues {
            public RetrievedValues() {}
        }

        public Match(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public EObject getCorrepondenceSource1(final FireDamper damper, final Building bRoot) {
            return damper;
        }

        public CreateComplianceIssueRoutine.Match.RetrievedValues match(final FireDamper damper, final Building bRoot)
                throws IOException {
            if (hasCorrespondingElements(
                    getCorrepondenceSource1(damper, bRoot), // correspondence source supplier
                    tools.vitruv.methodologisttemplate.model.building.ComplianceIssue.class,
                    null, // correspondence precondition checker
                    null)) {
                return null;
            }
            return new mir.routines.hvac2building.CreateComplianceIssueRoutine.Match.RetrievedValues();
        }
    }

    private static class Create extends AbstractRoutine.Create {
        public class CreatedValues {
            public final ComplianceIssue issue;

            public CreatedValues(final ComplianceIssue issue) {
                this.issue = issue;
            }
        }

        public Create(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public CreateComplianceIssueRoutine.Create.CreatedValues createElements() {
            tools.vitruv.methodologisttemplate.model.building.ComplianceIssue issue = createObject(() -> {
                return tools.vitruv.methodologisttemplate.model.building.impl.BuildingFactoryImpl.eINSTANCE
                        .createComplianceIssue();
            });
            return new CreateComplianceIssueRoutine.Create.CreatedValues(issue);
        }
    }

    private static class Update extends AbstractRoutine.Update {
        public Update(final ReactionExecutionState reactionExecutionState) {
            super(reactionExecutionState);
        }

        public void updateModels(
                final FireDamper damper,
                final Building bRoot,
                final ComplianceIssue issue,
                @Extension final Hvac2buildingRoutinesFacade _routinesFacade) {
            issue.setElementId(damper.getId());
            issue.setMessage("Fire damper not located in a fire wall");
            bRoot.getIssues().add(issue);
            this.addCorrespondenceBetween(damper, issue);
        }
    }

    public CreateComplianceIssueRoutine(
            final Hvac2buildingRoutinesFacade routinesFacade,
            final ReactionExecutionState reactionExecutionState,
            final CallHierarchyHaving calledBy,
            final FireDamper damper,
            final Building bRoot) {
        super(routinesFacade, reactionExecutionState, calledBy);
        this.inputValues = new CreateComplianceIssueRoutine.InputValues(damper, bRoot);
    }

    protected boolean executeRoutine() throws IOException {
        if (getLogger().isTraceEnabled()) {
            getLogger().trace("Called routine CreateComplianceIssueRoutine with input:");
            getLogger().trace("   inputValues.damper: " + inputValues.damper);
            getLogger().trace("   inputValues.bRoot: " + inputValues.bRoot);
        }
        retrievedValues = new mir.routines.hvac2building.CreateComplianceIssueRoutine.Match(getExecutionState())
                .match(inputValues.damper, inputValues.bRoot);
        if (retrievedValues == null) {
            return false;
        }
        createdValues = new mir.routines.hvac2building.CreateComplianceIssueRoutine.Create(getExecutionState())
                .createElements();
        new mir.routines.hvac2building.CreateComplianceIssueRoutine.Update(getExecutionState())
                .updateModels(inputValues.damper, inputValues.bRoot, createdValues.issue, getRoutinesFacade());
        return true;
    }
}
