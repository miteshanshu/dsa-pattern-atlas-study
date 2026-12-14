package atlas.atrotate;

/** A stack built on two queues: a push drains the full queue into the spare one, then swaps. */
public final class PairQueueStack {
    private IntQueue full;
    private IntQueue spare;
    private int pushes;
    private int pops;
    private int moves;
    private int peak;

    public PairQueueStack(int capacity) {
        full = new IntQueue(capacity);
        spare = new IntQueue(capacity);
    }

    public void push(int value) {
        spare.enqueue(value);
        while (!full.isEmpty()) {
            spare.enqueue(full.dequeue());
            moves++;
        }
        IntQueue swap = full;
        full = spare;
        spare = swap;
        pushes++;
        peak = Math.max(peak, full.size());
    }

    public int pop() {
        if (full.isEmpty()) {
            throw new IllegalStateException("pop on an empty stack");
        }
        pops++;
        return full.dequeue();
    }

    public int peek() {
        if (full.isEmpty()) {
            throw new IllegalStateException("peek on an empty stack");
        }
        return full.front();
    }

    public boolean isEmpty() {
        return full.isEmpty();
    }

    public int size() {
        return full.size();
    }

    public int moves() {
        return moves;
    }

    public String stats() {
        return "pushes " + pushes + " pops " + pops + " moves " + moves + " peak " + peak;
    }
}
