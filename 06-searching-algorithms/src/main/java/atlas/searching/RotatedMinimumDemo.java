package atlas.searching;

public final class RotatedMinimumDemo {
    private RotatedMinimumDemo() { }
    public static void main(String[] args) {
        int[] distinct = {4,5,6,7,0,1,2};
        RotatedMinimum.Trace trace = RotatedMinimum.inspectDistinct(distinct);
        System.out.println(trace.index());
        System.out.println(RotatedMinimum.distinctValue(distinct).orElseThrow());
        for (RotatedMinimum.Step step : trace.steps())
            System.out.println(step.low() + ":" + step.high() + ":" + step.mid()
                    + " -> " + step.nextLow() + ":" + step.nextHigh());
        System.out.println(RotatedMinimum.duplicateIndex(new int[]{1,1,1,2,1}));
        System.out.println(RotatedMinimum.duplicateValue(new int[0]));
    }
}
