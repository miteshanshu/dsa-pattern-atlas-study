package atlas.atdpc;

/** 762. Prime Number of Set Bits in Binary Representation. */
public final class Q762 {

    private static final boolean[] PRIME = {false, false, true, true, false, true, false, true, false, false,
        false, true, false, true, false, false, false, true, false, true, false};

    private Q762() {
    }

    public static int countPrimeSetBits(int left, int right) {
        if (left < 1 || right < left) {
            throw new IllegalArgumentException("bad range " + left + " " + right);
        }
        int[] counts = BitDpWalk.byHalving(right);
        int found = 0;
        for (int value = left; value <= right; value++) {
            if (PRIME[counts[value]]) {
                found++;
            }
        }
        return found;
    }
}
