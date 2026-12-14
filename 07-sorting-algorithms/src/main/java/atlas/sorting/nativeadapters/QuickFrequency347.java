package atlas.sorting.nativeadapters;

public class QuickFrequency347 {
    public int[] topKFrequent(int[] nums, int k) {
        java.util.Objects.requireNonNull(nums, "nums");
        java.util.Map<Integer, Integer> counts = new java.util.HashMap<>();
        for (int value : nums) counts.merge(value, 1, Integer::sum);
        if (k < 1 || k > counts.size()) throw new IllegalArgumentException("invalid count");
        int[][] entries = new int[counts.size()][2];
        int out = 0;
        for (java.util.Map.Entry<Integer, Integer> e : counts.entrySet()) {
            entries[out++] = new int[]{e.getKey(), e.getValue()};
        }
        int target = entries.length - k, lo = 0, hi = entries.length;
        while (lo < hi && k < entries.length) {
            int pivot = entries[java.util.concurrent.ThreadLocalRandom.current().nextInt(lo, hi)][1];
            int lt = lo, i = lo, gt = hi;
            while (i < gt) {
                if (entries[i][1] < pivot) swap(entries, lt++, i++);
                else if (entries[i][1] > pivot) swap(entries, i, --gt);
                else i++;
            }
            if (target < lt) hi = lt;
            else if (target >= gt) lo = gt;
            else break;
        }
        int[] answer = new int[k];
        for (int i = 0; i < k; i++) answer[i] = entries[target + i][0];
        return answer;
    }
    private static void swap(int[][] a, int i, int j) { int[] e = a[i]; a[i] = a[j]; a[j] = e; }
}
