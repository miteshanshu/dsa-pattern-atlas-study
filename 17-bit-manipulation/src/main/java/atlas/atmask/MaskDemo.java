package atlas.atmask;

import java.util.List;

/** Prints the lesson, the counters, the two enumerations and both problems' official examples. */
public final class MaskDemo {

    private MaskDemo() {
    }

    public static void main(String[] args) {
        int[] values = {1, 2, 3};
        System.out.println("lesson: one, two, three");
        List<List<Integer>> subsets = MaskWalk.enumerate(values);
        System.out.println("masks " + subsets.size() + " counters " + MaskWalk.counters(values.length));
        System.out.println("mask five -> " + subsets.get(5));
        System.out.println("last mask -> " + subsets.get(subsets.size() - 1));
        System.out.println("oracle count " + MaskOracle.enumerate(values).size()
                + " and the same subsets " + MaskOracle.enumerate(values).equals(subsets));
        System.out.println("xor total " + MaskWalk.xorTotal(values));
        System.out.println("1863 first -> " + Q1863.subsetXORSum(new int[] {1, 3}));
        System.out.println("1863 second -> " + Q1863.subsetXORSum(new int[] {5, 1, 6}));
        System.out.println("318 first -> " + Q318.maxProduct(new String[] {"abcw", "baz", "foo", "bar", "xtfn", "abcdef"}));
        System.out.println("318 second -> " + Q318.maxProduct(new String[] {"a", "ab", "abc", "d", "cd", "bcd", "abcd"}));
        System.out.println("318 third -> " + Q318.maxProduct(new String[] {"a", "aa", "aaa", "aaaa"}));
    }
}
