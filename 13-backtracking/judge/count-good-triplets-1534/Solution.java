/** Exact judge adapter: three increasing indices are chosen by the include or exclude recursion with a start position and a fixed size of three, and a full choice is counted when the three gaps fit. */
class Solution {
    public int countGoodTriplets(int[] arr, int a, int b, int c) {
        return (int) choose(arr, 0, new int[3], 0, a, b, c);
    }

    private long choose(int[] arr, int start, int[] picked, int used, int a, int b, int c) {
        if (used == 3) {
            return Math.abs(picked[0] - picked[1]) <= a && Math.abs(picked[1] - picked[2]) <= b
                && Math.abs(picked[0] - picked[2]) <= c ? 1 : 0;
        }
        long total = 0;
        for (int i = start; i <= arr.length - (3 - used); i++) {
            picked[used] = arr[i];
            total += choose(arr, i + 1, picked, used + 1, a, b, c);
        }
        return total;
    }
}
