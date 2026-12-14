package atlas.greedy;

/** Runs the coin readings and the two practice readings, and prints what each counted. */
public final class GreedyDemo {

    private GreedyDemo() {
    }

    public static void main(String[] args) {
        show("canonical 63", new int[] {1, 5, 10, 25}, 63);
        show("canonical 30", new int[] {1, 5, 10, 25}, 30);
        show("canonical 99", new int[] {1, 5, 10, 25}, 99);
        show("three coin 6", new int[] {1, 3, 4}, 6);
        show("three coin 8", new int[] {1, 3, 4}, 8);
        show("two coin 6", new int[] {1, 3}, 6);
        thousand();
        System.out.println("860 first " + Q860.lemonadeChange(new int[] {5, 5, 5, 10, 20}));
        System.out.println("860 second " + Q860.lemonadeChange(new int[] {5, 5, 10, 10, 20}));
        int[][] first = {{10, 20}, {30, 200}, {400, 50}, {30, 20}};
        System.out.println("1029 first " + Q1029.twoCitySchedCost(first));
        int[][] second = {{259, 770}, {448, 54}, {926, 667}, {184, 139}, {840, 118}, {577, 469}};
        System.out.println("1029 second " + Q1029.twoCitySchedCost(second));
    }

    private static void show(String name, int[] coins, int amount) {
        CoinGreedy.Run greedy = CoinGreedy.byGreedy(coins, amount);
        CoinGreedy.Run best = CoinGreedy.bySearch(coins, amount);
        System.out.println(name + " greedy " + greedy.coins()
                + " steps " + greedy.steps() + " left " + greedy.left()
                + " best " + best.coins() + " same " + (greedy.coins() == best.coins() && greedy.left() == 0));
    }

    private static void thousand() {
        int[] coins = {1, 5, 10, 25};
        int mismatches = 0;
        int steps = 0;
        for (int amount = 1; amount <= 1000; amount++) {
            CoinGreedy.Run greedy = CoinGreedy.byGreedy(coins, amount);
            CoinGreedy.Run best = CoinGreedy.bySearch(coins, amount);
            steps += greedy.steps();
            if (greedy.coins() != best.coins() || greedy.left() != 0) {
                mismatches++;
            }
        }
        System.out.println("thousand amounts mismatches " + mismatches + " greedy steps " + steps);
    }
}
