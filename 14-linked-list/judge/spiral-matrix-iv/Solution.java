class Solution {
    public int[][] spiralMatrix(int m, int n, ListNode head) {
        int[][] matrix = new int[m][n];
        for (int[] row : matrix) {
            java.util.Arrays.fill(row, -1);
        }
        ListNode node = head;
        int top = 0;
        int bottom = m - 1;
        int left = 0;
        int right = n - 1;
        while (top <= bottom && left <= right && node != null) {
            for (int column = left; column <= right && node != null; column++) {
                matrix[top][column] = node.val;
                node = node.next;
            }
            top++;
            for (int row = top; row <= bottom && node != null; row++) {
                matrix[row][right] = node.val;
                node = node.next;
            }
            right--;
            for (int column = right; column >= left && node != null; column--) {
                matrix[bottom][column] = node.val;
                node = node.next;
            }
            bottom--;
            for (int row = bottom; row >= top && node != null; row--) {
                matrix[row][left] = node.val;
                node = node.next;
            }
            left++;
        }
        return matrix;
    }
}
