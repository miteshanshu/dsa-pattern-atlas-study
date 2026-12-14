package atlas.atring;

/** Prints the ring's index trace, its counts, and the official examples of the two problems. */
public final class RingDemo {
    private RingDemo() {}

    public static void main(String[] args) {
        CircularQueue queue = new CircularQueue(4);
        RingOracle oracle = new RingOracle();
        System.out.println("capacity " + queue.capacity() + " head " + queue.head() + " tail " + queue.tail());
        for (int value : new int[] {10, 20, 30, 40}) {
            System.out.println("offer " + value + " " + queue.offer(value) + " head " + queue.head() + " tail " + queue.tail() + " size " + queue.size());
            oracle.offer(value);
        }
        System.out.println("full  offer 50 " + queue.offer(50));
        System.out.println("peek  " + queue.peek() + " " + oracle.peek());
        System.out.println("poll  " + queue.poll() + " head " + queue.head() + " tail " + queue.tail() + " " + oracle.poll());
        System.out.println("poll  " + queue.poll() + " head " + queue.head() + " tail " + queue.tail() + " " + oracle.poll());
        System.out.println("offer 50 " + queue.offer(50) + " head " + queue.head() + " tail " + queue.tail() + " size " + queue.size());
        System.out.println("peek  " + queue.peek() + " " + oracle.peek());
        System.out.println("counts " + queue.stats());
        System.out.println("index next 3 of 4 " + RingIndex.next(3, 4) + " step 3 by 3 " + RingIndex.step(3, 3, 4)
                + " distance 2 to 1 " + RingIndex.distance(2, 1, 4) + " wraps 3 to 5 " + RingIndex.wrapCount(3, 5, 4));
        Q622 design = new Q622(3);
        System.out.println("622   " + design.enQueue(1) + design.enQueue(2) + design.enQueue(3) + design.enQueue(4)
                + " rear " + design.Rear() + " full " + design.isFull() + " deq " + design.deQueue()
                + " enq " + design.enQueue(4) + " rear " + design.Rear());
        Q1823 game = new Q1823();
        System.out.println("1823  " + game.findTheWinner(5, 2) + " " + game.findTheWinner(6, 5));
    }
}
