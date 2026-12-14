package atlas.permgen;

/**
 * Beautiful Arrangement II (LeetCode 667): arrange 1..n so that the gaps between neighbours take
 * exactly k different sizes. The largest k sizes come from one zigzag over 1..k+1, and the rest of
 * the numbers follow in order, which only ever repeats a gap of 1.
 */
public final class BeautifulArrangementII {
    private BeautifulArrangementII() { }

    /** An arrangement of 1..n whose neighbour gaps take exactly k different sizes. */
    public static int[] constructArray(int n, int k) {
        if (n < 2 || k < 1 || k >= n) {
            throw new IllegalArgumentException("need 1 <= k < n");
        }
        int[] out = new int[n];
        int smallest = 1;
        int largest = k + 1;
        for (int slot = 0; slot <= k; slot++) {
            out[slot] = (slot % 2 == 0) ? smallest++ : largest--;
        }
        for (int slot = k + 1; slot < n; slot++) {
            out[slot] = slot + 1;
        }
        return out;
    }

    /** How many different gap sizes the arrangement shows. */
    public static int gapSizes(int[] arrangement) {
        boolean[] present = new boolean[arrangement.length + 1];
        int distinct = 0;
        for (int slot = 1; slot < arrangement.length; slot++) {
            int gap = Math.abs(arrangement[slot] - arrangement[slot - 1]);
            if (!present[gap]) {
                present[gap] = true;
                distinct++;
            }
        }
        return distinct;
    }

    /** True when the arrangement holds every number from 1 to its length exactly once. */
    public static boolean isArrangementOfOneToN(int[] arrangement) {
        boolean[] seen = new boolean[arrangement.length + 1];
        for (int value : arrangement) {
            if (value < 1 || value > arrangement.length || seen[value]) {
                return false;
            }
            seen[value] = true;
        }
        return true;
    }
}
