package atlas.atpref;

/** 1680. Concatenation of Consecutive Binary Numbers. */
public final class Q1680 {

    private static final int MOD = 1_000_000_007;

    private Q1680() {
    }

    public static int concatenatedBinary(int n) {
        if (n < 1) {
            throw new IllegalArgumentException("value below one: " + n);
        }
        long value = 0;
        int width = 0;
        for (int number = 1; number <= n; number++) {
            if ((number & (number - 1)) == 0) {
                width++;
            }
            value = ((value << width) | number) % MOD;
        }
        return (int) value;
    }
}
