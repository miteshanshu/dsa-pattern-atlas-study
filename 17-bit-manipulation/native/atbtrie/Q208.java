package atlas.atbtrie;

/** 208. Implement Trie (Prefix Tree). */
public final class Q208 {

    private int[][] child = new int[26][1];
    private boolean[] ends = new boolean[1];
    private int nodes = 1;

    public Q208() {
        for (int letter = 0; letter < 26; letter++) {
            child[letter][0] = -1;
        }
    }

    public void insert(String word) {
        require(word);
        int node = 0;
        for (int i = 0; i < word.length(); i++) {
            int letter = word.charAt(i) - 'a';
            node = step(node, letter);
        }
        ends[node] = true;
    }

    public boolean search(String word) {
        require(word);
        int node = 0;
        for (int i = 0; i < word.length(); i++) {
            node = child[word.charAt(i) - 'a'][node];
            if (node < 0) {
                return false;
            }
        }
        return ends[node];
    }

    public boolean startsWith(String prefix) {
        require(prefix);
        int node = 0;
        for (int i = 0; i < prefix.length(); i++) {
            node = child[prefix.charAt(i) - 'a'][node];
            if (node < 0) {
                return false;
            }
        }
        return true;
    }

    public int nodes() {
        return nodes;
    }

    private int step(int node, int letter) {
        if (letter < 0 || letter > 25) {
            throw new IllegalArgumentException("letter out of range");
        }
        int next = child[letter][node];
        if (next >= 0) {
            return next;
        }
        next = nodes++;
        widen();
        child[letter][node] = next;
        return next;
    }

    private void widen() {
        if (nodes <= ends.length) {
            return;
        }
        int capacity = ends.length * 2;
        for (int letter = 0; letter < 26; letter++) {
            int[] grown = java.util.Arrays.copyOf(child[letter], capacity);
            java.util.Arrays.fill(grown, child[letter].length, capacity, -1);
            child[letter] = grown;
        }
        boolean[] more = java.util.Arrays.copyOf(ends, capacity);
        ends = more;
    }

    private static void require(String word) {
        if (word == null) {
            throw new IllegalArgumentException("null word");
        }
    }
}
