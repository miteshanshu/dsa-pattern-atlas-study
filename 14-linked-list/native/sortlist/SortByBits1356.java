package atlas.sortlist;

import java.util.Arrays;

/** LeetCode 1356. Sort Integers by The Number of 1 Bits. */
public final class SortByBits1356 {
    public int[] sortByBits(int[] arr) {
        Integer[] boxed = new Integer[arr.length];
        for (int i = 0; i < arr.length; i++) {
            boxed[i] = arr[i];
        }
        Arrays.sort(boxed, (a, b) -> {
            int byBits = Integer.bitCount(a) - Integer.bitCount(b);
            return byBits != 0 ? byBits : a - b;
        });
        int[] answer = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            answer[i] = boxed[i];
        }
        return answer;
    }
}
