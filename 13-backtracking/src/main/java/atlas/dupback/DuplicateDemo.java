package atlas.dupback;

/** Prints the numbers the lesson uses and the official examples of problems 2506, 954 and 1655. */
public final class DuplicateDemo {
    private DuplicateDemo() { }

    public static void main(String[] args) {
        int[] a = {1, 2, 2};
        DuplicateSubsets.Result without = DuplicateSubsets.withoutSkipping(a);
        DuplicateSubsets.Result with = DuplicateSubsets.withSkipping(a);
        System.out.println("lesson withoutSkipping subsets=" + without.subsets().size() + " calls=" + without.calls() + " depth=" + without.depth());
        System.out.println("lesson withSkipping subsets=" + with.subsets().size() + " calls=" + with.calls() + " depth=" + with.depth());
        System.out.println("lesson withSkipping order " + with.subsets());
        System.out.println("lesson distinctCount " + DuplicateSubsets.distinctCount(a));
        System.out.println("lesson trace " + String.join(" | ", DuplicateSubsets.trace(a)));
        System.out.println("lesson threeOnes distinctCount=" + DuplicateSubsets.distinctCount(new int[] {1, 1, 1})
            + " subsets=" + DuplicateSubsets.withSkipping(new int[] {1, 1, 1}).subsets().size());
        System.out.println("lesson allDistinct distinctCount=" + DuplicateSubsets.distinctCount(new int[] {3, 1, 2})
            + " subsets=" + DuplicateSubsets.withSkipping(new int[] {3, 1, 2}).subsets().size());
        System.out.println("2506 example1 answer=" + SimilarStrings.count(new String[] {"aba", "aabb", "abcd", "bac", "aabc"}));
        System.out.println("2506 example2 answer=" + SimilarStrings.count(new String[] {"aabb", "ab", "ba"}));
        System.out.println("2506 example3 answer=" + SimilarStrings.count(new String[] {"nba", "cba", "dba"}));
        System.out.println("954 example1 answer=" + DoubledPairs.canReorder(new int[] {3, 1, 3, 6}));
        System.out.println("954 example2 answer=" + DoubledPairs.canReorder(new int[] {2, 1, 2, 6}));
        System.out.println("954 example3 answer=" + DoubledPairs.canReorder(new int[] {4, -2, 2, -4}));
        System.out.println("1655 example1 answer=" + DistributeIntegers.canDistribute(new int[] {1, 2, 3, 4}, new int[] {2}));
        System.out.println("1655 example2 answer=" + DistributeIntegers.canDistribute(new int[] {1, 2, 3, 3}, new int[] {2}));
        System.out.println("1655 example3 answer=" + DistributeIntegers.canDistribute(new int[] {1, 1, 2, 2}, new int[] {2, 2}));
    }
}
