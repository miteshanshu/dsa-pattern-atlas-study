package atlas.window;

public final class VariableCostWindowDemo {
    private VariableCostWindowDemo() { }
    public static void main(String[] args) {
        int[] costs = {2, 0, 3, 1, 0, 4};
        System.out.println("longest <= 4 = " + VariableCostWindow.longestAtMost(costs, 4));
        System.out.println("shortest >= 4 = " + VariableCostWindow.shortestAtLeast(costs, 4));
        System.out.println("count <= 4 = " + VariableCostWindow.countAtMost(costs, 4));
        for (var step : VariableCostWindow.traceLongest(costs, 4, costs.length)) {
            System.out.println(step);
        }
    }
}
