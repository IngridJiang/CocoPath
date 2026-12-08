package edu.neu.ccs.prl.galette.vitruvius;

import edu.neu.ccs.prl.galette.concolic.knarr.runtime.GaletteSymbolicator;
import edu.neu.ccs.prl.galette.concolic.knarr.runtime.PathConditionWrapper;
import edu.neu.ccs.prl.galette.concolic.knarr.runtime.PathExplorer;
import edu.neu.ccs.prl.galette.concolic.knarr.runtime.PathUtils;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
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
 * <p>Duct kind, occupancy and layout are not symbolic: the exploration runs once per duct network scenario
 * ({@code Test.scenarioNames()}), with the symbolic state reset in between. Hop-2 constraints on x only
 * appear if Galette propagates the input's taint tag through hvac::Position.x. Expected: 15 paths per scenario.
 */
public class AutomaticHvacPathExploration {

    private static final int INITIAL_X = 0;
    private static final int INITIAL_CHOICE = 0;

    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
        System.out.println("[AutomaticHvacPathExploration:main] CoCoPath: io -> hvac -> ducts");

        AutomaticVitruvPathExplorationHelper.verifyInstrumentation();
        AutomaticVitruvPathExplorationHelper.initializeEMF();
        Object testInstance = AutomaticVitruvPathExplorationHelper.loadVitruviusTestClass();
        List<String> scenarios = (List<String>)
                testInstance.getClass().getMethod("scenarioNames").invoke(null);

        System.out.println("[AutomaticHvacPathExploration:main] Variables: fireDamperX in [-1, 1001], "
                + "ductChoice in [-1, 2]; scenarios: " + scenarios);

        List<PathExplorer.PathRecord> allPaths = new ArrayList<>();
        Map<String, Integer> pathsPerScenario = new java.util.LinkedHashMap<>();
        for (int s = 0; s < scenarios.size(); s++) {
            String scenario = scenarios.get(s);
            System.out.println();
            System.out.println("[AutomaticHvacPathExploration:main] ===== Scenario " + scenario + " =====");
            GaletteSymbolicator.reset(); // fresh symbolic variables, so domain constraints are recorded again

            PathExplorer explorer = new PathExplorer();
            List<PathExplorer.PathRecord> paths = explorer.exploreAllBranches(
                    Arrays.asList(INITIAL_X, INITIAL_CHOICE),
                    inputs -> executeWithInputs(testInstance, scenario, inputs));

            for (PathExplorer.PathRecord path : paths) {
                System.out.println(
                        "Path " + path.pathId + ": inputs=" + path.inputs + ", constraints=" + path.constraints);
            }
            AutomaticVitruvPathExplorationHelper.exportMultiVarResults(
                    paths, "execution_paths_hvac_" + scenario + ".json");
            pathsPerScenario.put(scenario, paths.size());

            // Combined result: scenario index added as an input
            for (PathExplorer.PathRecord path : paths) {
                Map<String, Object> inputs = new HashMap<>(path.inputs);
                inputs.put("scenario", s);
                allPaths.add(
                        new PathExplorer.PathRecord(allPaths.size(), inputs, path.constraints, path.executionTimeMs));
            }
        }

        System.out.println();
        System.out.println("[AutomaticHvacPathExploration:main] Paths per scenario: " + pathsPerScenario);
        System.out.println("[AutomaticHvacPathExploration:main] Total paths explored: " + allPaths.size());

        AutomaticVitruvPathExplorationHelper.exportMultiVarResults(allPaths, "execution_paths_hvac.json");
        System.out.println("[AutomaticHvacPathExploration:main] Results saved to: execution_paths_hvac.json "
                + "(scenario = index in " + scenarios + ") and execution_paths_hvac_<scenario>.json");
        System.out.println(
                "[AutomaticHvacPathExploration:main] Generated models saved to: galette-output-hvac-<scenario>-*/");
    }

    private static PathConditionWrapper executeWithInputs(
            Object testInstance, String scenario, Map<String, Object> inputs) {
        int x = (Integer) inputs.getOrDefault("var_0", INITIAL_X);
        int choice = (Integer) inputs.getOrDefault("var_1", INITIAL_CHOICE);

        Path workDir = AutomaticVitruvPathExplorationHelper.createWorkingDirectory(
                "galette-output-hvac-" + scenario, x + "_" + choice);
        PathUtils.resetPC();

        try {
            Method insertFireDamper = testInstance
                    .getClass()
                    .getMethod("insertFireDamper", Path.class, String.class, int.class, int.class);
            insertFireDamper.invoke(testInstance, workDir, scenario, x, choice);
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
