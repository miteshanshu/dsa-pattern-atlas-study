package atlas.twopointers.adapters.triples;

import java.util.Arrays;

public final class Multiplicity923 {
    public int threeSumMulti(int[] arr, int target) {
        int[] a = arr.clone();
        Arrays.sort(a);
        long count = 0, mod = 1000000007L;
        for (int anchor = 0; anchor < a.length-2; anchor++) {
            int left = anchor+1, right = a.length-1;
            while (left < right) {
                int sum = a[anchor]+a[left]+a[right];
                if (sum < target) left++;
                else if (sum > target) right--;
                else if (a[left] == a[right]) {
                    long width = right-left+1L;
                    count = (count + width*(width-1)/2) % mod;
                    break;
                } else {
                    int lo = a[left], hi = a[right];
                    long lc = 0, rc = 0;
                    while (left <= right && a[left] == lo) { lc++; left++; }
                    while (left <= right && a[right] == hi) { rc++; right--; }
                    count = (count + lc*rc) % mod;
                }
            }
        }
        return (int) count;
    }
}
