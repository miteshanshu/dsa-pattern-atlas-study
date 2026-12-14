package atlas.atbtrie;

/** 1803. Count Pairs With XOR in a Range. */
public final class Q1803 {

    private Q1803() {
    }

    public static int countPairs(int[] values, int low, int high) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("no values");
        }
        if (low < 0 || high < low) {
            throw new IllegalArgumentException("bad range " + low + " " + high);
        }
        BitTrieWalk trie = new BitTrieWalk();
        long counted = 0;
        for (int value : values) {
            counted += trie.countBelow(value, (long) high + 1) - trie.countBelow(value, low);
            trie.insert(value);
        }
        return (int) counted;
    }
}
