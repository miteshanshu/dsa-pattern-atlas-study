package atlas.atcount;

/** The lesson counted three ways, the oracle beside it and the official examples of both problems. */
public final class CountDemo {

    private CountDemo() {
    }

    public static void main(String[] args) {
        System.out.println("lesson: thirteen over five bits, counted three ways");
        CountStats shift = new CountStats();
        CountStats clearing = new CountStats();
        CountStats builtIn = new CountStats();
        int byShift = CountWalk.byShift(13, shift);
        int byClearing = CountWalk.byClearing(13, clearing);
        int byBuiltIn = CountWalk.byBuiltIn(13, builtIn);
        System.out.println("shift ones " + byShift + " counters " + shift);
        System.out.println("clearing ones " + byClearing + " counters " + clearing);
        System.out.println("built in ones " + byBuiltIn + " counters " + builtIn);
        System.out.println("oracle ones " + CountOracle.run(13));
        System.out.println("all three agree " + (byShift == byClearing && byClearing == byBuiltIn));
        System.out.println("2311 first -> " + Q2311.longestSubsequence("1001010", 5));
        System.out.println("2311 second -> " + Q2311.longestSubsequence("00101001", 1));
        System.out.println("477 first -> " + Q477.totalHammingDistance(new int[] {4, 14, 2}));
        System.out.println("477 second -> " + Q477.totalHammingDistance(new int[] {4, 14, 4}));
    }
}
