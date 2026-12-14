/** Exact judge adapter: the ten primes up to 30 become ten bits, each value with no repeated prime is a choice of its bit, and the subsets are counted by masks over those bits. */
class Solution {
    private static final int MOD = 1_000_000_007;
    private static final int[] PRIMES = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29};

    public int numberOfGoodSubsets(int[] nums) {
        int[] times = new int[31];
        for (int value : nums) times[value]++;
        long[] ways = new long[1 << 10];
        ways[0] = 1;
        for (int value = 2; value <= 30; value++) {
            if (times[value] == 0) continue;
            int mask = maskOf(value);
            if (mask < 0) continue;
            for (int held = ways.length - 1; held >= 0; held--) {
                if ((held & mask) != 0) continue;
                ways[held | mask] = (ways[held | mask] + ways[held] * times[value]) % MOD;
            }
        }
        long total = 0;
        for (int held = 1; held < ways.length; held++) total = (total + ways[held]) % MOD;
        long ones = 1;
        for (int i = 0; i < times[1]; i++) ones = ones * 2 % MOD;
        return (int) (total * ones % MOD);
    }

    private int maskOf(int value) {
        int mask = 0;
        int rest = value;
        for (int i = 0; i < PRIMES.length; i++) {
            int count = 0;
            while (rest % PRIMES[i] == 0) {
                rest /= PRIMES[i];
                count++;
            }
            if (count > 1) return -1;
            if (count == 1) mask |= 1 << i;
        }
        return rest == 1 ? mask : -1;
    }
}
