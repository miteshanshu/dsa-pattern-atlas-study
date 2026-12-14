package atlas.assign;

/** 2071. Maximum Number of Tasks You Can Assign, under the judge's signature. */
public final class Q2071 {

    private Q2071() {
    }

    public static int maxTaskAssign(int[] tasks, int[] workers, int pills,
            int strength) {
        return Assign.maxCovered(workers, tasks, pills, strength);
    }
}
