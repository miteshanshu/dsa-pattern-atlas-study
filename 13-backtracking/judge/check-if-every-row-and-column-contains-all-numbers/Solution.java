class Solution {
    public boolean checkValid(int[][] matrix) {
        int n = matrix.length;
        for (int row = 0; row < n; row++) {
            boolean[] seen = new boolean[n + 1];
            for (int column = 0; column < n; column++) {
                int value = matrix[row][column];
                if (value < 1 || value > n || seen[value]) {
                    return false;
                }
                seen[value] = true;
            }
        }
        for (int column = 0; column < n; column++) {
            boolean[] seen = new boolean[n + 1];
            for (int row = 0; row < n; row++) {
                int value = matrix[row][column];
                if (value < 1 || value > n || seen[value]) {
                    return false;
                }
                seen[value] = true;
            }
        }
        return true;
    }
}
