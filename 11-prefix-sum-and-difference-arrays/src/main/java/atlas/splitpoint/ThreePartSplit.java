package atlas.splitpoint;

/** Standalone solution: two cuts where the prefix sum reaches a third and then two thirds of the total. */
public final class ThreePartSplit {
    public boolean canThreePartsEqualSum(int[] arr) {
        int total = 0;
        for (int x : arr) total += x;
        if (total % 3 != 0) return false;
        int third = total / 3;
        int run = 0;
        boolean firstCut = false;
        for (int i = 0; i < arr.length - 1; i++) {
            run += arr[i];
            if (!firstCut) {
                if (run == third) firstCut = true;
            } else if (run == 2 * third) {
                return true;
            }
        }
        return false;
    }
}
