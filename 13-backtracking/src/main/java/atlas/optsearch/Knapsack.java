package atlas.optsearch;

/**
 * The largest value a bag of fixed capacity can carry, chosen item by item. The plain walk tries the take branch and
 * the skip branch with no bound. The bounded walk stops a branch when even a fractional fill of the items left cannot
 * beat the best value already found. The ordered walk sorts the items by value per unit of weight first, so the best
 * value is found early and the bound then cuts more branches. The counters of the last run are kept.
 */
public final class Knapsack {
    private int calls;
    private int takes;
    private int pruned;
    private int deepest;
    private int best;
    private int[] weight;
    private int[] value;
    private int capacity;

    public int plain(int[] weights, int[] values, int limit) {
        reset();
        if (weights == null || values == null || weights.length != values.length || weights.length == 0 || limit < 0) {
            return 0;
        }
        weight = weights.clone();
        value = values.clone();
        capacity = limit;
        walk(0, 0, 0);
        return best;
    }

    public int bounded(int[] weights, int[] values, int limit) {
        reset();
        if (weights == null || values == null || weights.length != values.length || weights.length == 0 || limit < 0) {
            return 0;
        }
        weight = weights.clone();
        value = values.clone();
        capacity = limit;
        walkLoose(0, 0, 0);
        return best;
    }

    public int ordered(int[] weights, int[] values, int limit) {
        reset();
        if (weights == null || values == null || weights.length != values.length || weights.length == 0 || limit < 0) {
            return 0;
        }
        int n = weights.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        java.util.Arrays.sort(order, (a, b) -> {
            long left = (long) values[b] * weights[a];
            long right = (long) values[a] * weights[b];
            return left < right ? -1 : (left > right ? 1 : Integer.compare(a, b));
        });
        weight = new int[n];
        value = new int[n];
        for (int i = 0; i < n; i++) {
            weight[i] = weights[order[i]];
            value[i] = values[order[i]];
        }
        capacity = limit;
        walkBounded(0, 0, 0);
        return best;
    }

    public int calls() { return calls; }

    public int takes() { return takes; }

    public int pruned() { return pruned; }

    public int deepest() { return deepest; }

    private void reset() {
        calls = 0;
        takes = 0;
        pruned = 0;
        deepest = 0;
        best = 0;
    }

    private void walk(int index, int used, int carried) {
        calls++;
        if (index == weight.length) {
            best = Math.max(best, carried);
            return;
        }
        walk(index + 1, used, carried);
        if (used + weight[index] <= capacity) {
            takes++;
            deepest = Math.max(deepest, index + 1);
            walk(index + 1, used + weight[index], carried + value[index]);
        }
    }

    private void walkLoose(int index, int used, int carried) {
        calls++;
        if (carried > best) {
            best = carried;
        }
        if (index == weight.length) {
            return;
        }
        if (carried + rest(index) <= best) {
            pruned++;
            return;
        }
        walkLoose(index + 1, used, carried);
        if (used + weight[index] <= capacity) {
            takes++;
            deepest = Math.max(deepest, index + 1);
            walkLoose(index + 1, used + weight[index], carried + value[index]);
        }
    }

    private int rest(int index) {
        int sum = 0;
        for (int i = index; i < weight.length; i++) {
            sum += value[i];
        }
        return sum;
    }

    private void walkBounded(int index, int used, int carried) {
        calls++;
        if (carried > best) {
            best = carried;
        }
        if (index == weight.length) {
            return;
        }
        if (bound(index, used, carried) <= best) {
            pruned++;
            return;
        }
        walkBounded(index + 1, used, carried);
        if (used + weight[index] <= capacity) {
            takes++;
            deepest = Math.max(deepest, index + 1);
            walkBounded(index + 1, used + weight[index], carried + value[index]);
        }
    }

    private int bound(int index, int used, int carried) {
        int room = capacity - used;
        int reach = carried;
        for (int i = index; i < weight.length && room > 0; i++) {
            if (weight[i] <= room) {
                room -= weight[i];
                reach += value[i];
            } else {
                reach += (int) ((long) value[i] * room / weight[i]);
                room = 0;
            }
        }
        return reach;
    }
}
