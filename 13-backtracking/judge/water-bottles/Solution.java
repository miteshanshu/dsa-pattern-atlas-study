/** Exact judge adapter for LeetCode 1518. */
class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int drunk = 0;
        int full = numBottles;
        int empty = 0;
        while (full > 0) {
            drunk += full;
            empty += full;
            full = empty / numExchange;
            empty = empty % numExchange;
        }
        return drunk;
    }
}
