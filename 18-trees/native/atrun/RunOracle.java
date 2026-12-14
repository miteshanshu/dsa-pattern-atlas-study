package atlas.atrun;

/** The same answers read from the array form, so none comes from a walk over references. */
public final class RunOracle {

    private RunOracle() {
    }

    /** How many root to leaf paths in the slots add up to the target. */
    public static int hits(Integer[] slots, int target) {
        if (slots.length == 0 || slots[0] == null) {
            return 0;
        }
        return reach(slots, 0, 0, target);
    }

    private static int reach(Integer[] slots, int index, int sum, int target) {
        if (index >= slots.length || slots[index] == null) {
            return 0;
        }
        int next = sum + slots[index];
        int left = 2 * index + 1;
        int right = 2 * index + 2;
        if ((left >= slots.length || slots[left] == null) && (right >= slots.length || slots[right] == null)) {
            return next == target ? 1 : 0;
        }
        return reach(slots, left, next, target) + reach(slots, right, next, target);
    }

    /** How many root to leaf paths in the slots can be permuted into a palindrome. */
    public static int pseudoPalindromic(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return 0;
        }
        return count(slots, 0, new int[10]);
    }

    private static int count(Integer[] slots, int index, int[] parity) {
        if (index >= slots.length || slots[index] == null) {
            return 0;
        }
        parity[slots[index]] ^= 1;
        int left = 2 * index + 1;
        int right = 2 * index + 2;
        boolean leaf = (left >= slots.length || slots[left] == null) && (right >= slots.length || slots[right] == null);
        int found = 0;
        if (leaf) {
            int odd = 0;
            for (int digit = 1; digit <= 9; digit++) {
                odd += parity[digit];
            }
            found = odd <= 1 ? 1 : 0;
        } else {
            found += count(slots, left, parity);
            found += count(slots, right, parity);
        }
        parity[slots[index]] ^= 1;
        return found;
    }

    /** The largest difference between a slot's value and any of its ancestors. */
    public static int maxDifference(Integer[] slots) {
        int best = 0;
        for (int index = 0; index < slots.length; index++) {
            if (slots[index] == null) {
                continue;
            }
            int at = index;
            while (at > 0) {
                at = (at - 1) / 2;
                if (slots[at] != null) {
                    best = Math.max(best, Math.abs(slots[at] - slots[index]));
                }
            }
        }
        return best;
    }

    /** The array form written back as references. */
    public static RunNode fromSlots(Integer[] slots) {
        if (slots.length == 0 || slots[0] == null) {
            return null;
        }
        RunNode[] built = new RunNode[slots.length];
        for (int index = slots.length - 1; index >= 0; index--) {
            if (slots[index] == null) {
                continue;
            }
            RunNode node = new RunNode(slots[index]);
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            if (left < slots.length) {
                node.left = built[left];
            }
            if (right < slots.length) {
                node.right = built[right];
            }
            built[index] = node;
        }
        return built[0];
    }
}
