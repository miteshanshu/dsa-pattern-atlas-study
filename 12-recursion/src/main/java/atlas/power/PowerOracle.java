package atlas.power;

import java.math.BigInteger;

/** Loop and big integer oracles for the power classes and the practice problems. */
public final class PowerOracle {
    private PowerOracle() { }

    public static long byLoop(long base, int exponent, long mod) {
        long result = 1 % mod;
        for (int i = 0; i < exponent; i++) result = result * (base % mod) % mod;
        return result;
    }

    public static long byBigInteger(long base, int exponent, long mod) {
        return BigInteger.valueOf(base).modPow(BigInteger.valueOf(exponent), BigInteger.valueOf(mod)).longValue();
    }

    /** The calls of the linear form, counted by running it. */
    public static int countLinear(int exponent) {
        return exponent == 0 ? 1 : 1 + countLinear(exponent - 1);
    }

    /** The calls of the two-call form, counted by running it. */
    public static int countTwo(int exponent) {
        if (exponent <= 1) return 1;
        return 1 + countTwo(exponent / 2) + countTwo(exponent - exponent / 2);
    }

    /** The calls of the reuse form, counted by running it. */
    public static int countReuse(int exponent) {
        return exponent == 0 ? 1 : 1 + countReuse(exponent / 2);
    }

    /** The calls of the squaring form, counted by running it. */
    public static int countSquaring(int exponent) {
        if (exponent == 0) return 1;
        return exponent % 2 == 1 ? 1 + countSquaring(exponent - 1) : 1 + countSquaring(exponent / 2);
    }

    /** The multiplications of the squaring form, counted by running it. */
    public static int multiplicationsSquaring(int exponent) {
        if (exponent == 0) return 0;
        return 1 + (exponent % 2 == 1 ? multiplicationsSquaring(exponent - 1) : multiplicationsSquaring(exponent / 2));
    }

    public static boolean isPowerOfThreeByLoop(long n) {
        for (long p = 1; p <= n; p *= 3) if (p == n) return true;
        return false;
    }

    /** Problem 2550 by moving every monkey: it collides when two end on one vertex or two swap along an edge. */
    public static long monkeysByEnumeration(int n) {
        long colliding = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            boolean[] occupied = new boolean[n];
            boolean collision = false;
            for (int i = 0; i < n && !collision; i++) {
                boolean clockwise = (mask >> i & 1) == 1;
                int target = clockwise ? (i + 1) % n : (i + n - 1) % n;
                if (occupied[target]) collision = true;
                occupied[target] = true;
                int next = (i + 1) % n;
                boolean nextClockwise = (mask >> next & 1) == 1;
                if (clockwise && !nextClockwise) collision = true;
            }
            if (collision) colliding++;
        }
        return colliding;
    }

    /** Problem 891 by listing every non-empty subsequence. */
    public static long widthsByEnumeration(int[] nums, long mod) {
        int n = nums.length;
        long total = 0;
        for (int mask = 1; mask < (1 << n); mask++) {
            int lo = Integer.MAX_VALUE, hi = Integer.MIN_VALUE;
            for (int i = 0; i < n; i++) {
                if ((mask >> i & 1) == 1) {
                    lo = Math.min(lo, nums[i]);
                    hi = Math.max(hi, nums[i]);
                }
            }
            total = (total + hi - lo) % mod;
        }
        return total;
    }

    /** Problem 891 by the sorted formula with exact big integers. */
    public static long widthsByBigInteger(int[] nums, long mod) {
        int[] sorted = nums.clone();
        java.util.Arrays.sort(sorted);
        int n = sorted.length;
        BigInteger total = BigInteger.ZERO;
        for (int i = 0; i < n; i++) {
            BigInteger weight = BigInteger.TWO.pow(i).subtract(BigInteger.TWO.pow(n - 1 - i));
            total = total.add(weight.multiply(BigInteger.valueOf(sorted[i])));
        }
        return total.mod(BigInteger.valueOf(mod)).longValue();
    }
}
