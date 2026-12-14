package atlas.window;

public final class ReplacementFrontierDemo {
    private ReplacementFrontierDemo() { }
    public static void main(String[] args) {
        var trace = ReplacementFrontier.trace("AABABBA", 1, 20);
        for (var step : trace.steps()) System.out.println(step);
        System.out.println(ReplacementFrontier.plan("AABABBA", 1));
        System.out.println(ReplacementFrontier.plan("ABBA", 2));
        System.out.println("historicalLength=" + ReplacementFrontier.historicalLength("AABABBA", 1));
    }
}
