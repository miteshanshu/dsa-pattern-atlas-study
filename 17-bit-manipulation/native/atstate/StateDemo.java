package atlas.atstate;

/** Prints the lesson, the state counters, the four operations and both problems' official examples. */
public final class StateDemo {

    private StateDemo() {
    }

    public static void main(String[] args) {
        int items = 4;
        int mask = StateOracle.mask("1010");
        System.out.println("lesson: four items, sixteen states");
        System.out.println("states " + StateWalk.states(items).size() + " counters " + StateWalk.counters(items));
        System.out.println("mask ten " + mask + " holds one " + StateWalk.test(mask, 1)
                + " holds two " + StateWalk.test(mask, 2));
        System.out.println("add three " + StateWalk.add(mask, 3) + " remove one " + StateWalk.remove(mask, 1)
                + " toggle two " + StateWalk.toggle(mask, 2) + " count " + StateWalk.count(mask));
        System.out.println("1799 first -> " + Q1799.maxScore(new int[] {1, 2}));
        System.out.println("1799 second -> " + Q1799.maxScore(new int[] {3, 4, 6, 8}));
        System.out.println("1799 third -> " + Q1799.maxScore(new int[] {1, 2, 3, 4, 5, 6}));
        System.out.println("2172 first -> " + Q2172.maximumANDSum(new int[] {1, 2, 3, 4, 5, 6}, 3));
        System.out.println("2172 second -> " + Q2172.maximumANDSum(new int[] {1, 3, 10, 4, 7, 1}, 9));
    }
}
