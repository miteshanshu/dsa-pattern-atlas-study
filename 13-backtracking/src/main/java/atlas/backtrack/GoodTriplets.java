package atlas.backtrack;

/** Problem 1534: the number of triplets of three increasing indices whose values are close enough. The three indices are chosen by the include or exclude recursion with a start position and a fixed size of three. */
public final class GoodTriplets {
    private GoodTriplets() { }

    /** The most items accepted by the official constraints. */
    public static final int LIMIT = 100;

    public static long count(int[] arr, int a, int b, int c) {
        if (arr == null || arr.length < 3 || arr.length > LIMIT) throw new IllegalArgumentException("need 3 to 100 items");
        if (a < 0 || b < 0 || c < 0 || a > 1000 || b > 1000 || c > 1000) throw new IllegalArgumentException("a gap outside 0 to 1000");
        return choose(arr, 0, new int[3], 0, a, b, c);
    }

    private static long choose(int[] arr, int start, int[] picked, int used, int a, int b, int c) {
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
