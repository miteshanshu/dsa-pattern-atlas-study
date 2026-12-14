package atlas.atdeque;

/** Prints the double-ended lesson, the refusals, and the official examples of the two problems. */
public final class DequeDemo {
    private DequeDemo() {}

    public static void main(String[] args) {
        RingDeque deque = new RingDeque(4);
        DequeOracle oracle = new DequeOracle();
        System.out.println("capacity " + deque.capacity() + " head " + deque.head() + " tail " + deque.tail());
        deque.addLast(1); oracle.addLast(1);
        deque.addLast(2); oracle.addLast(2);
        deque.addFirst(0); oracle.addFirst(0);
        deque.addFirst(9); oracle.addFirst(9);
        System.out.println("order   " + deque.peekFirst() + " " + deque.peekLast() + " size " + deque.size()
                + " head " + deque.head() + " tail " + deque.tail());
        System.out.println("full    addLast 5 " + deque.addLast(5));
        System.out.println("peek    " + deque.peekFirst() + " " + oracle.peekFirst());
        System.out.println("pollLast " + deque.pollLast() + " " + oracle.pollLast());
        System.out.println("addLast 5 " + deque.addLast(5) + " " + oracle.addLast(5) + " size " + deque.size());
        System.out.println("pollFirst " + deque.pollFirst() + " " + oracle.pollFirst());
        System.out.println("peekLast " + deque.peekLast() + " " + oracle.peekLast());
        System.out.println("counts  " + deque.stats());
        Q641 design = new Q641(3);
        System.out.println("641     " + design.insertLast(1) + design.insertLast(2) + design.insertFront(3)
                + design.insertLast(4) + " del " + design.deleteLast() + " ins " + design.insertFront(4)
                + " front " + design.getFront() + " full " + design.isFull() + " del " + design.deleteLast()
                + " rear " + design.getRear());
        Q2073 tickets = new Q2073();
        System.out.println("2073    " + tickets.timeRequiredToBuy(new int[] {2, 3, 2}, 2) + " "
                + tickets.timeRequiredToBuy(new int[] {5, 1, 1, 1}, 0));
    }
}
