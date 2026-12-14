package atlas.recursion;

/** Standalone solution: peel the last digit in base k and recurse on the rest, with zero as the base case. */
public final class SumDigitsBaseK {
    public int sumBase(int n, int k) {
        if (n == 0) return 0;
        return n % k + sumBase(n / k, k);
    }
}
