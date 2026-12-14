package atlas.greedy;

import java.util.Arrays;
import java.util.Random;

/** Prints the cases the priority-queue row's ledger records. */
public final class BestCandidateDemo {

    private BestCandidateDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[] need = {0, 1, 2};
        int[] gain = {1, 2, 3};
        System.out.println("lesson budget " + BestCandidate.maxBudget(2, 0, need, gain) + " scan "
                + BestCandidate.maxBudgetByScan(2, 0, need, gain) + " brute " + BestCandidate.brute(2, 0, need, gain));

        int[] richNeed = {5, 6};
        int[] richGain = {7, 8};
        System.out.println("nothing affordable budget " + BestCandidate.maxBudget(3, 0, richNeed, richGain) + " scan "
                + BestCandidate.maxBudgetByScan(3, 0, richNeed, richGain) + " brute "
                + BestCandidate.brute(3, 0, richNeed, richGain));

        int[] smallNeed = {0, 0, 0};
        int[] smallGain = {1, 1, 1};
        System.out.println("one round budget " + BestCandidate.maxBudget(1, 0, smallNeed, smallGain) + " scan "
                + BestCandidate.maxBudgetByScan(1, 0, smallNeed, smallGain) + " brute "
                + BestCandidate.brute(1, 0, smallNeed, smallGain));

        int[] sameNeed = {0, 0};
        int[] sameGain = {4, 4};
        System.out.println("equal gains budget " + BestCandidate.maxBudget(2, 10, sameNeed, sameGain) + " scan "
                + BestCandidate.maxBudgetByScan(2, 10, sameNeed, sameGain) + " brute "
                + BestCandidate.brute(2, 10, sameNeed, sameGain));

        int[] none = {};
        int[] noneGain = {};
        System.out.println("no tasks budget " + BestCandidate.maxBudget(5, 7, none, noneGain) + " brute "
                + BestCandidate.brute(5, 7, none, noneGain));

        Random random = new Random(2123);
        int agreed = 0;
        for (int trial = 0; trial < 200; trial++) {
            int n = 1 + random.nextInt(6);
            int[] rNeed = new int[n];
            int[] rGain = new int[n];
            for (int i = 0; i < n; i++) {
                rNeed[i] = random.nextInt(6);
                rGain[i] = 1 + random.nextInt(5);
            }
            long start = random.nextInt(4);
            long heap = BestCandidate.maxBudget(3, start, rNeed, rGain);
            long scan = BestCandidate.maxBudgetByScan(3, start, rNeed, rGain);
            long brute = BestCandidate.brute(3, start, rNeed, rGain);
            if (heap == scan && heap == brute) {
                agreed++;
            }
        }
        System.out.println("two hundred cases agree " + agreed);

        int[][] first = {{1, 2}, {3, 5}, {2, 2}};
        System.out.println("q1792 first " + Q1792.maxAverageRatio(first, 2) + " brute " + Q1792.brute(first, 2));
        int[][] second = {{2, 4}, {3, 9}, {4, 5}};
        System.out.println("q1792 second " + Q1792.maxAverageRatio(second, 1) + " brute " + Q1792.brute(second, 1));

        int[] reserved = Q1845.simulate(3, new String[] {"reserve", "reserve", "unreserve", "reserve", "reserve"},
                new int[] {0, 0, 2, 0, 0});
        System.out.println("q1845 first " + Arrays.toString(reserved) + " brute "
                + Arrays.toString(Q1845.brute(3, new String[] {"reserve", "reserve", "unreserve", "reserve", "reserve"},
                        new int[] {0, 0, 2, 0, 0})));
    }
}
