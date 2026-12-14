import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TreeSet;

/** Exact judge adapter for LeetCode 728. */
class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> out = new ArrayList<>();
        for (int value = left; value <= right; value++) {
            int rest = value;
            boolean ok = true;
            while (rest > 0) {
                int digit = rest % 10;
                if (digit == 0 || value % digit != 0) {
                    ok = false;
                    break;
                }
                rest /= 10;
            }
            if (ok) {
                out.add(value);
            }
        }
        return out;
    }

    public static void main(String[] args) {
        System.out.println(new Solution().selfDividingNumbers(1, 22));
    }
}
