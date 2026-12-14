import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution {
    public int[] numsSameConsecDiff(int n, int k) {
        List<Integer> found = new ArrayList<>();
        for (int first = 1; first <= 9; first++) {
            extend(found, first, n - 1, k);
        }
        Collections.sort(found);
        int[] out = new int[found.size()];
        for (int index = 0; index < out.length; index++) {
            out[index] = found.get(index);
        }
        return out;
    }

    private void extend(List<Integer> found, long value, int left, int k) {
        if (left == 0) {
            found.add((int) value);
            return;
        }
        int last = (int) (value % 10);
        if (last + k <= 9) {
            extend(found, value * 10 + last + k, left - 1, k);
        }
        if (last - k >= 0 && k != 0) {
            extend(found, value * 10 + last - k, left - 1, k);
        }
    }
}
