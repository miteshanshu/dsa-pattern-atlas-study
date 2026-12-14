class Solution {
    public boolean isPerfectSquare(int num) {
        long low = 1, high = num;
        while (low <= high) {
            long middle = low + (high - low) / 2;
            long square = middle * middle;
            if (square == num) return true;
            if (square < num) low = middle + 1;
            else high = middle - 1;
        }
        return false;
    }
}
