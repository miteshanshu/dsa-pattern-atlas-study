package atlas.atpair;

/** Prints the lesson, the split's counters, the counted route and both problems' official examples. */
public final class PairDemo {

    private PairDemo() {
    }

    public static void main(String[] args) {
        int[] values = {1, 2, 3, 2, 1, 4};
        System.out.println("lesson: one, two, three, two, one, four");
        System.out.println("split " + PairWalk.split(values));
        System.out.println("counting " + PairWalk.byCounting(values));
        System.out.println("oracle " + PairOracle.pair("1 2 3 2 1 4"));
        System.out.println("both agree " + PairWalk.split(values).equals(PairWalk.byCounting(values))
                + " and the oracle agrees " + PairWalk.split(values).equals(PairOracle.pair("1 2 3 2 1 4")));
        System.out.println("2429 first -> " + Q2429.minimizeXor(3, 5));
        System.out.println("2429 second -> " + Q2429.minimizeXor(1, 12));
        System.out.println("2683 first -> " + Q2683.doesValidArrayExist(new int[] {1, 1, 0}));
        System.out.println("2683 second -> " + Q2683.doesValidArrayExist(new int[] {1, 1}));
        System.out.println("2683 third -> " + Q2683.doesValidArrayExist(new int[] {1, 0}));
    }
}
