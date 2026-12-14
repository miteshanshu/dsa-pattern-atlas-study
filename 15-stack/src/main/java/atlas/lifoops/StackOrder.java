package atlas.lifoops;

/**
 * The orders a stack can produce when the values one to n are pushed in that order and pops may happen at any point.
 * A pop always takes the most recent push, so not every order is reachable.
 */
public final class StackOrder {
    private StackOrder() {
    }

    /** Whether the target order can be produced by pushing one to n in order and popping in between. */
    public static boolean reachable(int n, int[] target) {
        int[] stack = new int[n];
        int top = 0;
        int next = 1;
        for (int wanted : target) {
            while (top == 0 || stack[top - 1] != wanted) {
                if (next > n) {
                    return false;
                }
                stack[top++] = next++;
            }
            top--;
        }
        return true;
    }

    /** The order that pushing one to n and then popping everything produces. */
    public static int[] reversed(int n) {
        int[] out = new int[n];
        for (int i = 0; i < n; i++) {
            out[i] = n - i;
        }
        return out;
    }

    /** How many of the n factorial orders are reachable, counted by trying each one. */
    public static int reachableCount(int n) {
        int[] order = new int[n];
        for (int i = 0; i < n; i++) {
            order[i] = i + 1;
        }
        int[] count = new int[1];
        permute(order, 0, count);
        return count[0];
    }

    private static void permute(int[] order, int at, int[] count) {
        if (at == order.length) {
            if (reachable(order.length, order)) {
                count[0]++;
            }
            return;
        }
        for (int i = at; i < order.length; i++) {
            swap(order, at, i);
            permute(order, at + 1, count);
            swap(order, at, i);
        }
    }

    private static void swap(int[] values, int a, int b) {
        int held = values[a];
        values[a] = values[b];
        values[b] = held;
    }
}
