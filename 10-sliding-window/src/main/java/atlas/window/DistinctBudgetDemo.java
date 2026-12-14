package atlas.window;

public final class DistinctBudgetDemo {
    private DistinctBudgetDemo() { }
    public static void main(String[] args) {
        int[] a = {1, 2, 1, 3, 3, 2, 2, 4};
        DistinctBudgetWindow.trace(a, 2, 20).forEach(System.out::println);
        System.out.println("best = " + DistinctBudgetWindow.longest(a, 2));
        System.out.println("atMost = " + DistinctBudgetWindow.countAtMost(a, 2));
        System.out.println("scalar = " + DistinctBudgetWindow.longestScalars("a\uD83D\uDE42a\uD83D\uDE42b", 2));
    }
}
