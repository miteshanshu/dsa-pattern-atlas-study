import java.util.ArrayList;
import java.util.List;

/** LeetCode 728 Self Dividing Numbers, standalone: the numbers in a range that each of their digits divides. */
public final class SelfDivide {
    /** The largest right end the walk accepts. */
    public static final int MAX_RIGHT = 10_000;

    private SelfDivide() { }

    /** Every self dividing number between left and right, both ends included. */
    public static List<Integer> selfDividingNumbers(int left, int right) {
        if (left < 1 || right < left || right > MAX_RIGHT) {
            throw new IllegalArgumentException("the range must satisfy 1 <= left <= right <= " + MAX_RIGHT);
        }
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
}
