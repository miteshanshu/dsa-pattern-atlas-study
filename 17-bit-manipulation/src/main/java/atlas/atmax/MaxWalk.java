package atlas.atmax;

/** Two ways to the largest XOR of a pair: a binary trie, and a greedy walk over prefixes. */
public final class MaxWalk {

    private MaxWalk() {
    }

    /** Builds a trie of the values' bits and asks each value for its best partner. */
    public static MaxStats trie(int[] values) {
        require(values);
        int[][] child = new int[2][values.length * 32 + 2];
        int nodes = 1;
        for (int value : values) {
            int node = 0;
            for (int bit = 30; bit >= 0; bit--) {
                int side = (value >>> bit) & 1;
                if (child[side][node] == 0) {
                    child[side][node] = nodes++;
                }
                node = child[side][node];
            }
        }
        int best = 0;
        for (int value : values) {
            int node = 0;
            int found = 0;
            for (int bit = 30; bit >= 0; bit--) {
                int side = (value >>> bit) & 1;
                int wanted = 1 - side;
                if (child[wanted][node] != 0) {
                    found |= 1 << bit;
                    node = child[wanted][node];
                } else {
                    node = child[side][node];
                }
            }
            best = Math.max(best, found);
        }
        return new MaxStats(values.length * 62, 31, best);
    }

    /** Grows the answer one bit at a time, keeping only the prefixes that could produce it. */
    public static MaxStats greedy(int[] values) {
        require(values);
        int best = 0;
        int steps = 0;
        for (int bit = 30; bit >= 0; bit--) {
            best <<= 1;
            java.util.Set<Integer> prefixes = new java.util.HashSet<>();
            for (int value : values) {
                prefixes.add(value >>> bit);
                steps++;
            }
            int wanted = best | 1;
            for (int prefix : prefixes) {
                if (prefixes.contains(prefix ^ wanted)) {
                    best = wanted;
                    break;
                }
            }
        }
        return new MaxStats(steps, 31, best);
    }

    private static void require(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (values.length == 0) {
            throw new IllegalArgumentException("empty values");
        }
        for (int value : values) {
            if (value < 0) {
                throw new IllegalArgumentException("negative value " + value);
            }
        }
    }
}
