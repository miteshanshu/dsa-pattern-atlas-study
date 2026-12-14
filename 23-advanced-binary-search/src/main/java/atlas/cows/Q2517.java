package atlas.cows;

import java.util.Arrays;

/**
 * 2517. Maximum Tastiness of Candy Basket.
 *
 * <p>The tastiness of a basket is the smallest difference between two of its prices, so a basket has tastiness
 * at least {@code gap} exactly when its prices can be chosen so that no two are closer than the gap. That is
 * the same greedy pass as the row's own problem: sort the prices and take the first, then the first price that
 * clears the gap from the one taken. The largest gap whose pass reaches the required number of candies is the
 * answer, found by halving the range from zero to the spread of the prices.
 */
public final class Q2517 {
    private Q2517() { }

    /** Largest tastiness reachable with a basket of the given size. */
    public static int maxTastiness(int[] price, int k) {
        int[] sorted = Arrays.copyOf(price, price.length);
        Arrays.sort(sorted);
        long low = 0;
        long high = sorted[sorted.length - 1] - sorted[0];
        long answer = 0;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (chosen(sorted, mid) >= k) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return (int) answer;
    }

    /** Candies that can be chosen with at least the gap between neighbours. The prices must be sorted. */
    static int chosen(int[] sorted, long gap) {
        int count = 1;
        long last = sorted[0];
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i] - last >= gap) {
                count++;
                last = sorted[i];
            }
        }
        return count;
    }
}
