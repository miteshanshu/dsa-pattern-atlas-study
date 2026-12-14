package atlas.atbtrie;

/** Compares every pair, which is the count the trie walk must reach. */
public final class TrieOracle {

    private TrieOracle() {
    }

    public static long countPairs(int[] values, int low, int high) {
        long counted = 0;
        for (int i = 0; i < values.length; i++) {
            for (int j = i + 1; j < values.length; j++) {
                int xor = values[i] ^ values[j];
                if (xor >= low && xor <= high) {
                    counted++;
                }
            }
        }
        return counted;
    }
}
