package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class RangeExpansionPracticeTest {

    @Test
    void theFirstJumpGameTwoExampleTakesTwo() {
        assertEquals(2, Q45.minJump(new int[] {2, 3, 1, 1, 4}));
    }

    @Test
    void theSecondJumpGameTwoExampleTakesTwo() {
        assertEquals(2, Q45.minJump(new int[] {2, 3, 0, 1, 4}));
    }

    @Test
    void theFirstStitchingExampleTakesThreeClips() {
        assertEquals(3, Q1024.videoStitching(
                new int[][] {{0, 2}, {4, 6}, {8, 10}, {1, 9}, {1, 5}, {5, 9}}, 10));
    }

    @Test
    void theSecondStitchingExampleIsMinusOne() {
        assertEquals(-1, Q1024.videoStitching(new int[][] {{0, 1}, {1, 2}}, 5));
    }

    @Test
    void theStitchingMatchesTheSearch() {
        Random random = new Random(2109);
        for (int trial = 0; trial < 200; trial++) {
            int[][] clips = new int[1 + random.nextInt(6)][2];
            for (int i = 0; i < clips.length; i++) {
                int start = random.nextInt(6);
                clips[i][0] = start;
                clips[i][1] = start + 1 + random.nextInt(3);
            }
            int time = 1 + random.nextInt(6);
            assertEquals(Q1024.brute(clips, time), Q1024.videoStitching(clips, time), "stitching");
        }
    }

    @Test
    void theJumpGameTwoMatchesTheSearch() {
        Random random = new Random(2110);
        for (int trial = 0; trial < 200; trial++) {
            int[] jumps = new int[1 + random.nextInt(8)];
            for (int i = 0; i < jumps.length; i++) {
                jumps[i] = random.nextInt(4);
            }
            assertEquals(RangeExpansion.brute(jumps), Q45.minJump(jumps), "jump game two");
        }
    }
}
