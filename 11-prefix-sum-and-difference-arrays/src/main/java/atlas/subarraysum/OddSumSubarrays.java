package atlas.subarraysum;

/** Standalone solution: only the parity of each prefix matters, so count the even and odd prefixes seen so far. */
public final class OddSumSubarrays {
    public int numOfSubarrays(int[] arr) {
        long even = 1, odd = 0, count = 0;
        int parity = 0;
        for (int v : arr) {
            parity ^= v & 1;
            if (parity == 1) {
                count += even;
                odd++;
            } else {
                count += odd;
                even++;
            }
        }
        return (int) (count % 1_000_000_007L);
    }
}
