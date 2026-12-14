package atlas.atrotate;

/** A stack built on one queue: a pop rotates the newest value to the front, then removes it. */
public final class RotatingStack {
    private final IntQueue queue;
    private int pushes;
    private int pops;
    private int peeks;
    private int rotations;
    private int peak;

    public RotatingStack(int capacity) {
        queue = new IntQueue(capacity);
    }

    public void push(int value) {
        queue.enqueue(value);
        pushes++;
        peak = Math.max(peak, queue.size());
    }

    public int pop() {
        if (queue.isEmpty()) {
            throw new IllegalStateException("pop on an empty stack");
        }
        rotate(queue.size() - 1);
        pops++;
        return queue.dequeue();
    }

    public int peek() {
        if (queue.isEmpty()) {
            throw new IllegalStateException("peek on an empty stack");
        }
        rotate(queue.size() - 1);
        int value = queue.front();
        rotate(1);
        peeks++;
        return value;
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public int size() {
        return queue.size();
    }

    public int rotations() {
        return rotations;
    }

    public String line() {
        return queue.line();
    }

    public RotationStats stats() {
        return new RotationStats(pushes, pops, peeks, rotations, peak);
    }

    private void rotate(int times) {
        for (int i = 0; i < times; i++) {
            queue.rotate();
            rotations++;
        }
    }
}
