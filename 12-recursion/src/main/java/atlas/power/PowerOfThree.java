package atlas.power;

/** Standalone solution: a call returns false for a number below 1 or not divisible by 3, returns true for 1, and otherwise asks the same question about the number divided by 3, so the calls count the exponent down. */
public final class PowerOfThree {
    public boolean isPowerOfThree(int n) {
        if (n < 1) return false;
        if (n == 1) return true;
        if (n % 3 != 0) return false;
        return isPowerOfThree(n / 3);
    }
}
