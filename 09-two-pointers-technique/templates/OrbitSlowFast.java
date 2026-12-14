public final class OrbitSlowFast {
    private OrbitSlowFast() {}
    /** Prevalidated finite successor table: each successor and head is -1 or a valid ID. */
    public static int entry(int[] next, int head) {
        int slow = head, fast = head;
        while (fast != -1 && next[fast] != -1) {
            slow = next[slow]; fast = next[next[fast]];
            if (slow == fast) {
                slow = head;
                while (slow != fast) { slow = next[slow]; fast = next[fast]; }
                return slow;
            }
        }
        return -1;
    }
}
