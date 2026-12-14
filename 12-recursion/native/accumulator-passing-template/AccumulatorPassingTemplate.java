import java.util.function.LongBinaryOperator;

/** Template: accumulator passing. A call is given a position and the answer so far. It folds the item at that position into the answer and makes the last call for the next position. At the end the answer so far is the answer. The loop form is the same function with the arguments turned into assignments. */
public final class AccumulatorPassingTemplate {
    private AccumulatorPassingTemplate() { }

    /** Folds the items from the first to the last, starting from the given value. An empty array gives the start value. */
    public static long reduce(int[] items, long start, LongBinaryOperator step) {
        if (items == null || step == null) throw new IllegalArgumentException("items and step are required");
        return go(items, 0, start, step);
    }

    private static long go(int[] items, int i, long acc, LongBinaryOperator step) {
        if (i == items.length) return acc;
        return go(items, i + 1, step.applyAsLong(acc, items[i]), step);
    }

    /** The same fold as a loop, which does not depend on the size of the stack. */
    public static long reduceLoop(int[] items, long start, LongBinaryOperator step) {
        if (items == null || step == null) throw new IllegalArgumentException("items and step are required");
        int i = 0;
        long acc = start;
        while (true) {
            if (i == items.length) return acc;
            acc = step.applyAsLong(acc, items[i]);
            i = i + 1;
        }
    }
}
