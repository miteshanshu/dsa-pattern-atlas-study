package atlas.twopointers;

import java.util.Objects;

/** Read-only maximum rectangles between two nonnegative vertical walls. */
public final class ContainerDominance {
    private ContainerDominance() {}

    /** Any maximizing pair. Each walk keeps its first measured optimum, not all tied optima. */
    public record Result(long area, int left, int right, long pairsMeasured, long endpointsRetired) {}

    public static Result allPairs(int[] heights) {
        validate(heights, null);
        return enumerate(heights, null);
    }

    public static Result shorterEnd(int[] heights) {
        validate(heights, null);
        return converge(heights, null, false);
    }

    public static Result skipDominated(int[] heights) {
        validate(heights, null);
        return converge(heights, null, true);
    }

    public static Result allPairsAt(int[] positions, int[] heights) {
        Objects.requireNonNull(positions, "positions");
        validate(heights, positions);
        return enumerate(heights, positions);
    }

    public static Result shorterEndAt(int[] positions, int[] heights) {
        Objects.requireNonNull(positions, "positions");
        validate(heights, positions);
        return converge(heights, positions, false);
    }

    public static Result skipDominatedAt(int[] positions, int[] heights) {
        Objects.requireNonNull(positions, "positions");
        validate(heights, positions);
        return converge(heights, positions, true);
    }

    private static Result enumerate(int[] h, int[] x) {
        long best = -1, measured = 0;
        int bestLeft = -1, bestRight = -1;
        for (int left = 0; left < h.length; left++) {
            for (int right = left + 1; right < h.length; right++) {
                long area = width(x, left, right) * Math.min(h[left], h[right]);
                measured++;
                if (area > best) {
                    best = area;
                    bestLeft = left;
                    bestRight = right;
                }
            }
        }
        return new Result(Math.max(0, best), bestLeft, bestRight, measured, 0);
    }

    private static Result converge(int[] h, int[] x, boolean skipRuns) {
        int left = 0, right = h.length - 1, bestLeft = -1, bestRight = -1;
        long best = -1, measured = 0, retired = 0;
        while (left < right) {
            int cap = Math.min(h[left], h[right]);
            long area = width(x, left, right) * cap;
            measured++;
            if (area > best) {
                best = area;
                bestLeft = left;
                bestRight = right;
            }
            if (skipRuns) {
                // Every removed wall is no higher than this recorded cap and has less width.
                while (left < right && h[left] <= cap) { left++; retired++; }
                while (left < right && h[right] <= cap) { right--; retired++; }
            } else if (h[left] <= h[right]) {
                left++;
                retired++;
            } else {
                right--;
                retired++;
            }
        }
        return new Result(Math.max(0, best), bestLeft, bestRight, measured, retired);
    }

    private static long width(int[] x, int left, int right) {
        // Widen before subtraction. Full-int ordered coordinates can be 4294967295 apart.
        return x == null ? (long) right - left : (long) x[right] - x[left];
    }

    private static void validate(int[] h, int[] x) {
        Objects.requireNonNull(h, "heights");
        if (x != null && x.length != h.length)
            throw new IllegalArgumentException("positions and heights need equal lengths");
        for (int i = 0; i < h.length; i++) {
            if (h[i] < 0) throw new IllegalArgumentException("negative height");
            if (x != null && i > 0 && x[i] <= x[i - 1])
                throw new IllegalArgumentException("positions must be strictly increasing");
        }
    }
}
