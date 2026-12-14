package atlas.backtrack;

/** Problem 1994: the number of subsets whose product is a product of distinct primes. The ten primes up to 30 become ten bits, and the subsets are counted by masks over those bits. */
public final class GoodSubsets {
    private GoodSubsets() { }

    private static final int MOD = 1_000_000_007;
    private static final int[] PRIMES = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29};
    private static final int MASKS = 1 << 10;

    /** The most values accepted by the official constraints. */
    public static final int LIMIT = 100_000;

    /** The bit of every prime factor of a value, or -1 when a prime repeats, which no good subset may hold. */
    static int primeMask(int value) {
        if (value < 1 || value > 30) throw new IllegalArgumentException("value outside 1 to 30");
        int mask = 0;
        int rest = value;
        for (int i = 0; i < PRIMES.length; i++) {
            int times = 0;
            while (rest % PRIMES[i] == 0) {
                rest /= PRIMES[i];
                times++;
            }
            if (times > 1) return -1;
            if (times == 1) mask |= 1 << i;
        }
        return rest == 1 ? mask : -1;
    }

    public static int count(int[] nums) {
        if (nums == null || nums.length < 1 || nums.length > LIMIT) throw new IllegalArgumentException("need 1 to 100000 values");
        int[] times = new int[31];
        for (int value : nums) {
            if (value < 1 || value > 30) throw new IllegalArgumentException("value outside 1 to 30");
            times[value]++;
        }
        long[] ways = new long[MASKS];
        ways[0] = 1;
        for (int value = 2; value <= 30; value++) {
            if (times[value] == 0) continue;
            int mask = primeMask(value);
            if (mask < 0) continue;
            for (int held = MASKS - 1; held >= 0; held--) {
                if ((held & mask) != 0) continue;
                ways[held | mask] = (ways[held | mask] + ways[held] * times[value]) % MOD;
            }
        }
        long total = 0;
        for (int held = 1; held < MASKS; held++) total = (total + ways[held]) % MOD;
        long ones = 1;
        for (int i = 0; i < times[1]; i++) ones = ones * 2 % MOD;
        return (int) (total * ones % MOD);
    }
}
