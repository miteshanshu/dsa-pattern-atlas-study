package atlas.atpow;

/** 231. Power of Two. */
public final class Q231 {

    private Q231() {
    }

    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }
}
