package atlas.sorting;

public final class RangeMergeDemo {
    private RangeMergeDemo() { }
    public static void main(String[] args) {
        int[] values = {4, 1, 3, 2};
        var trace = RangeMerge.trace(values);
        for (var step : trace.steps()) {
            System.out.println("[" + step.lo() + "," + step.mid() + ") + ["
                    + step.mid() + "," + step.hi() + "): " + step.before() + " -> " + step.after());
        }
        System.out.println(trace.work());
        System.out.println(trace.result());
        System.out.println("ordered adaptive: " + RangeMerge.adaptive(values));
    }
}
