import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Numbers With Same Consecutive Differences (LeetCode 967), standalone: extend the digits. */
public final class ConsecutiveNumbers {
    public static int[] numsSameConsecDiff(int n, int k) {
        List<Integer> found = new ArrayList<>();
        for (int first = 1; first <= 9; first++) extend(found, first, n - 1, k);
        Collections.sort(found);
        int[] out = new int[found.size()];
        for (int index = 0; index < out.length; index++) out[index] = found.get(index);
        return out;
    }

    private static void extend(List<Integer> found, long value, int left, int k) {
        if (left == 0) { found.add((int) value); return; }
        int last = (int) (value % 10);
        if (last + k <= 9) extend(found, value * 10 + last + k, left - 1, k);
        if (last - k >= 0 && k != 0) extend(found, value * 10 + last - k, left - 1, k);
    }

    public static void main(String[] args) {
        System.out.println("n=3 k=7 -> " + java.util.Arrays.toString(numsSameConsecDiff(3, 7)));
        System.out.println("n=2 k=1 -> " + numsSameConsecDiff(2, 1).length + " numbers");
    }
}
