package atlas.greedy;

import java.util.Arrays;
import java.util.Random;

/** Prints the cases the minimum-coins row's ledger records. */
public final class MinimumCoinsDemo {

    private MinimumCoinsDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[] money = {1, 5, 10, 25};
        MinimumCoins.Run lesson = MinimumCoins.table(money, 63);
        System.out.println("lesson amount 63 greedy " + lesson.greedy() + " fewest " + lesson.fewest()
                + " steps " + lesson.steps() + " brute " + MinimumCoins.brute(money, 63));

        int[] odd = {1, 3, 4};
        MinimumCoins.Run six = MinimumCoins.table(odd, 6);
        System.out.println("the counterexample 6 greedy " + six.greedy() + " fewest " + six.fewest()
                + " steps " + six.steps() + " brute " + MinimumCoins.brute(odd, 6));

        MinimumCoins.Run ten = MinimumCoins.table(odd, 10);
        System.out.println("the counterexample 10 greedy " + ten.greedy() + " fewest " + ten.fewest()
                + " steps " + ten.steps() + " brute " + MinimumCoins.brute(odd, 10));

        MinimumCoins.Run small = MinimumCoins.table(new int[] {5}, 3);
        System.out.println("an amount nobody can make 3 greedy " + small.greedy() + " fewest " + small.fewest());

        MinimumCoins.Run zero = MinimumCoins.table(money, 0);
        System.out.println("an amount of zero greedy " + zero.greedy() + " fewest " + zero.fewest());

        Random random = new Random(2112);
        int[] coins = {1, 2, 5, 10, 20};
        int agreed = 0;
        int disagreed = 0;
        for (int trial = 0; trial < 1000; trial++) {
            int amount = random.nextInt(200);
            int greedy = MinimumCoins.greedy(coins, amount);
            int fewest = MinimumCoins.minimum(coins, amount);
            if (greedy == fewest) {
                agreed++;
            } else {
                disagreed++;
            }
        }
        System.out.println("a thousand amounts agree " + agreed + " disagree " + disagreed);

        System.out.println("chips 1,2,3 min " + Q1217.minCostToMoveChips(new int[] {1, 2, 3})
                + " brute " + Q1217.brute(new int[] {1, 2, 3}));
        System.out.println("chips 2,2,2,3,3 min " + Q1217.minCostToMoveChips(new int[] {2, 2, 2, 3, 3})
                + " brute " + Q1217.brute(new int[] {2, 2, 2, 3, 3}));
        System.out.println("chips 1,1000000000 min " + Q1217.minCostToMoveChips(new int[] {1, 1000000000})
                + " brute " + Q1217.brute(new int[] {1, 1000000000}));

        System.out.println("fruits 3,1,2 min " + Q2944.minimumCoins(new int[] {3, 1, 2})
                + " brute " + Q2944.brute(new int[] {3, 1, 2}));
        System.out.println("fruits 1,10,1,1 min " + Q2944.minimumCoins(new int[] {1, 10, 1, 1})
                + " brute " + Q2944.brute(new int[] {1, 10, 1, 1}));
        System.out.println("fruits 1,10,1,1,1 min " + Q2944.minimumCoins(new int[] {1, 10, 1, 1, 1})
                + " brute " + Q2944.brute(new int[] {1, 10, 1, 1, 1}));
    }
}
