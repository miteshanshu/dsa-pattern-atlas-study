package atlas.greedy;

import java.util.Arrays;
import java.util.Random;

/** Prints the cases the connect-ropes row's ledger records. */
public final class ConnectRopesDemo {

    private ConnectRopesDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[] lesson = {4, 3, 2, 6};
        ConnectRopes.Run run = ConnectRopes.join(lesson);
        System.out.println("lesson cost " + run.cost() + " steps " + run.steps() + " queues "
                + ConnectRopes.joinByQueues(lesson).cost() + " brute " + ConnectRopes.brute(lesson));

        int[] three = {1, 2, 3};
        System.out.println("three ropes cost " + ConnectRopes.join(three).cost() + " queues "
                + ConnectRopes.joinByQueues(three).cost() + " brute " + ConnectRopes.brute(three));

        int[] one = {5};
        System.out.println("one rope cost " + ConnectRopes.join(one).cost() + " steps " + ConnectRopes.join(one).steps());

        int[] equal = {5, 5, 5, 5};
        System.out.println("equal ropes cost " + ConnectRopes.join(equal).cost() + " queues "
                + ConnectRopes.joinByQueues(equal).cost() + " brute " + ConnectRopes.brute(equal));

        Random random = new Random(2114);
        int agreed = 0;
        for (int trial = 0; trial < 200; trial++) {
            int size = random.nextInt(6) + 2;
            int[] ropes = new int[size];
            for (int i = 0; i < size; i++) {
                ropes[i] = random.nextInt(30) + 1;
            }
            if (ConnectRopes.brute(ropes) == ConnectRopes.join(ropes).cost()) {
                agreed++;
            }
        }
        System.out.println("two hundred sets agree " + agreed);

        int[] hundred = new int[100];
        for (int i = 0; i < 100; i++) {
            hundred[i] = random.nextInt(40) + 1;
        }
        System.out.println("a hundred ropes cost " + ConnectRopes.join(hundred).cost() + " queues "
                + ConnectRopes.joinByQueues(hundred).cost() + " steps " + ConnectRopes.join(hundred).steps());

        System.out.println("score 10,10,10,10,10 k 5 " + Q2530.maxKelements(new int[] {10, 10, 10, 10, 10}, 5)
                + " brute " + Q2530.brute(new int[] {10, 10, 10, 10, 10}, 5));
        System.out.println("score 1,10,3,3,3 k 3 " + Q2530.maxKelements(new int[] {1, 10, 3, 3, 3}, 3)
                + " brute " + Q2530.brute(new int[] {1, 10, 3, 3, 3}, 3));

        System.out.println("cpu 1,2 2,4 3,2 4,1 order "
                + Arrays.toString(Q1834.getOrder(new int[][] {{1, 2}, {2, 4}, {3, 2}, {4, 1}}))
                + " simulate " + Arrays.toString(Q1834.simulate(new int[][] {{1, 2}, {2, 4}, {3, 2}, {4, 1}})));
        System.out.println("cpu seven order "
                + Arrays.toString(Q1834.getOrder(new int[][] {{7, 10}, {7, 12}, {7, 5}, {7, 4}, {7, 2}}))
                + " simulate " + Arrays.toString(Q1834.simulate(new int[][] {{7, 10}, {7, 12}, {7, 5}, {7, 4}, {7, 2}})));
    }
}
