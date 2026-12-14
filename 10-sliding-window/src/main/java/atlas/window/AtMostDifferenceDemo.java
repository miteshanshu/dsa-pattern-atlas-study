package atlas.window;

public final class AtMostDifferenceDemo {
    public static void main(String[] args) {
        int[] nums = {1, 0, 1, 0, 1};
        AtMostDifferenceWindow.Trace t = AtMostDifferenceWindow.trace(nums, 2, nums.length);
        for (AtMostDifferenceWindow.Step s : t.steps()) {
            System.out.println("right=" + s.right() + " left=" + s.left() + " sum=" + s.windowSum() + " added=" + s.added() + " total=" + s.runningTotal());
        }
        System.out.println("atMost(2)=" + t.total() + " atMost(1)=" + AtMostDifferenceWindow.countAtMost(nums, 1)
                + " exactly(2)=" + AtMostDifferenceWindow.countExactly(nums, 2));
    }
}
