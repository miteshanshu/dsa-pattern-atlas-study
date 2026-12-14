/** Valid Permutations for DI Sequence (LeetCode 903), standalone: count by the rank of the last value. */
public final class DiCount {
    public static final int MOD = 1_000_000_007;

    public static int countValid(String s) {
        int n = s.length();
        long[] ways = new long[n + 2];
        ways[1] = 1;
        int reach = 1;
        for (int step = 0; step < n; step++) {
            long[] next = new long[n + 2];
            if (s.charAt(step) == 'I') {
                long running = 0;
                for (int rank = 1; rank <= reach + 1; rank++) {
                    next[rank] = running;
                    running = (running + ways[rank]) % MOD;
                }
            } else {
                long running = 0;
                for (int rank = reach + 1; rank >= 1; rank--) {
                    running = (running + ways[rank]) % MOD;
                    next[rank] = running;
                }
            }
            ways = next;
            reach++;
        }
        long total = 0;
        for (long way : ways) {
            total = (total + way) % MOD;
        }
        return (int) total;
    }

    public static void main(String[] args) {
        for (String s : new String[] {"DID", "D", "DIDIDIDI"}) {
            System.out.println(s + " -> " + countValid(s));
        }
    }
}
