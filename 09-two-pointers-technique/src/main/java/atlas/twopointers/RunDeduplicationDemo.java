package atlas.twopointers;

import java.util.Arrays;

public final class RunDeduplicationDemo {
    private RunDeduplicationDemo() {}
    private static String prefix(int[] values, int size) {
        return Arrays.toString(Arrays.copyOf(values, size));
    }
    public static void main(String[] args) {
        int[] original = {-3,-3,0,2,2,2,7};
        int[] one = original.clone(), two = original.clone(), singles = original.clone();
        System.out.println("Original " + Arrays.toString(original));
        System.out.println("One per run " + prefix(one, RunDeduplication.onePerRun(one)));
        System.out.println("At most two " + prefix(two, RunDeduplication.atMost(two, 2)));
        System.out.println("Singleton runs " + prefix(singles, RunDeduplication.singletonRuns(singles)));
        System.out.println("Detached singleton copy " + Arrays.toString(RunDeduplication.singletonCopy(original)));
        System.out.println("Original unchanged " + Arrays.toString(original));
    }
}
