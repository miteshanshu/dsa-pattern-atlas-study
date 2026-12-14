package atlas.rot;

/** Demo for Atlas 23.18: the row's own search and both practice problems. */
public final class RotatedDemo {

    private RotatedDemo() {
    }

    public static void main(String[] args) {
        int[] rotated = {4, 5, 6, 7, 0, 1, 2};
        System.out.println("contains zero in the rotation: " + RotatedSearch.contains(rotated, 0));
        System.out.println("contains three in the rotation: " + RotatedSearch.contains(rotated, 3));
        int[] duplicated = {1, 3, 1, 1, 1};
        System.out.println("contains three among the repeats: " + RotatedSearch.contains(duplicated, 3));
        int[] sorted = {5, 7, 7, 8, 8, 10};
        int[] range = Q34.searchRange(sorted, 8);
        System.out.println("q34 first: " + range[0] + " to " + range[1]);
        int[] missing = Q34.searchRange(sorted, 6);
        System.out.println("q34 second: " + missing[0] + " to " + missing[1]);
        System.out.println("q540 first: " + Q540.singleNonDuplicate(new int[] {1, 1, 2, 3, 3, 4, 4, 8, 8}));
        System.out.println("q540 second: " + Q540.singleNonDuplicate(new int[] {3, 3, 7, 7, 10, 11, 11}));
    }
}
