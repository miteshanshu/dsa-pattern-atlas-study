class Solution {
    public int countNegatives(int[][] grid) {
        int row = grid.length - 1, column = 0, count = 0;
        while (row >= 0 && column < grid[0].length) {
            if (grid[row][column] < 0) {
                count += grid[0].length - column;
                row--;
            } else column++;
        }
        return count;
    }
}
