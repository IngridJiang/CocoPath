package tools.vitruv.methodologisttemplate.consistency;

import java.lang.reflect.Method;

/**
 * Symbolic-execution hooks for the hand-edited reaction routines of the io -> hvac -> building case study.
 *
 * <p>Knarr/Galette classes are called via reflection (same pattern as tinybrake-integration), so the
 * reactions also run without CocoPath on the classpath; then every hook degrades to concrete execution.
 */
public final class SymbolicHooks {

    private static final String SYMBOLICATOR = "edu.neu.ccs.prl.galette.concolic.knarr.runtime.GaletteSymbolicator";
    private static final String COMPARISON = "edu.neu.ccs.prl.galette.concolic.knarr.runtime.SymbolicComparison";

    private SymbolicHooks() {}

    /**
     * Creates (first iteration) or reuses (later iterations) the symbolic integer {@code qualifiedName}
     * with domain [min, max] (inclusive). Returns the concrete value if Knarr is not available.
     */
    public static Integer makeSymbolicInt(String qualifiedName, int concreteValue, int min, int max) {
        try {
            Method m = Class.forName(SYMBOLICATOR)
                    .getMethod("getOrMakeSymbolicInt", String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            return (Integer) m.invoke(null, qualifiedName, concreteValue, min, max);
        } catch (Throwable t) {
            return concreteValue;
        }
    }

    /**
     * Evaluates {@code value op threshold} concretely and records the branch actually taken as a path
     * constraint on the symbolic variable carried by {@code value}'s taint tag (no tag: nothing is recorded).
     *
     * @param op one of "LT", "LE", "GT", "GE", "EQ", "NE"
     * @return the concrete outcome of the comparison
     */
    public static boolean branch(Integer value, String op, int threshold) {
        int v = value.intValue();
        boolean taken;
        switch (op) {
            case "LT":
                taken = v < threshold;
                break;
            case "LE":
                taken = v <= threshold;
                break;
            case "GT":
                taken = v > threshold;
                break;
            case "GE":
                taken = v >= threshold;
                break;
            case "EQ":
                taken = v == threshold;
                break;
            case "NE":
                taken = v != threshold;
                break;
            default:
                throw new IllegalArgumentException("Unknown operator " + op);
        }
        record(value, taken ? op : negate(op), threshold);
        return taken;
    }

    private static void record(Integer value, String op, int threshold) {
        try {
            Method m = Class.forName(COMPARISON)
                    .getMethod("symbolicVitruviusIfComparison", Integer.class, String.class, Integer.TYPE);
            m.invoke(null, value, op, threshold);
        } catch (Throwable t) {
            // Knarr not on the classpath: concrete execution only
        }
    }

    private static String negate(String op) {
        switch (op) {
            case "LT":
                return "GE";
            case "LE":
                return "GT";
            case "GT":
                return "LE";
            case "GE":
                return "LT";
            case "EQ":
                return "NE";
            case "NE":
                return "EQ";
            default:
                throw new IllegalArgumentException("Unknown operator " + op);
        }
    }
}
