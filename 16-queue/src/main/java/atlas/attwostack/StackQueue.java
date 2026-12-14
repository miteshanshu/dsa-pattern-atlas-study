package atlas.attwostack;

/**
 * A queue built from two stacks: offers go into the inbox, and a poll turns the inbox upside down into the
 * outbox once, then reads the outbox until it empties. Every value is moved between the stacks at most once.
 */
public final class StackQueue {
    private final IntStack inbox;
    private final IntStack outbox;
    private int offers;
    private int polls;
    private int transfers;
    private int peeks;

    public StackQueue(int capacity) {
        inbox = new IntStack(capacity);
        outbox = new IntStack(capacity);
    }

    public void offer(int value) {
        inbox.push(value);
        offers++;
    }

    public int poll() {
        fill();
        int value = outbox.pop();
        polls++;
        return value;
    }

    public int peek() {
        fill();
        peeks++;
        return outbox.peek();
    }

    public boolean isEmpty() {
        return inbox.isEmpty() && outbox.isEmpty();
    }

    public int size() {
        return inbox.size() + outbox.size();
    }

    private void fill() {
        if (!outbox.isEmpty()) {
            return;
        }
        if (inbox.isEmpty()) {
            throw new IllegalStateException("the queue is empty");
        }
        while (!inbox.isEmpty()) {
            outbox.push(inbox.pop());
            transfers++;
        }
    }

    public int transfers() {
        return transfers;
    }

    public int offers() {
        return offers;
    }

    public int polls() {
        return polls;
    }

    public int peeks() {
        return peeks;
    }

    public StackStats inboxStats() {
        return inbox.stats();
    }

    public StackStats outboxStats() {
        return outbox.stats();
    }
}
