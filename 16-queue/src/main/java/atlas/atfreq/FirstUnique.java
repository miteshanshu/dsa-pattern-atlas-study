package atlas.atfreq;

/** Answers the first character in a stream that has not repeated: a line trimmed while its front count is above one. */
public final class FirstUnique {
    private final CharQueue line;
    private final CountTable table;
    private int fed;

    public FirstUnique() {
        this(2);
    }

    public FirstUnique(int capacity) {
        line = new CharQueue(capacity);
        table = new CountTable();
    }

    public char feed(char value) {
        table.bump(value);
        line.enqueue(value);
        fed++;
        while (!line.isEmpty() && table.count(line.front()) > 1) {
            line.dequeue();
        }
        return line.isEmpty() ? '#' : line.front();
    }

    public StreamStats stats() {
        return new StreamStats(fed, line.dequeues(), line.size(), line.peak(), table.repeats());
    }
}
