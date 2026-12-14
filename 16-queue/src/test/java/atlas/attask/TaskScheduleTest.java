package atlas.attask;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class TaskScheduleTest {

    private static Job[] lesson() {
        return new Job[] {new Job(0, 5, 3), new Job(1, 3, 1), new Job(2, 1, 2), new Job(3, 2, 4)};
    }

    private static Job[] randomJobs(Random random) {
        int count = 1 + random.nextInt(7);
        Job[] jobs = new Job[count];
        for (int i = 0; i < count; i++) {
            jobs[i] = new Job(i, 1 + random.nextInt(6), random.nextInt(4));
        }
        return jobs;
    }

    private static int totalBurst(Job[] jobs) {
        int total = 0;
        for (Job job : jobs) {
            total += job.burst();
        }
        return total;
    }

    @Test
    void lessonRoundRobin() {
        TaskStats stats = new TaskStats();
        Schedule schedule = RoundRobin.run(lesson(), 2, stats);
        assertArrayEquals(new int[] {2, 3, 1, 0}, schedule.order());
        assertArrayEquals(new int[] {5, 7, 10, 11}, schedule.finishTimes());
        assertEquals("ticks 11 offers 7 polls 7 requeues 3 completions 4 peak 4", stats.toString());
        assertEquals(11, schedule.makespan());
        assertEquals(11, schedule.finishTimeOf(0));
        assertEquals(5, schedule.finishTimeOf(2));
        assertEquals(-1, schedule.finishTimeOf(9));
        assertArrayEquals(new int[] {5, 7, 10, 11}, ScheduleOracle.fifoFinishTimes(lesson(), 2));
    }

    @Test
    void lessonPriority() {
        TaskStats stats = new TaskStats();
        Schedule schedule = UrgentFirst.run(lesson(), stats);
        assertArrayEquals(new int[] {1, 2, 0, 3}, schedule.order());
        assertArrayEquals(new int[] {3, 4, 9, 11}, schedule.finishTimes());
        assertEquals("ticks 11 offers 4 polls 4 requeues 0 completions 4 peak 4", stats.toString());
        assertArrayEquals(new int[] {3, 4, 9, 11}, ScheduleOracle.urgentFinishTimes(lesson()));
    }

    @Test
    void quantumOfOneGivesEveryJobATurn() {
        Job[] jobs = {new Job(0, 2, 0), new Job(1, 2, 0)};
        Schedule schedule = RoundRobin.run(jobs, 1, new TaskStats());
        assertArrayEquals(ScheduleOracle.fifoFinishTimes(jobs, 1), schedule.finishTimes());
        assertEquals(4, schedule.makespan());
    }

    @Test
    void aQuantumPastEveryBurstIsFirstInFirstOut() {
        Schedule schedule = RoundRobin.run(lesson(), 100, new TaskStats());
        assertArrayEquals(new int[] {0, 1, 2, 3}, schedule.order());
        assertArrayEquals(new int[] {5, 8, 9, 11}, schedule.finishTimes());
    }

    @Test
    void equalPrioritiesLeaveInLabelOrder() {
        Job[] jobs = {new Job(2, 1, 0), new Job(0, 1, 0), new Job(1, 1, 0)};
        Schedule schedule = UrgentFirst.run(jobs, new TaskStats());
        assertArrayEquals(new int[] {0, 1, 2}, schedule.order());
        assertArrayEquals(new int[] {1, 2, 3}, schedule.finishTimes());
    }

    @Test
    void noJobsGiveAnEmptySchedule() {
        Schedule schedule = RoundRobin.run(new Job[0], 2, new TaskStats());
        assertEquals(0, schedule.completed());
        assertEquals(0, schedule.makespan());
        assertEquals(-1, schedule.finishTimeOf(0));
        assertArrayEquals(new int[0], schedule.order());
    }

    @Test
    void theHeapDrainsInPriorityThenLabelOrder() {
        Job[] jobs = {new Job(0, 1, 3), new Job(1, 1, 1), new Job(2, 1, 2), new Job(3, 1, 1)};
        TaskHeap heap = new TaskHeap(jobs);
        for (int i = 0; i < jobs.length; i++) {
            heap.offer(i);
        }
        assertEquals(1, heap.peek());
        assertArrayEquals(new int[] {1, 3, 2, 0}, new int[] {heap.poll(), heap.poll(), heap.poll(), heap.poll()});
        assertEquals(4, heap.offers());
        assertEquals(4, heap.polls());
        assertTrue(heap.isEmpty());
    }

    @Test
    void theHeapRefusesWhatItCannotDo() {
        Job[] jobs = {new Job(0, 1, 0)};
        TaskHeap heap = new TaskHeap(jobs);
        assertThrows(IllegalStateException.class, () -> heap.poll());
        assertThrows(IllegalStateException.class, () -> heap.peek());
        assertThrows(IllegalArgumentException.class, () -> heap.offer(1));
        assertThrows(IllegalArgumentException.class, () -> heap.offer(-1));
        assertThrows(IllegalArgumentException.class, () -> new TaskHeap(null));
        TaskQueue line = new TaskQueue();
        assertThrows(IllegalStateException.class, () -> line.poll());
        for (int value = 0; value < 9; value++) {
            line.offer(value);
        }
        assertEquals(9, line.offers());
        assertEquals(9, line.peak());
        for (int value = 0; value < 9; value++) {
            assertEquals(value, line.poll());
        }
        assertEquals(9, line.polls());
        assertTrue(line.isEmpty());
    }

    @Test
    void randomSchedulesAgreeWithTheOracle() {
        Random random = new Random(1617);
        for (int trial = 0; trial < 150; trial++) {
            Job[] jobs = randomJobs(random);
            int quantum = 1 + random.nextInt(5);
            TaskStats stats = new TaskStats();
            Schedule schedule = RoundRobin.run(jobs, quantum, stats);
            assertArrayEquals(ScheduleOracle.fifoFinishTimes(jobs, quantum), schedule.finishTimes());
            assertEquals(jobs.length, schedule.completed());
            assertEquals(totalBurst(jobs), stats.ticks());
            assertEquals(stats.ticks(), schedule.makespan());
            assertEquals(jobs.length + stats.requeues(), stats.offers());
            assertEquals(stats.completions() + stats.requeues(), stats.polls());
            TaskStats urgent = new TaskStats();
            Schedule priority = UrgentFirst.run(jobs, urgent);
            assertArrayEquals(ScheduleOracle.urgentFinishTimes(jobs), priority.finishTimes());
            assertEquals(jobs.length, priority.completed());
            assertEquals(totalBurst(jobs), urgent.ticks());
            assertEquals(jobs.length, urgent.polls());
        }
    }

    @Test
    void badJobsAndArgumentsAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> new Job(-1, 1, 0));
        assertThrows(IllegalArgumentException.class, () -> new Job(0, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> new Job(0, 1, -1));
        assertThrows(IllegalArgumentException.class, () -> RoundRobin.run(null, 1, new TaskStats()));
        assertThrows(IllegalArgumentException.class, () -> RoundRobin.run(lesson(), 0, new TaskStats()));
        assertThrows(IllegalArgumentException.class, () -> RoundRobin.run(lesson(), 1, null));
        assertThrows(IllegalArgumentException.class, () -> UrgentFirst.run(null, new TaskStats()));
        assertThrows(IllegalArgumentException.class, () -> UrgentFirst.run(lesson(), null));
        assertThrows(IllegalArgumentException.class, () -> ScheduleOracle.fifoFinishTimes(null, 1));
        assertThrows(IllegalArgumentException.class, () -> ScheduleOracle.fifoFinishTimes(lesson(), 0));
        assertThrows(IllegalArgumentException.class, () -> ScheduleOracle.urgentFinishTimes(null));
    }
}
