package mir.routines.hvac2building;

import tools.vitruv.dsls.reactions.runtime.routines.AbstractRoutinesFacade;
import tools.vitruv.dsls.reactions.runtime.routines.AbstractRoutinesFacadesProvider;
import tools.vitruv.dsls.reactions.runtime.state.ReactionExecutionState;
import tools.vitruv.dsls.reactions.runtime.structure.ReactionsImportPath;

@SuppressWarnings("all")
public class Hvac2buildingRoutinesFacadesProvider extends AbstractRoutinesFacadesProvider {
    public Hvac2buildingRoutinesFacadesProvider(final ReactionExecutionState executionState) {
        super(executionState);
    }

    public AbstractRoutinesFacade createRoutinesFacade(final ReactionsImportPath reactionsImportPath) {
        switch (reactionsImportPath.getPathString()) {
            case "hvac2building": {
                return new mir.routines.hvac2building.Hvac2buildingRoutinesFacade(this, reactionsImportPath);
            }
            default: {
                throw new IllegalArgumentException("Unexpected import path: " + reactionsImportPath.getPathString());
            }
        }
    }
}
