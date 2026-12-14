package atlas.atbtrie;

/** Prints the lesson walk, the oracle and both problems' official examples. */
public final class BitTrieDemo {

    private BitTrieDemo() {
    }

    public static void main(String[] args) {
        BitTrieWalk trie = new BitTrieWalk();
        int[] lesson = {1, 2, 3};
        for (int value : lesson) {
            trie.insert(value);
        }
        long below = trie.countBelow(3, 2);
        System.out.println("lesson: one, two and three");
        System.out.println("nodes " + trie.nodes() + " steps " + trie.steps() + " counted " + below);
        System.out.println("pairs two to six -> " + Q1803.countPairs(lesson, 2, 6));
        System.out.println("oracle two to six -> " + TrieOracle.countPairs(lesson, 2, 6));
        System.out.println("all agree " + (Q1803.countPairs(lesson, 2, 6) == TrieOracle.countPairs(lesson, 2, 6)));
        System.out.println("1803 first -> " + Q1803.countPairs(new int[] {1, 4, 2, 7}, 2, 6));
        System.out.println("1803 second -> " + Q1803.countPairs(new int[] {9, 8, 4, 2, 1}, 5, 14));
        Q208 words = new Q208();
        words.insert("apple");
        System.out.println("208 search apple -> " + words.search("apple"));
        System.out.println("208 search app -> " + words.search("app"));
        System.out.println("208 startsWith app -> " + words.startsWith("app"));
        words.insert("app");
        System.out.println("208 search app after insert -> " + words.search("app"));
    }
}
