package atlas.kpartition;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class KPartitionPracticeTest {
    @Test
    void thePairProblemMatchesItsOfficialCases() {
        EqualPairs2206 pairs = new EqualPairs2206();
        assertTrue(pairs.divideArray(new int[]{3, 2, 3, 2, 2, 2}));
        assertFalse(pairs.divideArray(new int[]{1, 2, 3, 4}));
    }

    @Test
    void thePairProblemHandlesTheEndsOfItsRange() {
        EqualPairs2206 pairs = new EqualPairs2206();
        assertTrue(pairs.divideArray(new int[]{500, 500}));
        assertFalse(pairs.divideArray(new int[]{1, 1, 2, 3}));
        int[] longList = new int[1000];
        for (int i = 0; i < longList.length; i++) {
            longList[i] = 1 + (i / 2);
        }
        assertTrue(pairs.divideArray(longList));
    }

    @Test
    void thePairProblemAgreesWithSorting() {
        Random random = new Random(4079);
        for (int round = 0; round < 200; round++) {
            int n = 1 + random.nextInt(8);
            int[] nums = new int[2 * n];
            for (int i = 0; i < nums.length; i++) {
                nums[i] = 1 + random.nextInt(6);
            }
            int[] sorted = nums.clone();
            Arrays.sort(sorted);
            boolean reference = true;
            for (int i = 0; i < sorted.length; i += 2) {
                if (sorted[i] != sorted[i + 1]) {
                    reference = false;
                }
            }
            assertEquals(reference, new EqualPairs2206().divideArray(nums));
        }
    }

    @Test
    void theSessionProblemMatchesItsOfficialCases() {
        WorkSessions1986 sessions = new WorkSessions1986();
        assertEquals(2, sessions.minSessions(new int[]{1, 2, 3}, 3));
        assertEquals(2, sessions.minSessions(new int[]{3, 1, 3, 1, 1}, 8));
        assertEquals(1, sessions.minSessions(new int[]{1, 2, 3, 4, 5}, 15));
    }

    @Test
    void theSessionProblemAgreesWithASubsetReference() {
        Random random = new Random(4080);
        for (int round = 0; round < 150; round++) {
            int n = 1 + random.nextInt(7);
            int[] tasks = new int[n];
            int biggest = 1;
            for (int i = 0; i < n; i++) {
                tasks[i] = 1 + random.nextInt(10);
                biggest = Math.max(biggest, tasks[i]);
            }
            int limit = biggest + random.nextInt(6);
            assertEquals(referenceSessions(tasks, limit), new WorkSessions1986().minSessions(tasks, limit));
        }
    }

    @Test
    void oneSessionHoldsEverythingThatFits() {
        assertEquals(1, new WorkSessions1986().minSessions(new int[]{5, 5, 5}, 15));
        assertEquals(3, new WorkSessions1986().minSessions(new int[]{6, 6, 6}, 6));
    }

    @Test
    void theDonutProblemMatchesItsOfficialCases() {
        FreshDonuts1815 donuts = new FreshDonuts1815();
        assertEquals(4, donuts.maxHappyGroups(3, new int[]{1, 2, 3, 4, 5, 6}));
        assertEquals(4, donuts.maxHappyGroups(4, new int[]{1, 3, 2, 5, 2, 2, 1, 6}));
    }

    @Test
    void theDonutProblemHandlesOneBatchAndOneGroup() {
        FreshDonuts1815 donuts = new FreshDonuts1815();
        assertEquals(4, donuts.maxHappyGroups(1, new int[]{1, 2, 3, 4}));
        assertEquals(1, donuts.maxHappyGroups(9, new int[]{7}));
        assertEquals(3, donuts.maxHappyGroups(2, new int[]{1, 1, 1, 1, 1, 1}));
    }

    @Test
    void theDonutProblemAgreesWithEveryOrdering() {
        Random random = new Random(4081);
        for (int round = 0; round < 120; round++) {
            int batchSize = 1 + random.nextInt(6);
            int n = 1 + random.nextInt(7);
            int[] groups = new int[n];
            for (int i = 0; i < n; i++) {
                groups[i] = 1 + random.nextInt(12);
            }
            assertEquals(referenceHappy(batchSize, groups), new FreshDonuts1815().maxHappyGroups(batchSize, groups.clone()));
        }
    }

    @Test
    void theDonutProblemKeepsItsCallersArray() {
        int[] groups = {1, 3, 2, 5, 2, 2, 1, 6};
        int[] copy = groups.clone();
        new FreshDonuts1815().maxHappyGroups(4, groups);
        assertEquals(Arrays.toString(copy), Arrays.toString(groups));
    }

    private static int referenceSessions(int[] tasks, int limit) {
        int n = tasks.length;
        int[] sessions = new int[1 << n];
        int[] room = new int[1 << n];
        Arrays.fill(sessions, Integer.MAX_VALUE);
        sessions[0] = 1;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (sessions[mask] == Integer.MAX_VALUE) {
                continue;
            }
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    continue;
                }
                int next = mask | (1 << i);
                int count = sessions[mask];
                int used = room[mask] + tasks[i];
                if (used > limit) {
                    count++;
                    used = tasks[i];
                }
                if (count < sessions[next] || (count == sessions[next] && used < room[next])) {
                    sessions[next] = count;
                    room[next] = used;
                }
            }
        }
        return sessions[(1 << n) - 1];
    }

    private static int referenceHappy(int batchSize, int[] groups) {
        int[] order = groups.clone();
        return permute(order, 0, batchSize, Integer.MIN_VALUE);
    }

    private static int permute(int[] order, int index, int batchSize, int best) {
        if (index == order.length) {
            int happy = 0;
            long sum = 0;
            for (int size : order) {
                if (sum % batchSize == 0) {
                    happy++;
                }
                sum += size;
            }
            return Math.max(best, happy);
        }
        for (int i = index; i < order.length; i++) {
            int swap = order[index];
            order[index] = order[i];
            order[i] = swap;
            best = permute(order, index + 1, batchSize, best);
            swap = order[index];
            order[index] = order[i];
            order[i] = swap;
        }
        return best;
    }
}
