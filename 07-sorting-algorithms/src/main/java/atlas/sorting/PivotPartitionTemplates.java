package atlas.sorting;

import java.util.Objects;

/** Small contracts used by the partition and divide-and-conquer guides. */
public final class PivotPartitionTemplates {
    private PivotPartitionTemplates() { }
    public record Band(int lessEnd, int greaterStart) { }
    /** Returns a nonempty equal band for a pivot taken from a nonempty input range. */
    public static Band partition(int[] a, int lo, int hi, int pivotIndex) {
        Objects.requireNonNull(a);
        if (lo < 0 || lo >= hi || hi > a.length || pivotIndex < lo || pivotIndex >= hi)
            throw new IllegalArgumentException("invalid range or pivot");
        int pivot = a[pivotIndex], lt = lo, scan = lo, gt = hi;
        while (scan < gt) {
            if (a[scan] < pivot) swap(a, lt++, scan++);
            else if (a[scan] > pivot) swap(a, scan, --gt);
            else scan++;
        }
        return new Band(lt, gt);
    }
    public static void sort(int[] a) {
        Objects.requireNonNull(a);
        divide(a, 0, a.length);
    }
    private static void divide(int[] a, int lo, int hi) {
        while (hi - lo > 1) {
            Band b = partition(a, lo, hi, lo + (hi - lo) / 2);
            if (b.lessEnd() - lo < hi - b.greaterStart()) {
                divide(a, lo, b.lessEnd()); lo = b.greaterStart();
            } else {
                divide(a, b.greaterStart(), hi); hi = b.lessEnd();
            }
        }
    }
    private static void swap(int[] a, int i, int j) {
        int value = a[i]; a[i] = a[j]; a[j] = value;
    }
}
