package edu.neu.ccs.prl.galette.vitruvius;

import edu.neu.ccs.prl.galette.concolic.knarr.runtime.PathConditionWrapper;
import edu.neu.ccs.prl.galette.concolic.knarr.runtime.PathExplorer;
import edu.neu.ccs.prl.galette.concolic.knarr.runtime.PathUtils;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.Collections;
import java.util.Map;

/**
 * Automatic path exploration for the io -> hvac -> building case study (hvac-building-integration).
 *
 * <p>One symbolic integer: the x-coordinate of a fire damper, entered once by the user in io2hvac.
 * It is constrained in two consistency preservation steps that write to two different metamodels:
 *
 * <ul>
 *   <li>hop 1, io2hvac (hvac model): 0 &lt;= x &lt;= room.length and duct.x &lt;= x &lt;= duct.x + duct.length,
 *       otherwise x falls back to 0
 *   <li>hop 2, hvac2building (building model), triggered transitively: wall.x &lt;= x &lt;= wall.x + thickness
 *       → WallPenetration, otherwise ComplianceIssue
 * </ul>
 *
 * <p>Hop-2 constraints only appear if Galette propagates the input's taint tag through hvac::Position.x.
 * Scenario (see hvac-building-integration Test): room length 1000, duct [100, 700], wall [400, 420].
 * Expected: 7 paths (4 invalid-input paths in hop 1, 3 wall paths in hop 2).
 */
public class AutomaticHvacPathExploration {

    private static final int INITIAL_X = 0;

    public static void main(String[] args) {
        System.out.println("[AutomaticHvacPathExploration:main] CoCoPath: io -> hvac -> building");

        AutomaticVitruvPathExplorationHelper.verifyInstrumentation();
        AutomaticVitruvPathExplorationHelper.initializeEMF();
        Object testInstance = AutomaticVitruvPathExplorationHelper.loadVitruviusTestClass();

        PathExplorer explorer = new PathExplorer();
        System.out.println("[AutomaticHvacPathExploration:main] Variable: fireDamperX, domain [-1, 1001]");

        java.util.List<PathExplorer.PathRecord> paths = explorer.exploreAllBranches(
                Collections.singletonList(INITIAL_X), inputs -> executeWithInputs(testInstance, inputs));

        System.out.println();
        System.out.println("[AutomaticHvacPathExploration:main] Total paths explored: " + paths.size());
        for (PathExplorer.PathRecord path : paths) {
            System.out.println("Path " + path.pathId + ": inputs=" + path.inputs + ", constraints=" + path.constraints);
        }

        AutomaticVitruvPathExplorationHelper.exportMultiVarResults(paths, "execution_paths_hvac.json");
        System.out.println("[AutomaticHvacPathExploration:main] Results saved to: execution_paths_hvac.json");
        System.out.println("[AutomaticHvacPathExploration:main] Generated models saved to: galette-output-hvac-*/");
    }

    private static PathConditionWrapper executeWithInputs(Object testInstance, Map<String, Object> inputs) {
        // Single variable; on the first iteration the map is empty (variable not discovered yet)
        int x = inputs.isEmpty()
                ? INITIAL_X
                : (Integer) inputs.values().iterator().next();

        Path workDir =
                AutomaticVitruvPathExplorationHelper.createWorkingDirectory("galette-output-hvac", String.valueOf(x));
        PathUtils.resetPC();

        try {
            Method insertFireDamper = testInstance.getClass().getMethod("insertFireDamper", Path.class, int.class);
            insertFireDamper.invoke(testInstance, workDir, x);
        } catch (Exception e) {
            System.err.println("[AutomaticHvacPathExploration:execute] Error: "
                    + e.getClass().getName() + ": " + e.getMessage());
            if (e.getCause() != null) {
                e.getCause().printStackTrace();
            }
        }
        return PathUtils.getCurPC();
    }
}
