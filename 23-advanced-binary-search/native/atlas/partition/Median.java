package atlas.partition;

/**
 * Median of two sorted arrays: the cut that splits both arrays into a lower half and an upper half
 * whose every lower element is at most every upper element.
 */
public final class Median {

    private Median() {
    }

    /** The median of two sorted arrays, as the average of the middle pair when the total is even. */
    public static double findMedianSortedArrays(int[] first, int[] second) {
        if (first.length > second.length) {
            return findMedianSortedArrays(second, first);
        }
        int shortLength = first.length;
        int longLength = second.length;
        int half = (shortLength + longLength + 1) / 2;
        int low = 0;
        int high = shortLength;
        while (low <= high) {
            int cutFirst = (low + high) / 2;
            int cutSecond = half - cutFirst;
            int leftFirst = cutFirst == 0 ? Integer.MIN_VALUE : first[cutFirst - 1];
            int rightFirst = cutFirst == shortLength ? Integer.MAX_VALUE : first[cutFirst];
            int leftSecond = cutSecond == 0 ? Integer.MIN_VALUE : second[cutSecond - 1];
            int rightSecond = cutSecond == longLength ? Integer.MAX_VALUE : second[cutSecond];
            if (leftFirst <= rightSecond && leftSecond <= rightFirst) {
                if (((shortLength + longLength) & 1) == 1) {
                    return Math.max(leftFirst, leftSecond);
                }
                return (Math.max(leftFirst, leftSecond) + Math.min(rightFirst, rightSecond)) / 2.0;
            }
            if (leftFirst > rightSecond) {
                high = cutFirst - 1;
            } else {
                low = cutFirst + 1;
            }
        }
        return Double.NaN;
    }
}
