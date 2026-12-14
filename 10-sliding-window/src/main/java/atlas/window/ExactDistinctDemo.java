package atlas.window;

public final class ExactDistinctDemo {
    private ExactDistinctDemo() { }
    public static void main(String[] args) {
        int[] values = {1, 2, 1, 2, 3};
        for (var step : ExactDistinctWindow.trace(values, 2, values.length))
            System.out.printf("right=%d value=%d starts=[%d,%d) add=%d total=%d%n",
                    step.right(), step.token(), step.leftK(), step.leftFewer(),
                    step.contribution(), step.total());
        System.out.println("twoPass=" + ExactDistinctWindow.twoPass(values, 2));
        System.out.println("zeroTarget=" + ExactDistinctWindow.count(values, 0));
        System.out.println("atMost2=" + ExactDistinctWindow.countAtMost(values, 2));
        System.out.println("atMost1=" + ExactDistinctWindow.countAtMost(values, 1));
    }
}
