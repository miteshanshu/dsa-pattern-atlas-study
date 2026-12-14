package atlas.productself;

/** Standalone solution: only the sign of the product matters, so count the negatives and stop at a zero. */
public final class SignOfProduct {
    public int arraySign(int[] nums) {
        int sign = 1;
        for (int v : nums) {
            if (v == 0) return 0;
            if (v < 0) sign = -sign;
        }
        return sign;
    }
}
