package atlas.atmono;

/** Answers the largest value in every window of a fixed width: a decreasing line of indexes, expired from the front. */
public final class WindowMax {
    private final int[] values;
    private final int width;
    private final MonotoneQueue queue;
    private final int[] answers;
    private int filled;

    public WindowMax(int[] values, int width) {
        if (width < 1) {
            throw new IllegalArgumentException("width must be at least one");
        }
        if (width > values.length) {
            throw new IllegalArgumentException("width must not exceed the number of values");
        }
        this.values = values.clone();
        this.width = width;
        queue = new MonotoneQueue(this.values);
        answers = new int[values.length - width + 1];
    }

    public int[] sweep() {
        for (int index = 0; index < values.length; index++) {
            queue.offer(index);
            if (index >= width - 1) {
                queue.expire(index - width + 1);
                answers[filled] = values[queue.front()];
                filled++;
            }
        }
        return answers.clone();
    }

    public WindowStats stats() {
        return new WindowStats(values.length, queue.line().pushes(), queue.line().popsBack(),
                queue.line().popsFront(), filled, queue.line().peak());
    }
}
