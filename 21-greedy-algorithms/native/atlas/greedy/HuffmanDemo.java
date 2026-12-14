package atlas.greedy;

import java.util.Arrays;
import java.util.Random;

/** Prints the cases the Huffman row's ledger records. */
public final class HuffmanDemo {

    private HuffmanDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[] lesson = {1, 2, 3, 4};
        Huffman.Run run = Huffman.merge(lesson);
        System.out.println("lesson cost " + run.cost() + " steps " + run.steps() + " lengths "
                + Arrays.toString(run.lengths()) + " brute " + Huffman.brute(lesson));

        int[] level = {5, 5, 5};
        Huffman.Run levelRun = Huffman.merge(level);
        System.out.println("a level set cost " + levelRun.cost() + " lengths " + Arrays.toString(levelRun.lengths())
                + " brute " + Huffman.brute(level));

        int[] one = {7};
        System.out.println("one weight cost " + Huffman.cost(one) + " steps " + Huffman.merge(one).steps());

        int[] heavy = {1, 1, 1, 1, 100};
        Huffman.Run heavyRun = Huffman.merge(heavy);
        System.out.println("a heavy weight cost " + heavyRun.cost() + " lengths " + Arrays.toString(heavyRun.lengths())
                + " brute " + Huffman.brute(heavy));

        Random random = new Random(2113);
        int agreed = 0;
        for (int trial = 0; trial < 200; trial++) {
            int size = random.nextInt(6) + 2;
            int[] weights = new int[size];
            for (int i = 0; i < size; i++) {
                weights[i] = random.nextInt(20) + 1;
            }
            if (Huffman.brute(weights) == Huffman.cost(weights)) {
                agreed++;
            }
        }
        System.out.println("two hundred sets agree " + agreed);

        int[] hundred = new int[100];
        for (int i = 0; i < 100; i++) {
            hundred[i] = random.nextInt(50) + 1;
        }
        System.out.println("a hundred weights cost " + Huffman.cost(hundred) + " steps "
                + Huffman.merge(hundred).steps());

        System.out.println("halve 5,19,8,1 steps " + Q2208.halveArray(new int[] {5, 19, 8, 1})
                + " brute " + Q2208.brute(new int[] {5, 19, 8, 1}));
        System.out.println("halve 3,8,20 steps " + Q2208.halveArray(new int[] {3, 8, 20})
                + " brute " + Q2208.brute(new int[] {3, 8, 20}));

        System.out.println("gifts 25,64,9,4,100 k 4 left " + Q2558.pickGifts(new int[] {25, 64, 9, 4, 100}, 4)
                + " simulate " + Q2558.simulate(new int[] {25, 64, 9, 4, 100}, 4));
        System.out.println("gifts 1,1,1,1 k 4 left " + Q2558.pickGifts(new int[] {1, 1, 1, 1}, 4)
                + " simulate " + Q2558.simulate(new int[] {1, 1, 1, 1}, 4));
    }
}
