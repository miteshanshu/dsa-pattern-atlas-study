package atlas.stockspan;

import java.util.Arrays;

/** What a stock span pass found: the span per day, the reads and the stack work. */
public final class SpanResult {
    private final int[] spans;
    private final int reads;
    private final int pushes;
    private final int pops;

    public SpanResult(int[] spans, int reads, int pushes, int pops) {
        this.spans = Arrays.copyOf(spans, spans.length);
        this.reads = reads;
        this.pushes = pushes;
        this.pops = pops;
    }

    public int[] spans() {
        return Arrays.copyOf(spans, spans.length);
    }

    public int at(int index) {
        return spans[index];
    }

    public int size() {
        return spans.length;
    }

    public int reads() {
        return reads;
    }

    public int pushes() {
        return pushes;
    }

    public int pops() {
        return pops;
    }

    public int waiting() {
        return pushes - pops;
    }

    public int total() {
        int sum = 0;
        for (int span : spans) {
            sum += span;
        }
        return sum;
    }
}
