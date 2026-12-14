package atlas.attask;

import java.util.Arrays;

/** The lesson's two schedules, the oracle beside them and both practice problems. */
public final class TaskDemo {

    private TaskDemo() {
    }

    public static void main(String[] args) {
        Job[] jobs = {new Job(0, 5, 3), new Job(1, 3, 1), new Job(2, 1, 2), new Job(3, 2, 4)};
        System.out.println("lesson: four jobs, bursts 5 3 1 2, priorities 3 1 2 4");
        TaskStats fifo = new TaskStats();
        Schedule roundRobin = RoundRobin.run(jobs, 2, fifo);
        System.out.println("round robin order " + Arrays.toString(roundRobin.order()));
        System.out.println("round robin finishes " + Arrays.toString(roundRobin.finishTimes()));
        System.out.println("round robin counters " + fifo);
        TaskStats urgent = new TaskStats();
        Schedule priority = UrgentFirst.run(jobs, urgent);
        System.out.println("priority order " + Arrays.toString(priority.order()));
        System.out.println("priority finishes " + Arrays.toString(priority.finishTimes()));
        System.out.println("priority counters " + urgent);
        System.out.println("oracle fifo agrees "
                + Arrays.equals(roundRobin.finishTimes(), ScheduleOracle.fifoFinishTimes(jobs, 2)));
        System.out.println("oracle priority agrees "
                + Arrays.equals(priority.finishTimes(), ScheduleOracle.urgentFinishTimes(jobs)));
        System.out.println("2582 first -> " + Q2582.passThePillow(4, 5));
        System.out.println("2582 second -> " + Q2582.passThePillow(3, 2));
        System.out.println("1834 first -> " + Arrays.toString(Q1834.getOrder(new int[][] {{1, 2}, {2, 4}, {3, 2}, {4, 1}})));
        System.out.println("1834 second -> " + Arrays.toString(Q1834.getOrder(new int[][] {{7, 10}, {7, 12}, {7, 5}, {7, 4}, {7, 2}})));
    }
}
