package atlas.uniqperm;

import java.util.Arrays;

/** Prints the different orders of a multiset, the three ways to build them, and the practice answers. */
public final class UniqPermDemo {
    private UniqPermDemo() { }

    public static void main(String[] args) {
        int[] values = {1, 1, 2};
        System.out.println("values " + Arrays.toString(values));
        System.out.println("sort and skip " + UniqueOracle.sortedText(UniquePermutations.bySortAndSkip(values).permutations()));
        System.out.println("swap and seen " + UniqueOracle.sortedText(UniquePermutations.bySwapWithSeenSet(values).permutations()));
        System.out.println("counts " + UniqueOracle.sortedText(UniquePermutations.byCounts(values).permutations()));
        System.out.println("calls " + UniquePermutations.bySortAndSkip(values).calls()
                + " " + UniquePermutations.bySwapWithSeenSet(values).calls()
                + " " + UniquePermutations.byCounts(values).calls()
                + ", deepest placed " + UniquePermutations.byCounts(values).depth());
        System.out.println("count " + UniquePermutations.countDistinct(values));
        int[] mixed = {1, 1, 2, 2};
        System.out.println("values " + Arrays.toString(mixed) + " orders " + UniquePermutations.byCounts(mixed).permutations().size()
                + " count " + UniquePermutations.countDistinct(mixed));
        System.out.println("3146 abc/bac -> " + PermutationDifference.permutationDifference("abc", "bac"));
        System.out.println("670 2736 -> " + MaximumSwap.maximumSwap(2736) + " and 9973 -> " + MaximumSwap.maximumSwap(9973));
        System.out.println("854 ab/ba -> " + KSimilar.kSimilarity("ab", "ba") + " and abc/bca -> " + KSimilar.kSimilarity("abc", "bca"));
        System.out.println("854 aabc/abca -> " + KSimilar.kSimilarity("aabc", "abca"));
    }
}
