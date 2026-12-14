public final class ThreeWayRange {
    private ThreeWayRange() {}
    /** Trusted non-null input and valid [from,to). Returns the half-open equal interval. */
    public static int[] partition(int[] values, int from, int to, int pivot) {
        int low = from, mid = from, high = to - 1;
        while (mid <= high) {
            int order = Integer.compare(values[mid], pivot);
            if (order < 0) {
                int saved = values[low]; values[low++] = values[mid]; values[mid++] = saved;
            } else if (order > 0) {
                int saved = values[mid]; values[mid] = values[high]; values[high--] = saved;
            } else mid++;
        }
        return new int[] {low, high + 1};
    }
}
