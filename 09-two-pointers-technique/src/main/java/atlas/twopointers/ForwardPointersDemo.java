package atlas.twopointers;

import java.util.Arrays;

public final class ForwardPointersDemo {
    private ForwardPointersDemo() {}
    public static void main(String[] args) {
        int[] values = {3, 0, 3, 2, 2, 3, -1};
        System.out.println("Copy: " + Arrays.toString(ForwardPointers.withoutValueCopy(values, 3)));
        int length = ForwardPointers.removeStable(values, 3);
        System.out.println("Stable prefix: " + Arrays.toString(Arrays.copyOf(values, length)));
        int[] sorted = {-2, -2, -2, 0, 0, 5, 5, 5};
        length = ForwardPointers.capSortedRuns(sorted, 2);
        System.out.println("At most two: " + Arrays.toString(Arrays.copyOf(sorted, length)));
        char[] chars = "abbbbbbbbbbbbcc".toCharArray();
        length = ForwardPointers.compressRuns(chars);
        System.out.println("Compressed prefix: " + new String(chars, 0, length));
        int[] next = {1, 2, 3, 4, 2};
        System.out.println("Cycle entry ID: " + ForwardPointers.cycleEntryFloyd(next, 0));
        System.out.println("Successors unchanged: " + Arrays.toString(next));
    }
}
