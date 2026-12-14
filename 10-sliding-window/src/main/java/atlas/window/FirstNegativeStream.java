package atlas.window;

import java.util.ArrayDeque;
import java.util.Optional;

/** Single-threaded, fixed-width online stream. Retains negative candidates only. */
public final class FirstNegativeStream {
    public record WindowAnswer(long start, long endExclusive,
                               long firstNegativeIndex, int firstNegativeValue) {
        public WindowAnswer {
            if (start < 0 || endExclusive <= start) throw new IllegalArgumentException("invalid range");
            if (firstNegativeIndex == -1) {
                if (firstNegativeValue != 0) throw new IllegalArgumentException("missing value must be zero");
            } else if (firstNegativeIndex < start || firstNegativeIndex >= endExclusive
                    || firstNegativeValue >= 0) {
                throw new IllegalArgumentException("invalid negative witness");
            }
        }
    }
    private record Candidate(long index, int value) { }
    private final int width;
    private final ArrayDeque<Candidate> candidates = new ArrayDeque<>();
    private long count;

    public FirstNegativeStream(int width) {
        if (width <= 0) throw new IllegalArgumentException("width must be positive");
        this.width = width;
    }

    /** Empty only during warm-up. A complete no-match window has index -1 and value zero. */
    public Optional<WindowAnswer> accept(int value) {
        if (count == Long.MAX_VALUE) throw new IllegalStateException("stream index exhausted");
        long index = count;
        long left = index - width + 1;
        while (!candidates.isEmpty() && candidates.peekFirst().index() < left) {
            candidates.removeFirst();
        }
        if (value < 0) candidates.addLast(new Candidate(index, value));
        count++;
        if (count < width) return Optional.empty();
        Candidate first = candidates.peekFirst();
        return Optional.of(new WindowAnswer(left, count,
                first == null ? -1 : first.index(), first == null ? 0 : first.value()));
    }

    public long count() { return count; }
    public int retainedCandidates() { return candidates.size(); }
}
