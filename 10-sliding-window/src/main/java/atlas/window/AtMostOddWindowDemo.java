package atlas.window;

public final class AtMostOddWindowDemo {
    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 1, 1};
        AtMostOddWindow.Trace t = AtMostOddWindow.trace(nums, 2, nums.length);
        for (AtMostOddWindow.Step s : t.steps()) {
            System.out.println("right=" + s.right() + " left=" + s.left() + " odds=" + s.odds() + " added=" + s.added() + " total=" + s.runningTotal());
        }
        System.out.println("atMost(2)=" + t.total() + " exactly(2)=" + AtMostOddWindow.countExactly(nums, 2));
    }
}
