package atlas.attwostack;

/** Prints the two-stack lesson, the transfer count, and the official examples of the two problems. */
public final class StackQueueDemo {
    private StackQueueDemo() {}

    public static void main(String[] args) {
        StackQueue queue = new StackQueue(2);
        StackQueueOracle oracle = new StackQueueOracle();
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);
        oracle.offer(1);
        oracle.offer(2);
        oracle.offer(3);
        System.out.println("filled  size " + queue.size() + " inbox " + queue.inboxStats() + " outbox " + queue.outboxStats());
        System.out.println("poll    " + queue.poll() + " " + oracle.poll() + " transfers " + queue.transfers());
        queue.offer(4);
        oracle.offer(4);
        System.out.println("peek    " + queue.peek() + " " + oracle.peek() + " size " + queue.size());
        StringBuilder order = new StringBuilder();
        while (!queue.isEmpty()) {
            order.append(queue.poll()).append(' ');
            oracle.poll();
        }
        System.out.println("order   " + order.toString().trim());
        System.out.println("counts  offers " + queue.offers() + " polls " + queue.polls() + " peeks " + queue.peeks()
                + " transfers " + queue.transfers());
        System.out.println("stacks  inbox " + queue.inboxStats() + " outbox " + queue.outboxStats());
        TwoStackQueue lcci = new TwoStackQueue();
        lcci.push(1);
        lcci.push(2);
        System.out.println("queue   " + lcci.peek() + " " + lcci.pop() + " " + lcci.empty());
        Q2696 shrink = new Q2696();
        System.out.println("2696    " + shrink.minLength("ABFCACDB") + " " + shrink.minLength("ACBBD"));
        Q1003 valid = new Q1003();
        System.out.println("1003    " + valid.isValid("aabcbc") + " " + valid.isValid("abcabcababcc") + " " + valid.isValid("abccba"));
    }
}
