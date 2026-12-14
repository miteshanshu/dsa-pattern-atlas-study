package atlas.backtrack;

import java.util.ArrayList;
import java.util.List;

/** Prints the numbers the lesson uses and the official examples of problems 1534, 784 and 1994. */
public final class BacktrackDemo {
    private BacktrackDemo() { }

    public static void main(String[] args) {
        int[] three = {1, 2, 3};
        SubsetGeneration.Result pick = SubsetGeneration.pickNotPick(three);
        SubsetGeneration.Result include = SubsetGeneration.includeExclude(three);
        System.out.println("lesson pickNotPick " + pick.subsets().size() + " subsets calls=" + pick.calls() + " depth=" + pick.depth());
        System.out.println("lesson includeExclude " + include.subsets().size() + " subsets calls=" + include.calls() + " depth=" + include.depth());
        System.out.println("lesson pickNotPick order " + pick.subsets());
        System.out.println("lesson includeExclude order " + include.subsets());
        System.out.println("lesson countByMask " + SubsetGeneration.countByMask(3));
        List<List<Integer>> broken = SubsetGeneration.pickNotPickWithoutCopy(three);
        int distinct = 0;
        List<List<Integer>> seen = new ArrayList<>();
        for (List<Integer> one : broken) {
            boolean known = false;
            for (List<Integer> other : seen) if (other == one) known = true;
            if (!known) { seen.add(one); distinct++; }
        }
        System.out.println("lesson missingCopy entries=" + broken.size() + " distinct=" + distinct + " value=" + broken.get(0));
        int[] four = {1, 2, 3, 4};
        System.out.println("lesson fourItems pickNotPick calls=" + SubsetGeneration.pickNotPick(four).calls()
            + " includeExclude calls=" + SubsetGeneration.includeExclude(four).calls()
            + " subsets=" + SubsetGeneration.includeExclude(four).subsets().size());
        System.out.println("lesson trace " + String.join(" | ", SubsetGeneration.trace(new int[] {1, 2})));
        System.out.println("1534 example1 answer=" + GoodTriplets.count(new int[] {3, 0, 1, 1, 9, 7}, 7, 2, 3));
        System.out.println("1534 example2 answer=" + GoodTriplets.count(new int[] {1, 1, 2, 2, 3}, 0, 0, 1));
        System.out.println("784 example1 answer=" + LetterCasePermutation.permute("a1b2"));
        System.out.println("784 example2 answer=" + LetterCasePermutation.permute("3z4"));
        System.out.println("1994 example1 answer=" + GoodSubsets.count(new int[] {1, 2, 3, 4}));
        System.out.println("1994 example2 answer=" + GoodSubsets.count(new int[] {4, 2, 3, 15}));
    }
}
