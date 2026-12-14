package atlas.atmaskdp;

/** 1879. Minimum XOR Sum of Two Arrays. */
public final class Q1879 {

    private Q1879() {
    }

    public static int minimumXORSum(int[] first, int[] second) {
        if (first == null || second == null || first.length == 0 || first.length != second.length) {
            throw new IllegalArgumentException("lengths differ");
        }
        int size = first.length;
        int[][] cost = new int[size][size];
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                cost[row][column] = first[row] ^ second[column];
            }
        }
        return (int) MaskDpWalk.assign(cost).best();
    }
}
