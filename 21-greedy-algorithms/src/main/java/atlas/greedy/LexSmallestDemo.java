package atlas.greedy;

import java.util.Arrays;
import java.util.Random;

/** Prints the cases the lexicographic-construction row's ledger records. */
public final class LexSmallestDemo {

    private LexSmallestDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        System.out.println("lesson " + LexSmallest.numericValue(3, 27) + " feasibility "
                + LexSmallest.numericValueByFeasibility(3, 27) + " brute " + LexSmallest.brute(3, 27));

        System.out.println("all ones " + LexSmallest.numericValue(5, 5) + " feasibility "
                + LexSmallest.numericValueByFeasibility(5, 5));

        System.out.println("all nines " + LexSmallest.numericValue(2, 52) + " feasibility "
                + LexSmallest.numericValueByFeasibility(2, 52));

        System.out.println("one letter " + LexSmallest.numericValue(1, 26) + " feasibility "
                + LexSmallest.numericValueByFeasibility(1, 26));

        Random random = new Random(2122);
        int agreed = 0;
        for (int trial = 0; trial < 200; trial++) {
            int n = 1 + random.nextInt(3);
            int k = n + random.nextInt(n * 25 + 1);
            String left = LexSmallest.numericValue(n, k);
            if (left.equals(LexSmallest.numericValueByFeasibility(n, k)) && left.equals(LexSmallest.brute(n, k))) {
                agreed++;
            }
        }
        System.out.println("two hundred cases agree " + agreed);

        System.out.println("q1663 lesson " + Q1663.getSmallestString(3, 27) + " brute " + Q1663.brute(3, 27));
        System.out.println("q1663 second " + Q1663.getSmallestString(5, 73) + " feasibility " + Q1663.byFeasibility(5, 73));

        int[] swap = {3, 2, 1};
        System.out.println("q1053 first " + Arrays.toString(Q1053.prevPermOpt1(swap)) + " brute "
                + Arrays.toString(Q1053.brute(swap)));
        int[] equal = {1, 1, 1};
        System.out.println("q1053 second " + Arrays.toString(Q1053.prevPermOpt1(equal)) + " brute "
                + Arrays.toString(Q1053.brute(equal)));
        int[] mixed = {3, 1, 1, 3};
        System.out.println("q1053 third " + Arrays.toString(Q1053.prevPermOpt1(mixed)) + " brute "
                + Arrays.toString(Q1053.brute(mixed)));

        System.out.println("q1717 first " + Q1717.maximumGain("cdbcbbaaabab", 4, 5) + " brute "
                + Q1717.brute("cdbcbbaaabab", 4, 5));
        System.out.println("q1717 second " + Q1717.maximumGain("aabbaaxybbaabb", 5, 4) + " brute "
                + Q1717.brute("aabbaaxybbaabb", 5, 4));
    }
}
