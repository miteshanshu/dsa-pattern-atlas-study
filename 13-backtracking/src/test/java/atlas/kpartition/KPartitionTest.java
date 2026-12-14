package atlas.kpartition;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class KPartitionTest {
    private static final int[] MIXED = {4, 3, 2, 3, 5, 2, 1};

    @Test
    void theTrueCaseIsFoundAndCounted() {
        KPartition run = new KPartition();
        assertTrue(run.plain(MIXED, 4));
        assertEquals(8, run.calls());
        assertEquals(7, run.placements());
        assertEquals(9, run.refused());
        assertEquals(7, run.deepest());
    }

    @Test
    void theTrueCaseNeedsNoPruning() {
        KPartition run = new KPartition();
        assertTrue(run.pruned(MIXED, 4));
        assertEquals(8, run.calls());
        assertEquals(7, run.placements());
        assertEquals(0, run.pruned());
        assertEquals(7, run.deepest());
    }

    @Test
    void theFalseCaseShowsWhatPruningSaves() {
        int[] fours = {4, 4, 4, 4, 4, 4, 4};
        KPartition plain = new KPartition();
        assertFalse(plain.plain(fours, 4));
        assertEquals(65, plain.calls());
        assertEquals(64, plain.placements());
        assertEquals(196, plain.refused());
        assertEquals(4, plain.deepest());
        KPartition pruned = new KPartition();
        assertFalse(pruned.pruned(fours, 4));
        assertEquals(5, pruned.calls());
        assertEquals(4, pruned.placements());
        assertEquals(4, pruned.refused());
        assertEquals(6, pruned.pruned());
    }

    @Test
    void aTotalThatDoesNotDivideIsRefusedBeforeAnyCall() {
        KPartition run = new KPartition();
        assertFalse(run.pruned(new int[]{1, 2, 3, 4}, 3));
        assertEquals(0, run.calls());
        assertFalse(run.plain(new int[]{1, 2, 3, 4}, 3));
        assertEquals(0, run.calls());
    }

    @Test
    void everyRefusedInputIsRefused() {
        KPartition run = new KPartition();
        assertFalse(run.pruned(null, 2));
        assertFalse(run.pruned(new int[0], 2));
        assertFalse(run.pruned(new int[]{2, 2}, 0));
        assertFalse(run.pruned(new int[]{2, 2}, 3));
        assertFalse(run.pruned(new int[]{5, 1, 1, 1}, 2));
        assertFalse(run.pruned(new int[]{1, -1}, 2));
        assertEquals(0, run.calls());
    }

    @Test
    void theTwoDuplicateCasesKeepTheirCounters() {
        KPartition twos = new KPartition();
        assertTrue(twos.pruned(new int[]{2, 2, 2, 2, 2, 2, 2, 2}, 4));
        assertEquals(9, twos.calls());
        assertEquals(8, twos.placements());
        assertEquals(6, twos.refused());
        assertEquals(6, twos.pruned());
        KPartition threes = new KPartition();
        assertTrue(threes.plain(new int[]{3, 3, 3, 3, 3, 3}, 3));
        assertEquals(7, threes.calls());
        assertEquals(6, threes.refused());
    }

    @Test
    void theWalkAgreesWithBothReferences() {
        Random random = new Random(4077);
        for (int round = 0; round < 300; round++) {
            int n = 1 + random.nextInt(7);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) {
                nums[i] = 1 + random.nextInt(6);
            }
            int k = 1 + random.nextInt(4);
            boolean walked = new KPartition().pruned(nums, k);
            assertEquals(PartitionOracle.bitmask(nums, k), walked, java.util.Arrays.toString(nums) + " k=" + k);
            assertEquals(PartitionOracle.brute(nums, k), walked, java.util.Arrays.toString(nums) + " k=" + k);
        }
    }

    @Test
    void thePlainWalkAgreesWithTheReferencesToo() {
        Random random = new Random(4078);
        for (int round = 0; round < 150; round++) {
            int n = 1 + random.nextInt(7);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) {
                nums[i] = 1 + random.nextInt(5);
            }
            int k = 2 + random.nextInt(3);
            assertEquals(PartitionOracle.bitmask(nums, k), new KPartition().plain(nums, k));
        }
    }

    @Test
    void aCallersArrayComesBackUnchanged() {
        int[] nums = MIXED.clone();
        new KPartition().pruned(nums, 4);
        assertArrayEquals(MIXED, nums);
    }

    @Test
    void theHelpersAgreeWithTheWalk() {
        assertEquals(20, KPartition.total(MIXED));
        assertTrue(KPartition.admissible(MIXED, 4));
        assertFalse(KPartition.admissible(MIXED, 3));
        assertFalse(KPartition.admissible(new int[]{9, 1}, 2));
    }

    @Test
    void oneBucketTakesEverything() {
        KPartition run = new KPartition();
        assertTrue(run.pruned(MIXED, 1));
        assertEquals(7, run.placements());
        assertEquals(0, run.pruned());
    }
}
