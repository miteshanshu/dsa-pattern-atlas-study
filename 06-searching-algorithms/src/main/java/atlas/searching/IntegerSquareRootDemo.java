package atlas.searching;

public final class IntegerSquareRootDemo {
    private IntegerSquareRootDemo() { }
    public static void main(String[] args) {
        var trace = IntegerSquareRoot.trace(27);
        for (var step : trace.probes()) System.out.println(step);
        System.out.println("floor=" + trace.root());
        System.out.println("ceiling=" + IntegerSquareRoot.ceiling(27));
        System.out.println("square10=" + IntegerSquareRoot.isPerfectSquare(10));
        System.out.println("longMax=" + IntegerSquareRoot.floor(Long.MAX_VALUE));
        System.out.println("sum5=" + IntegerSquareRoot.sumOfTwoSquaresBySearch(5));
    }
}
