package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class JobSequencingTest {

    private static final int[][] LESSON = {{2, 100}, {1, 19}, {2, 27}, {1, 25}, {3, 15}};

    @Test
    void theLessonJobsTakeThreeForOneHundredAndFortyTwo() {
        assertEquals(142, JobSequencing.bySlots(LESSON, 3).profit());
        assertEquals(3, JobSequencing.bySlots(LESSON, 3).taken());
        assertEquals(8, JobSequencing.bySlots(LESSON, 3).steps());
        assertEquals(5, JobSequencing.byUnionFind(LESSON, 3).steps());
    }

    @Test
    void oneJobTakesItsSlot() {
        assertEquals(40, JobSequencing.bySlots(new int[][] {{1, 40}}, 1).profit());
        assertEquals(1, JobSequencing.byUnionFind(new int[][] {{1, 40}}, 1).taken());
    }

    @Test
    void threeJobsOnOneSlotTakeTheBestOne() {
        assertEquals(30, JobSequencing.bySlots(new int[][] {{1, 10}, {1, 30}, {1, 20}}, 1).profit());
    }

    @Test
    void aDeadlinePastTheSlotsUsesTheLastSlot() {
        assertEquals(110, JobSequencing.bySlots(new int[][] {{9, 50}, {1, 60}}, 2).profit());
    }

    @Test
    void noJobsTakeNothing() {
        assertEquals(0, JobSequencing.bySlots(new int[][] {}, 4).profit());
        assertEquals(0, JobSequencing.byUnionFind(new int[][] {}, 4).taken());
    }

    @Test
    void theSlotsAndTheParentArrayAgree() {
        Random random = new Random(2105);
        for (int trial = 0; trial < 200; trial++) {
            int[][] jobs = randomJobs(random, 1 + random.nextInt(9), 6, 50);
            int slots = 1 + random.nextInt(6);
            assertEquals(JobSequencing.bySlots(jobs, slots).profit(),
                    JobSequencing.byUnionFind(jobs, slots).profit());
            assertEquals(JobSequencing.bySlots(jobs, slots).taken(),
                    JobSequencing.byUnionFind(jobs, slots).taken());
        }
    }

    @Test
    void bothReadingsMatchTheSearch() {
        Random random = new Random(2106);
        for (int trial = 0; trial < 300; trial++) {
            int[][] jobs = randomJobs(random, 1 + random.nextInt(8), 5, 40);
            int slots = 1 + random.nextInt(5);
            int best = JobSequencing.brute(jobs, slots);
            assertEquals(best, JobSequencing.bySlots(jobs, slots).profit());
            assertEquals(best, JobSequencing.byUnionFind(jobs, slots).profit());
        }
    }

    @Test
    void aLongListTakesTheSameProfitBothWays() {
        Random random = new Random(2107);
        int[][] many = randomJobs(random, 500, 300, 1000);
        assertEquals(JobSequencing.bySlots(many, 300).profit(),
                JobSequencing.byUnionFind(many, 300).profit());
        assertEquals(500, JobSequencing.byUnionFind(many, 300).steps());
    }

    private static int[][] randomJobs(Random random, int n, int deadlines, int profit) {
        int[][] jobs = new int[n][2];
        for (int i = 0; i < n; i++) {
            jobs[i][0] = 1 + random.nextInt(deadlines);
            jobs[i][1] = 1 + random.nextInt(profit);
        }
        return jobs;
    }
}
