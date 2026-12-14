package atlas.atfifo;

/** Prints the operation lesson, the refusals at both ends, and the official examples of the two problems. */
public final class FifoDemo {
    private FifoDemo() {}

    public static void main(String[] args) {
        FifoQueue queue = new FifoQueue(3);
        FifoOracle oracle = new FifoOracle();
        System.out.println("capacity " + queue.capacity());
        for (int value : new int[] {5, 9, 2}) {
            queue.offer(value);
            oracle.offer(value);
        }
        System.out.println("full     offer 11 " + queue.offer(11) + " " + queue.size());
        System.out.println("peek     " + queue.peek() + " " + oracle.peek());
        System.out.println("poll     " + queue.poll() + " " + oracle.poll());
        System.out.println("poll     " + queue.poll() + " " + oracle.poll());
        System.out.println("offer 7  " + queue.offer(7) + " " + oracle.offer(7) + " " + queue.size());
        System.out.println("peek     " + queue.peek() + " " + oracle.peek());
        System.out.println("poll     " + queue.poll() + " " + oracle.poll());
        System.out.println("poll     " + queue.poll() + " " + oracle.poll());
        System.out.println("empty    " + queue.isEmpty() + " size " + queue.size());
        System.out.println("counts   " + queue.stats());
        Q933 counter = new Q933();
        System.out.println("933      " + counter.ping(1) + " " + counter.ping(100) + " " + counter.ping(3001) + " " + counter.ping(3002));
        Q1700 lunch = new Q1700();
        System.out.println("1700 a   " + lunch.countStudents(new int[] {1, 1, 0, 0}, new int[] {0, 1, 0, 1}));
        System.out.println("1700 b   " + lunch.countStudents(new int[] {1, 1, 1, 0, 0, 1}, new int[] {1, 0, 0, 0, 1, 1}));
    }
}
