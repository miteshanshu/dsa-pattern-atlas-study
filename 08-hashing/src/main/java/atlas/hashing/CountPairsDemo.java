package atlas.hashing;

import java.util.Arrays;

public final class CountPairsDemo {
    private CountPairsDemo() {}

    public static void main(String[] args) {
        int[] values = {2, 4, 2, 4, 4};
        System.out.println("input: " + Arrays.toString(values));
        System.out.println("enumerated pairs: " + CountPairs.enumerate(values, 6));
        System.out.println("prefix frequencies: " + CountPairs.prefixFrequencies(values, 6));
        System.out.println("sorted duplicate runs: " + CountPairs.sortedRuns(values, 6));
        System.out.println("input after both methods: " + Arrays.toString(values));
        System.out.println("equal values: " + CountPairs.prefixFrequencies(new int[]{3, 3, 3, 3}, 6));
        int[] zeros = new int[100000];
        System.out.println("one hundred thousand zeros: " + CountPairs.prefixFrequencies(zeros, 0));
        System.out.println("overflow is not a pair: " + CountPairs.prefixFrequencies(
                new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE}, 0));
    }
}
