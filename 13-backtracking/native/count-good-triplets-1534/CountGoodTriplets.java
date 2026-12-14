import java.util.ArrayList;
import java.util.List;

/** Problem 1534: the number of triplets of three increasing indices whose values are close enough. The three indices are chosen by the include or exclude recursion with a start position and a fixed size of three. */
public final class CountGoodTriplets {
    private CountGoodTriplets() { }

    public static long count(int[] arr, int a, int b, int c) {
        if (arr == null || arr.length < 3) throw new IllegalArgumentException("need at least 3 items");
        return choose(arr, 0, new ArrayList<>(), a, b, c);
    }

    private static long choose(int[] arr, int start, List<Integer> picked, int a, int b, int c) {
        if (picked.size() == 3) {
            return Math.abs(picked.get(0) - picked.get(1)) <= a && Math.abs(picked.get(1) - picked.get(2)) <= b
                && Math.abs(picked.get(0) - picked.get(2)) <= c ? 1 : 0;
        }
        long total = 0;
        for (int i = start; i <= arr.length - (3 - picked.size()); i++) {
            picked.add(arr[i]);
            total += choose(arr, i + 1, picked, a, b, c);
            picked.remove(picked.size() - 1);
        }
        return total;
    }
}
