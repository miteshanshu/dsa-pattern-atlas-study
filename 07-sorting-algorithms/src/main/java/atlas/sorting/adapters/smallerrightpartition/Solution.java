package atlas.sorting.adapters.smallerrightpartition;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Solution {
    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        int[] order = new int[n], buffer = new int[n], counts = new int[n];
        for (int i = 0; i < n; i++) order[i] = i;
        split(nums, order, buffer, counts, 0, n, new Random(315));
        List<Integer> result = new ArrayList<>(n);
        for (int count : counts) result.add(count);
        return result;
    }
    private void split(int[] a, int[] order, int[] buffer, int[] counts,
                       int lo, int hi, Random random) {
        while (hi - lo > 1) {
            int pivot = a[order[lo + random.nextInt(hi - lo)]];
            int less = 0, equal = 0, lessToRight = 0, equalToRight = 0;
            for (int k = hi - 1; k >= lo; k--) {
                int index = order[k];
                if (a[index] < pivot) { less++; lessToRight++; }
                else if (a[index] == pivot) {
                    counts[index] += lessToRight; equal++; equalToRight++;
                } else counts[index] += lessToRight + equalToRight;
            }
            int left = lo, middle = lo + less, right = middle + equal;
            // Stable scatter keeps the original-index order inside each child.
            for (int k = lo; k < hi; k++) {
                int index = order[k];
                if (a[index] < pivot) buffer[left++] = index;
                else if (a[index] == pivot) buffer[middle++] = index;
                else buffer[right++] = index;
            }
            System.arraycopy(buffer, lo, order, lo, hi - lo);
            int equalStart = lo + less, greaterStart = equalStart + equal;
            if (less < hi - greaterStart) {
                split(a, order, buffer, counts, lo, equalStart, random);
                lo = greaterStart;
            } else {
                split(a, order, buffer, counts, greaterStart, hi, random);
                hi = equalStart;
            }
        }
    }
}
