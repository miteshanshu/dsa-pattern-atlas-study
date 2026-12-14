/** Check if Every Row and Column Contains All Numbers (LeetCode 2133), standalone: flags per line. */
public final class LatinCheck {
    public static boolean checkValid(int[][] matrix) {
        int n = matrix.length;
        for (int row = 0; row < n; row++) {
            boolean[] seen = new boolean[n + 1];
            for (int column = 0; column < n; column++) {
                int value = matrix[row][column];
                if (value < 1 || value > n || seen[value]) return false;
                seen[value] = true;
            }
        }
        for (int column = 0; column < n; column++) {
            boolean[] seen = new boolean[n + 1];
            for (int row = 0; row < n; row++) {
                int value = matrix[row][column];
                if (value < 1 || value > n || seen[value]) return false;
                seen[value] = true;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("valid -> " + checkValid(new int[][] {{1, 2, 3}, {3, 1, 2}, {2, 3, 1}}));
        System.out.println("invalid -> " + checkValid(new int[][] {{1, 1, 1}, {1, 2, 3}, {1, 2, 3}}));
    }
}
