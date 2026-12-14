package atlas.atgen;

import java.util.ArrayList;
import java.util.List;

/** Generates the binary numbers from one upwards with a line: each value taken appends its two children. */
public final class BinaryGenerator {
    private final TextLine line;
    private final List<String> produced = new ArrayList<>();

    public BinaryGenerator(int capacity) {
        line = new TextLine(capacity);
    }

    public List<String> generate(int count) {
        if (count < 1) {
            throw new IllegalArgumentException("count must be at least one");
        }
        line.enqueue("1");
        while (produced.size() < count) {
            String value = line.dequeue();
            produced.add(value);
            line.enqueue(value + "0");
            line.enqueue(value + "1");
        }
        return List.copyOf(produced);
    }

    public GenStats stats() {
        return new GenStats(produced.size(), line.enqueues(), line.dequeues(), line.peak());
    }

    public int pending() {
        return line.size();
    }
}
