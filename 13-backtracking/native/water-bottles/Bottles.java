/** Standalone native for problem 1518: drink the full bottles, then exchange the empties while it is possible. */
public final class Bottles {
    private Bottles() { }

    public static int numWaterBottles(int numBottles, int numExchange) {
        if (numBottles < 1 || numExchange < 2) {
            throw new IllegalArgumentException("numBottles must be positive and numExchange at least two");
        }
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
