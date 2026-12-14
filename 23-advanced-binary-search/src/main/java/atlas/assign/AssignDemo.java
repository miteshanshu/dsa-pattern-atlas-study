package atlas.assign;

import java.util.List;

/** Prints the row's own lesson and both practice problems. */
public final class AssignDemo {

    private AssignDemo() {
    }

    public static void main(String[] args) {
        int[] workers = {3, 5, 9};
        int[] tasks = {4, 6, 8};
        System.out.println("covered with one booster: "
                + Assign.maxCovered(workers, tasks, 1, 2));
        System.out.println("q2071 first: "
                + Q2071.maxTaskAssign(new int[] {3, 2, 1},
                        new int[] {0, 3, 3}, 1, 1));
        System.out.println("q2071 second: "
                + Q2071.maxTaskAssign(new int[] {5, 4},
                        new int[] {0, 0, 0}, 1, 5));
        System.out.println("q2071 third: "
                + Q2071.maxTaskAssign(new int[] {10, 15, 30},
                        new int[] {0, 10, 10, 10, 10}, 3, 10));
        System.out.println("q2861 first: " + Q2861.maxNumberOfAlloys(3, 2, 15,
                List.of(List.of(1, 1, 1), List.of(1, 1, 10)),
                List.of(0, 0, 0), List.of(1, 2, 3)));
        System.out.println("q2861 second: " + Q2861.maxNumberOfAlloys(3, 2, 15,
                List.of(List.of(1, 1, 1), List.of(1, 1, 10)),
                List.of(0, 0, 100), List.of(1, 2, 3)));
    }
}
