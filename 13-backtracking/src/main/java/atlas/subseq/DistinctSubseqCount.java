package atlas.subseq;

/** Problem 940: the number of distinct non-empty subsequences, modulo 1000000007. */
public final class DistinctSubseqCount {
    private static final int MOD = 1_000_000_007;

    private DistinctSubseqCount() { }

    public static int distinctSubseqII(String s) {
        if (s == null) {
            throw new IllegalArgumentException("s is required");
        }
        long[] ending = new long[26];
        long total = 0;
        for (int i = 0; i < s.length(); i++) {
            int letter = s.charAt(i) - 'a';
            long previous = ending[letter];
            ending[letter] = (total + 1) % MOD;
            total = ((total - previous + ending[letter]) % MOD + MOD) % MOD;
        }
        return (int) total;
    }
}
