package atlas.stockspan;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * The stock span of every day, two ways: the scan that walks back day by day, and the monotonic stack that keeps each
 * day's price with the span it already covers, so one pop adds a whole run at once.
 */
public final class StockSpan {
    private StockSpan() {
    }

    /** The direct scan: from each day, walk back while the price is not greater than today's. */
    public static SpanResult brute(int[] prices) {
        int n = prices.length;
        int[] spans = new int[n];
        int reads = 0;
        for (int i = 0; i < n; i++) {
            int span = 1;
            for (int j = i - 1; j >= 0; j--) {
                reads++;
                if (prices[j] > prices[i]) {
                    break;
                }
                span++;
            }
            spans[i] = span;
        }
        return new SpanResult(spans, reads, 0, 0);
    }

    /**
     * The monotonic stack: each waiting day keeps its price and the span it already covers, the stack decreases from
     * the bottom to the top, and an arrival takes the whole span of every day it pops.
     */
    public static SpanResult stack(int[] prices) {
        int n = prices.length;
        int[] spans = new int[n];
        Deque<int[]> waiting = new ArrayDeque<>();
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = 0; i < n; i++) {
            reads++;
            int span = 1;
            while (!waiting.isEmpty() && waiting.peek()[0] <= prices[i]) {
                span += waiting.pop()[1];
                pops++;
            }
            waiting.push(new int[] {prices[i], span});
            pushes++;
            spans[i] = span;
        }
        return new SpanResult(spans, reads, pushes, pops);
    }
}
