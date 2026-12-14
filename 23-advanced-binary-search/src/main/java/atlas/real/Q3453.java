package atlas.real;

/**
 * 3453. Separate Squares I: the height of a horizontal line that puts half the area above it and half below,
 * which is a real-valued answer found by halving.
 */
public final class Q3453 {

    private static final int HALVINGS = 100;

    private Q3453() {
    }

    /** The lowest line height at which the area below the line is at least half the total area. */
    public static double separateSquares(int[][] squares) {
        if (squares == null || squares.length == 0) {
            throw new IllegalArgumentException("at least one square is needed");
        }
        double top = 0.0;
        double total = 0.0;
        for (int[] square : squares) {
            if (square == null || square.length < 3 || square[2] <= 0) {
                throw new IllegalArgumentException("each square needs a positive side");
            }
            top = Math.max(top, square[1] + square[2]);
            total += (double) square[2] * square[2];
        }
        double half = total / 2.0;
        double low = 0.0;
        double high = top;
        for (int step = 0; step < HALVINGS; step++) {
            double middle = (low + high) / 2.0;
            if (areaBelow(squares, middle) < half) {
                low = middle;
            } else {
                high = middle;
            }
        }
        return high;
    }

    /** The area of every square that sits below the given line, counting overlaps once per square. */
    public static double areaBelow(int[][] squares, double line) {
        double total = 0.0;
        for (int[] square : squares) {
            double top = square[1] + square[2];
            double height = Math.min(top, line) - square[1];
            if (height > 0.0) {
                total += height * square[2];
            }
        }
        return total;
    }
}
