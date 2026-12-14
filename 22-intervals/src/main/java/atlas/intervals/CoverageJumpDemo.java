package atlas.intervals;

import java.util.Arrays;

/**
 * Prints what {@link CoverageJump}, {@link Q763} and {@link Q1306} answer on the row's cases, so
 * every number the pages quote comes from the run rather than from arithmetic done by hand.
 */
public final class CoverageJumpDemo {

    private CoverageJumpDemo() {
    }

    /** Run the demo. */
    public static void main(String[] args) {
        int[] lesson = {2, 3, 1, 1, 4};
        int[] walled = {3, 2, 1, 0, 4};
        int[] single = {0};
        int[] stuck = {1, 0, 0};
        System.out.println("jumps lesson " + CoverageJump.minJumps(lesson)
                + " walled " + CoverageJump.minJumps(walled)
                + " single " + CoverageJump.minJumps(single)
                + " stuck " + CoverageJump.minJumps(stuck));
        System.out.println("levels lesson " + Arrays.toString(CoverageJump.levelEnds(lesson))
                + " walled " + Arrays.toString(CoverageJump.levelEnds(walled))
                + " stuck " + Arrays.toString(CoverageJump.levelEnds(stuck)));
        System.out.println("reach lesson " + CoverageJump.furthestReach(lesson)
                + " walled " + CoverageJump.furthestReach(walled));
        int[][] clips = {{0, 2}, {4, 6}, {8, 10}, {1, 9}, {1, 5}, {5, 9}};
        int[][] gap = {{0, 1}, {1, 2}};
        int[][] touching = {{0, 5}, {5, 10}};
        System.out.println("clips lesson " + CoverageJump.minClips(clips, 10)
                + " gap " + CoverageJump.minClips(gap, 5)
                + " touching " + CoverageJump.minClips(touching, 10)
                + " single " + CoverageJump.minClips(new int[][] {{0, 10}}, 10)
                + " none " + CoverageJump.minClips(new int[][] {}, 4));
        int[][] union = {{1, 4}, {2, 6}, {8, 9}};
        System.out.println("covered union " + CoverageJump.coveredLength(union)
                + " apart " + CoverageJump.coveredLength(new int[][] {{1, 2}, {4, 5}})
                + " none " + CoverageJump.coveredLength(new int[][] {}));
        System.out.println("q763 " + Arrays.toString(Q763.partitionSizes("ababcbacadefegdehijhklij"))
                + " then " + Arrays.toString(Q763.partitionSizes("eccbbbbdec")));
        System.out.println("q1306 " + Q1306.canReach(new int[] {4, 2, 3, 0, 3, 1, 2}, 5)
                + " then " + Q1306.canReach(new int[] {4, 2, 3, 0, 3, 1, 2}, 0)
                + " then " + Q1306.canReach(new int[] {3, 0, 2, 1, 2}, 2));
    }
}
