package atlas.atmin;

/** The same minima taken by scanning every window, used only to check the line. */
public final class WindowMinOracle {
    public int[] sweep(int[] values, int width) {
        int[] answers = new int[values.length - width + 1];
        for (int start = 0; start + width <= values.length; start++) {
            int best = values[start];
            for (int i = start + 1; i < start + width; i++) {
                best = Math.min(best, values[i]);
            }
            answers[start] = best;
        }
        return answers;
    }
}
