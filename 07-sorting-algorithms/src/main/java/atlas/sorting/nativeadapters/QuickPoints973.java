package atlas.sorting.nativeadapters;

public class QuickPoints973 {
    public int[][] kClosest(int[][] points, int k) {
        java.util.Objects.requireNonNull(points, "points");
        if (k < 1 || k > points.length) throw new IllegalArgumentException("invalid count");
        // Own the outer array. Coordinates are read, never changed; result rows are cloned.
        int[][] work = points.clone();
        for (int[] point : work) {
            if (point == null || point.length != 2) throw new IllegalArgumentException("invalid point");
            if (point[0] < -10000 || point[0] > 10000 || point[1] < -10000 || point[1] > 10000)
                throw new IllegalArgumentException("coordinate outside problem domain");
        }
        int lo = 0, hi = work.length, target = k - 1;
        while (lo < hi && k < work.length) {
            long pivot = squared(work[java.util.concurrent.ThreadLocalRandom.current().nextInt(lo, hi)]);
            int lt = lo, i = lo, gt = hi;
            while (i < gt) {
                long score = squared(work[i]);
                if (score < pivot) swap(work, lt++, i++);
                else if (score > pivot) swap(work, i, --gt);
                else i++;
            }
            if (target < lt) hi = lt;
            else if (target >= gt) lo = gt;
            else break;
        }
        int[][] answer = new int[k][];
        for (int i = 0; i < k; i++) answer[i] = work[i].clone();
        return answer;
    }
    private static long squared(int[] p) { return (long) p[0] * p[0] + (long) p[1] * p[1]; }
    private static void swap(int[][] a, int i, int j) { int[] p = a[i]; a[i] = a[j]; a[j] = p; }
}
