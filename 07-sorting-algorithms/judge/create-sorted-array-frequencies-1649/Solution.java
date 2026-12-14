class Solution {
    public int createSortedArray(int[] instructions) {
        int max = 0;
        for (int value : instructions) max = Math.max(max, value);
        int[] tree = new int[max + 1];
        long cost = 0;
        for (int seen = 0; seen < instructions.length; seen++) {
            int value = instructions[seen];
            int less = prefix(tree, value - 1);
            int lessOrEqual = prefix(tree, value);
            cost = (cost + Math.min(less, seen - lessOrEqual)) % 1_000_000_007L;
            for (int at = value; at < tree.length; at += at & -at) tree[at]++;
        }
        return (int) cost;
    }
    private int prefix(int[] tree, int at) {
        int total = 0;
        while (at > 0) {
            total += tree[at];
            at -= at & -at;
        }
        return total;
    }
}
