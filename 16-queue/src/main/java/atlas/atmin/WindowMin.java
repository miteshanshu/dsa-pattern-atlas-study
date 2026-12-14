package atlas.atmin;

/** Answers the smallest value in every window of a fixed width: an increasing line of indexes, expired from the front. */
public final class WindowMin {
    private final int[] values;
    private final int width;
    private final RisingQueue queue;
    private final int[] answers;
    private int filled;

    public WindowMin(int[] values, int width) {
        if (width < 1) {
            throw new IllegalArgumentException("width must be at least one");
        }
        if (width > values.length) {
            throw new IllegalArgumentException("width must not exceed the number of values");
        }
        this.values = values.clone();
        this.width = width;
        queue = new RisingQueue(this.values);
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

    public MinStats stats() {
        return new MinStats(values.length, queue.line().pushes(), queue.line().popsBack(),
                queue.line().popsFront(), filled, queue.line().peak());
    }
}
