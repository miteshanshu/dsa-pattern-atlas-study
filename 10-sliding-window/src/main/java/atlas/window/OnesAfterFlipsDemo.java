package atlas.window;

public final class OnesAfterFlipsDemo {
    public static void main(String[] args) {
        int[] bits = {1, 0, 1, 1, 0, 0, 1, 1, 1, 0};
        var trace = OnesAfterFlips.trace(bits, 2, 20);
        for (var step : trace.steps()) System.out.println(step);
        System.out.println("best=" + trace.best());
        System.out.println("plan=" + OnesAfterFlips.plan(bits, 2));
        var capped = OnesAfterFlips.trace(bits, 2, 1);
        System.out.println("cap1 retained=" + capped.steps().size() + " inspected=" + capped.inspected());
        int[] lazyContrast = {1, 1, 0, 0};
        System.out.println("lazy length=" + OnesAfterFlips.lazyLength(lazyContrast, 0)
                + " valid witness=" + OnesAfterFlips.sliding(lazyContrast, 0));
    }
}
