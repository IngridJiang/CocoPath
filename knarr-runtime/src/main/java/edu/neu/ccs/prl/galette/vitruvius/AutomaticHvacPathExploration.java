package edu.neu.ccs.prl.galette.vitruvius;

import edu.neu.ccs.prl.galette.concolic.knarr.runtime.PathConditionWrapper;
import edu.neu.ccs.prl.galette.concolic.knarr.runtime.PathExplorer;
import edu.neu.ccs.prl.galette.concolic.knarr.runtime.PathUtils;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Map;

/**
 * Automatic path exploration for the io -> hvac -> ducts case study (hvac-building-integration).
 *
 * <p>Two symbolic integers, discovered in this order:
 *
 * <ul>
 *   <li>var_0, fireDamperX: entered once in io2hvac and constrained in two consistency preservation steps
 *       that write to two different metamodels. Hop 1, io2hvac (hvac model): 0 &lt;= x &lt;= room.length and
 *       duct.x &lt;= x &lt;= duct.x + duct.length, otherwise x falls back to 0. Hop 2, hvac2ducts (ducts model),
 *       triggered transitively: which fire wall and which duct segment contain x.
 *   <li>var_1, ductChoice: asked by hvac2ducts only if no duct segment runs at x (0 = merge with the nearest
 *       compatible duct, 1 = new duct from the room border, otherwise invalid).
 * </ul>
 *
 * <p>Hop-2 constraints on x only appear if Galette propagates the input's taint tag through hvac::Position.x.
 * Scenario: see hvac-building-integration Test. Expected: 15 paths.
 */
public class AutomaticHvacPathExploration {

    private static final int INITIAL_X = 0;
    private static final int INITIAL_CHOICE = 0;

    public static void main(String[] args) {
        System.out.println("[AutomaticHvacPathExploration:main] CoCoPath: io -> hvac -> ducts");

        AutomaticVitruvPathExplorationHelper.verifyInstrumentation();
        AutomaticVitruvPathExplorationHelper.initializeEMF();
        Object testInstance = AutomaticVitruvPathExplorationHelper.loadVitruviusTestClass();

        PathExplorer explorer = new PathExplorer();
        System.out.println(
                "[AutomaticHvacPathExploration:main] Variables: fireDamperX in [-1, 1001], " + "ductChoice in [-1, 2]");

        java.util.List<PathExplorer.PathRecord> paths = explorer.exploreAllBranches(
                Arrays.asList(INITIAL_X, INITIAL_CHOICE), inputs -> executeWithInputs(testInstance, inputs));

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
        int x = (Integer) inputs.getOrDefault("var_0", INITIAL_X);
        int choice = (Integer) inputs.getOrDefault("var_1", INITIAL_CHOICE);

        Path workDir =
                AutomaticVitruvPathExplorationHelper.createWorkingDirectory("galette-output-hvac", x + "_" + choice);
        PathUtils.resetPC();

        try {
            Method insertFireDamper =
                    testInstance.getClass().getMethod("insertFireDamper", Path.class, int.class, int.class);
            insertFireDamper.invoke(testInstance, workDir, x, choice);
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
