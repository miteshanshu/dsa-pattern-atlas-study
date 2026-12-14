package atlas.greedy;

/** LeetCode 1871. Jump Game VII. */
public final class Q1871 {

    private Q1871() {
    }

    /**
     * Returns whether the last index can be reached when every jump is between the two limits and lands
     * on a zero.
     *
     * @param s the row of positions, where a one cannot be landed on
     * @param minJump the shortest jump allowed
     * @param maxJump the longest jump allowed
     * @return true when the last index is reachable
     */
    public static boolean canReach(String s, int minJump, int maxJump) {
        int size = s.length();
        if (s.charAt(size - 1) != '0') {
            return false;
        }
        boolean[] reachable = new boolean[size];
        reachable[0] = true;
        int window = 0;
        for (int at = 1; at < size; at++) {
            int entering = at - minJump;
            if (entering >= 0 && reachable[entering]) {
                window++;
            }
            int leaving = at - maxJump - 1;
            if (leaving >= 0 && reachable[leaving]) {
                window--;
            }
            if (window > 0 && s.charAt(at) == '0') {
                reachable[at] = true;
            }
        }
        return reachable[size - 1];
    }

    /** Tries every jump from every reachable position, for small inputs. */
    public static boolean brute(String s, int minJump, int maxJump) {
        int size = s.length();
        boolean[] reachable = new boolean[size];
        reachable[0] = true;
        for (int at = 0; at < size; at++) {
            if (!reachable[at]) {
                continue;
            }
            int limit = Math.min(size - 1, at + maxJump);
            for (int to = at + minJump; to <= limit; to++) {
                if (s.charAt(to) == '0') {
                    reachable[to] = true;
                }
            }
        }
        return reachable[size - 1];
    }
}
