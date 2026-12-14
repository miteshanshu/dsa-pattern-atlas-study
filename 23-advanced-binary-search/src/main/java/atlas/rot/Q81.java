package atlas.rot;

/** 81. Search in Rotated Sorted Array II: whether the target is present when the array is rotated and may repeat. */
public final class Q81 {

    private Q81() {
    }

    /** The row's own search under the judge's signature. */
    public static boolean search(int[] nums, int target) {
        return RotatedSearch.contains(nums, target);
    }
}
