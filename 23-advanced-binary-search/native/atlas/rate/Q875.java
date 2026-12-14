package atlas.rate;

/** 875. Koko Eating Bananas. */
public final class Q875 {

    private Q875() {
    }

    public static int minEatingSpeed(int[] piles, int h) {
        if (piles == null || piles.length == 0 || h < piles.length) {
            return -1;
        }
        int low = 1;
        int high = 0;
        for (int pile : piles) {
            if (pile > high) {
                high = pile;
            }
        }
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (hoursAt(piles, mid) <= h) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    static long hoursAt(int[] piles, int rate) {
        long hours = 0;
        for (int pile : piles) {
            hours += (pile + rate - 1) / rate;
        }
        return hours;
    }
}
