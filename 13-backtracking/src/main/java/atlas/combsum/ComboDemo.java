package atlas.combsum;

/** Prints the numbers the lesson uses and the official examples of problems 1518, 77 and 902. */
public final class ComboDemo {
    private ComboDemo() { }

    public static void main(String[] args) {
        int[] first = {2, 3, 6, 7};
        CombinationSum.Result seven = CombinationSum.withReuse(first, 7);
        CombinationSum.Result once = CombinationSum.withoutReuse(first, 7);
        int[] second = {2, 3, 5};
        CombinationSum.Result eight = CombinationSum.withReuse(second, 8);
        System.out.println("lesson 2,3,6,7 target 7 answers=" + seven.combinations().size() + " calls=" + seven.calls() + " depth=" + seven.depth());
        System.out.println("lesson 2,3,6,7 order " + seven.combinations());
        System.out.println("lesson withoutReuse answers=" + once.combinations().size() + " " + once.combinations());
        System.out.println("lesson 2,3,5 target 8 answers=" + eight.combinations().size() + " " + eight.combinations());
        System.out.println("lesson countWithReuse(2,3,5 to 8)=" + CombinationSum.countWithReuse(second, 8));
        System.out.println("lesson countWithReuse(2,3,6,7 to 7)=" + CombinationSum.countWithReuse(first, 7));
        System.out.println("lesson trace " + String.join(" | ", CombinationSum.trace(new int[] {2, 3}, 5)));
        System.out.println("1518 example1 answer=" + WaterBottles.numWaterBottles(9, 3));
        System.out.println("1518 example2 answer=" + WaterBottles.numWaterBottles(15, 4));
        System.out.println("77 example1 count=" + Combinations.combine(4, 2).size() + " " + Combinations.combine(4, 2));
        System.out.println("77 example2 " + Combinations.combine(1, 1));
        System.out.println("902 example1 answer=" + DigitSetNumbers.atMostNGivenDigitSet(new String[] {"1", "3", "5", "7"}, 100));
        System.out.println("902 example2 answer=" + DigitSetNumbers.atMostNGivenDigitSet(new String[] {"1", "4", "9"}, 1000000000));
        System.out.println("902 example3 answer=" + DigitSetNumbers.atMostNGivenDigitSet(new String[] {"7"}, 8));
    }
}
