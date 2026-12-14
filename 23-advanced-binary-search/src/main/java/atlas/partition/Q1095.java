package atlas.partition;

/** Find in Mountain Array: the slope of a mountain is one predicate that turns over once. */
public final class Q1095 {

    /** The array interface the judge supplies; this package defines it so the row can be tested. */
    public interface MountainArray {
        int get(int index);

        int length();
    }

    private Q1095() {
    }

    public static int findInMountainArray(int target, MountainArray mountain) {
        int peak = peakIndex(mountain);
        int found = search(target, mountain, 0, peak, true);
        if (found != -1) {
            return found;
        }
        return search(target, mountain, peak + 1, mountain.length() - 1, false);
    }

    /** The index of the single peak, found by walking the slope. */
    static int peakIndex(MountainArray mountain) {
        int low = 0;
        int high = mountain.length() - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (mountain.get(mid) < mountain.get(mid + 1)) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    /** A plain binary search over one side of the peak. */
    static int search(int target, MountainArray mountain, int low, int high, boolean rising) {
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int value = mountain.get(mid);
            if (value == target) {
                return mid;
            }
            if (rising ? value < target : value > target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}
