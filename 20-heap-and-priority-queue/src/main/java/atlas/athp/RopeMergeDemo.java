package atlas.athp;

import java.util.Random;

/** Runs the rope readings and prints what each counted. */
public final class RopeMergeDemo {

    private RopeMergeDemo() {
    }

    public static void main(String[] args) {
        show("four ropes", new int[] {4, 3, 2, 6});
        show("five ropes", new int[] {1, 2, 3, 4, 5});
        show("one rope", new int[] {10});
        show("no rope", new int[] {});
        show("two equal", new int[] {5, 5});
        show("uneven", new int[] {8, 4, 6, 12});
        thousand();
        System.out.println("3066 first " + Q3066.minOperations(new int[] {2, 11, 10, 1, 3}, 10));
        System.out.println("3066 second " + Q3066.minOperations(new int[] {1, 1, 2, 4, 9}, 20));
        System.out.println("2233 first " + Q2233.maximumProduct(new int[] {0, 4}, 5));
        System.out.println("2233 second " + Q2233.maximumProduct(new int[] {6, 3, 3, 2}, 2));
        System.out.println("2233 third " + Q2233.maximumProduct(new int[] {1}, 7));
    }

    private static void show(String name, int[] ropes) {
        RopeMerge.Run heap = RopeMerge.byHeap(ropes);
        RopeMerge.Run queues = RopeMerge.byTwoQueues(ropes);
        System.out.println(name + " heap cost " + heap.cost() + " plan " + heap.plan()
                + " merges " + heap.merges() + " pops " + heap.pops() + " pushes " + heap.pushes()
                + " queues cost " + queues.cost() + " same " + (heap.cost() == queues.cost()));
    }

    private static void thousand() {
        Random random = new Random(2017);
        int[] ropes = new int[1000];
        long total = 0;
        for (int i = 0; i < ropes.length; i++) {
            ropes[i] = 1 + random.nextInt(100);
            total += ropes[i];
        }
        RopeMerge.Run heap = RopeMerge.byHeap(ropes);
        RopeMerge.Run queues = RopeMerge.byTwoQueues(ropes);
        System.out.println("thousand cost " + heap.cost() + " queues " + queues.cost()
                + " same " + (heap.cost() == queues.cost())
                + " merges " + heap.merges() + " pops " + heap.pops() + " pushes " + heap.pushes()
                + " at least total " + (heap.cost() >= total)
                + " under half square " + (heap.cost() <= (long) 100 * 1000 * 10));
    }
}
