class Solution {
    public boolean judgeSquareSum(int c) {
        for (long a = 0; a * a <= c; a++) {
            long remainder = c - a * a;
            long low = 0, high = remainder;
            while (low <= high) {
                long middle = low + (high - low) / 2;
                long square = middle * middle;
                if (square == remainder) return true;
                if (square < remainder) low = middle + 1;
                else high = middle - 1;
            }
        }
        return false;
    }
}
