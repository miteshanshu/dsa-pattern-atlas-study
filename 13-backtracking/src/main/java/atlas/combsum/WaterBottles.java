package atlas.combsum;

/** Problem 1518: drink every full bottle, then keep exchanging empties for full ones while it is possible. */
public final class WaterBottles {
    private WaterBottles() { }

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
