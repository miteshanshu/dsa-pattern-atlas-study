package atlas.window;

public final class MinimumTargetWindowDemo {
    private MinimumTargetWindowDemo() { }
    public static void main(String[] args) {
        int[] input = {0, 2, 0, 3, 1, 0, 4};
        MinimumTargetWindow.Trace trace = MinimumTargetWindow.trace(input, 4, 20);
        for (MinimumTargetWindow.Candidate candidate : trace.candidates()) System.out.println(candidate);
        System.out.println("best=" + trace.best());
        System.out.println("inspected=" + trace.inspected() + ", candidates=" + trace.candidateCount());
        System.out.println("zero target=" + MinimumTargetWindow.shortest(new int[] {0, 0}, 0));
        System.out.println("huge target=" + MinimumTargetWindow.prefixBinary(input, Long.MAX_VALUE));
        System.out.println("width search=" + MinimumTargetWindow.lengthBinary(input, 4));
    }
}
