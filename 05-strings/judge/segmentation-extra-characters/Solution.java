class Solution {
    private static final class Node {
        Node[] next = new Node[26];
        boolean terminal;
    }

    public int minExtraChar(String s, String[] dictionary) {
        Node root = new Node();
        for (String word : dictionary) {
            Node node = root;
            for (int i = 0; i < word.length(); i++) {
                int c = word.charAt(i) - 'a';
                if (node.next[c] == null) node.next[c] = new Node();
                node = node.next[c];
            }
            node.terminal = true;
        }
        int[] best = new int[s.length() + 1];
        for (int start = s.length() - 1; start >= 0; start--) {
            best[start] = 1 + best[start + 1];
            Node node = root;
            for (int end = start; end < s.length(); end++) {
                node = node.next[s.charAt(end) - 'a'];
                if (node == null) break;
                if (node.terminal) best[start] = Math.min(best[start], best[end + 1]);
            }
        }
        return best[0];
    }
}
