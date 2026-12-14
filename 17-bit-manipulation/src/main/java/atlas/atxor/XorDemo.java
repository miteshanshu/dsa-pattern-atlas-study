package atlas.atxor;

/** Prints the lesson, the counters of both passes, the oracle and both problems' official examples. */
public final class XorDemo {

    private XorDemo() {
    }

    public static void main(String[] args) {
        int[] values = {4, 1, 2, 1, 2};
        System.out.println("lesson: four, one, two, one, two");
        System.out.println("cancelling " + XorWalk.cancel(values));
        System.out.println("counting " + XorWalk.byFrequency(values));
        System.out.println("oracle " + XorOracle.single("4 1 2 1 2"));
        System.out.println("both agree " + (XorWalk.cancel(values).survivor()
                == XorWalk.byFrequency(values).survivor()
                && XorWalk.byFrequency(values).survivor() == XorOracle.single("4 1 2 1 2")));
        System.out.println("136 first -> " + Q136.singleNumber(new int[] {2, 2, 1}));
        System.out.println("136 second -> " + Q136.singleNumber(new int[] {4, 1, 2, 1, 2}));
        System.out.println("136 third -> " + Q136.singleNumber(new int[] {1}));
        System.out.println("3158 first -> " + Q3158.duplicateNumbersXOR(new int[] {1, 2, 1, 3}));
        System.out.println("3158 second -> " + Q3158.duplicateNumbersXOR(new int[] {1, 2, 3}));
        System.out.println("3158 third -> " + Q3158.duplicateNumbersXOR(new int[] {1, 2, 2, 1}));
    }
}
