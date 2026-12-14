package atlas.greedy;

import java.util.List;
import java.util.Random;

/** Prints the cases the jump-game-two row's ledger records. */
public final class RangeExpansionDemo {

    private RangeExpansionDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[] lesson = {2, 3, 1, 1, 4};
        RangeExpansion.Run run = RangeExpansion.minJumps(lesson);
        System.out.println("lesson reached " + run.reached() + " jumps " + run.jumps()
                + " steps " + run.steps() + " search " + RangeExpansion.brute(lesson));

        StringBuilder ranges = new StringBuilder();
        List<int[]> levels = RangeExpansion.levels(lesson);
        for (int[] range : levels) {
            if (ranges.length() > 0) {
                ranges.append(" ");
            }
            ranges.append("[").append(range[0]).append(",").append(range[1]).append("]");
        }
        System.out.println("lesson levels " + levels.size() + " " + ranges);

        System.out.println("a zero in the middle jumps " + RangeExpansion.minJumps(new int[] {2, 3, 0, 1, 4}).jumps());

        System.out.println("one index jumps " + RangeExpansion.minJumps(new int[] {0}).jumps());

        RangeExpansion.Run stuck = RangeExpansion.minJumps(new int[] {1, 0, 0});
        System.out.println("a dead end reached " + stuck.reached() + " jumps " + stuck.jumps()
                + " steps " + stuck.steps());

        Random random = new Random(2108);
        int[] many = new int[1000];
        for (int i = 0; i < many.length; i++) {
            many[i] = 1 + random.nextInt(3);
        }
        RangeExpansion.Run thousand = RangeExpansion.minJumps(many);
        System.out.println("thousand jumps " + thousand.jumps() + " steps " + thousand.steps()
                + " search " + RangeExpansion.brute(many) + " levels " + RangeExpansion.levels(many).size());

        System.out.println("45 first " + Q45.minJump(new int[] {2, 3, 1, 1, 4}));
        System.out.println("45 second " + Q45.minJump(new int[] {2, 3, 0, 1, 4}));

        System.out.println("1024 first " + Q1024.videoStitching(
                new int[][] {{0, 2}, {4, 6}, {8, 10}, {1, 9}, {1, 5}, {5, 9}}, 10));
        System.out.println("1024 second " + Q1024.videoStitching(new int[][] {{0, 1}, {1, 2}}, 5));
        System.out.println("1024 third " + Q1024.videoStitching(new int[][] {{0, 2}, {2, 4}}, 4)
                + " search " + Q1024.brute(new int[][] {{0, 2}, {2, 4}}, 4));
    }
}
