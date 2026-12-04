package mir.routines.io2hvac;

import tools.vitruv.dsls.reactions.runtime.routines.AbstractRoutinesFacade;
import tools.vitruv.dsls.reactions.runtime.routines.AbstractRoutinesFacadesProvider;
import tools.vitruv.dsls.reactions.runtime.state.ReactionExecutionState;
import tools.vitruv.dsls.reactions.runtime.structure.ReactionsImportPath;

@SuppressWarnings("all")
public class Io2hvacRoutinesFacadesProvider extends AbstractRoutinesFacadesProvider {
    public Io2hvacRoutinesFacadesProvider(final ReactionExecutionState executionState) {
        super(executionState);
    }

    public AbstractRoutinesFacade createRoutinesFacade(final ReactionsImportPath reactionsImportPath) {
        switch (reactionsImportPath.getPathString()) {
            case "io2hvac": {
                return new mir.routines.io2hvac.Io2hvacRoutinesFacade(this, reactionsImportPath);
            }
            default: {
                throw new IllegalArgumentException("Unexpected import path: " + reactionsImportPath.getPathString());
            }
        }
    }
}
