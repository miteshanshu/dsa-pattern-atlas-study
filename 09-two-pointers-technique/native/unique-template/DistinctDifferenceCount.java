import java.util.Arrays;

public final class DistinctDifferenceCount {
    private DistinctDifferenceCount() { }

    public static int count(int[] values, long distance) {
        if (values == null) throw new NullPointerException("values");
        if (distance < 0) throw new IllegalArgumentException("negative distance");
        int[] a = values.clone();
        Arrays.sort(a);
        int left = 0, right = 1, count = 0;
        while (right < a.length) {
            if (right <= left) {
                right = left + 1;
                continue;
            }
            long gap = (long) a[right] - a[left];
            if (gap < distance) right++;
            else {
                if (gap == distance) count++;
                int old = a[left];
                while (left < a.length && a[left] == old) left++;
            }
        }
        return count;
    }
}
