package atlas.greedy;

import java.util.Random;

/** Runs the activity readings and the two practice readings, and prints what each counted. */
public final class ActivityDemo {

    private ActivityDemo() {
    }

    public static void main(String[] args) {
        int[][] lesson = {{1, 4}, {3, 5}, {0, 6}, {5, 7}, {3, 9}, {5, 9}, {6, 10}, {8, 11}, {8, 12}, {2, 14}, {12, 16}};
        show("the lesson activities", lesson);
        show("one activity", new int[][] {{1, 2}});
        show("two overlapping", new int[][] {{1, 5}, {2, 6}});
        show("two in a row", new int[][] {{1, 2}, {2, 3}});
        int[][] weighted = {{1, 3}, {2, 4}, {3, 5}};
        int[] weights = {1, 100, 1};
        ActivityPick.Run table = ActivityPick.byTable(weighted, weights);
        ActivityPick.Run greedy = ActivityPick.byEnd(weighted);
        System.out.println("weighted activities greedy count " + greedy.value()
                + " table total " + table.value() + " steps " + table.steps());
        thousand();
        System.out.println("646 first " + Q646.findLongestChain(new int[][] {{1, 2}, {2, 3}, {3, 4}}));
        System.out.println("646 second " + Q646.findLongestChain(new int[][] {{1, 2}, {7, 8}, {4, 5}}));
        int[] firstStart = {1, 2, 3, 3};
        int[] firstEnd = {3, 4, 5, 6};
        int[] firstProfit = {50, 10, 40, 70};
        System.out.println("1235 first " + Q1235.jobScheduling(firstStart, firstEnd, firstProfit));
        int[] secondStart = {1, 2, 3, 4, 6};
        int[] secondEnd = {3, 5, 10, 6, 9};
        int[] secondProfit = {20, 20, 100, 70, 60};
        System.out.println("1235 second " + Q1235.jobScheduling(secondStart, secondEnd, secondProfit));
        System.out.println("1235 third " + Q1235.jobScheduling(new int[] {1, 1, 1}, new int[] {2, 3, 4},
                new int[] {5, 6, 4}));
    }

    private static void show(String name, int[][] activities) {
        ActivityPick.Run greedy = ActivityPick.byEnd(activities);
        int[] weights = new int[activities.length];
        for (int i = 0; i < weights.length; i++) {
            weights[i] = 1;
        }
        ActivityPick.Run table = ActivityPick.byTable(activities, weights);
        System.out.println(name + " greedy " + greedy.value()
                + " steps " + greedy.steps() + " table total " + table.value()
                + " same " + (greedy.value() == table.value()));
    }

    private static void thousand() {
        Random random = new Random(2102);
        int n = 1000;
        int[][] activities = new int[n][2];
        for (int i = 0; i < n; i++) {
            int start = random.nextInt(1000);
            activities[i] = new int[] {start, start + 1 + random.nextInt(20)};
        }
        ActivityPick.Run greedy = ActivityPick.byEnd(activities);
        int[] weights = new int[n];
        for (int i = 0; i < n; i++) {
            weights[i] = 1 + random.nextInt(10);
        }
        ActivityPick.Run table = ActivityPick.byTable(activities, weights);
        System.out.println("thousand greedy " + greedy.value()
                + " steps " + greedy.steps() + " table total " + table.value()
                + " table steps " + table.steps());
    }
}
