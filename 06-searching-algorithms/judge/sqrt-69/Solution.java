class Solution {
    public int mySqrt(int x) {
        long low = 1, high = x, answer = 0;
        while (low <= high) {
            long middle = low + (high - low) / 2;
            if (middle <= x / middle) {
                answer = middle;
                low = middle + 1;
            } else high = middle - 1;
        }
        return (int) answer;
    }
}
