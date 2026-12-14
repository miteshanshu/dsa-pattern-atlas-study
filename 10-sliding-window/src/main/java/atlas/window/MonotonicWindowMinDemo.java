package atlas.window;

public final class MonotonicWindowMinDemo {
    private MonotonicWindowMinDemo() { }
    public static void main(String[] args) {
        var trace = MonotonicWindowMin.trace(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3, 10);
        for (var step : trace.steps()) System.out.println(step);
        System.out.println("popped=" + trace.totalPopped() + " expired=" + trace.totalExpired());
    }
}
