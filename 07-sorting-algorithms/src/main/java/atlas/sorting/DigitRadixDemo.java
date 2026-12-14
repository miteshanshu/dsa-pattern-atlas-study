package atlas.sorting;
import java.util.Arrays;
public final class DigitRadixDemo {
    private DigitRadixDemo() { }
    public static void main(String[] args) {
        int[] keys = {256, -1, 0, -256, 256, Integer.MIN_VALUE, Integer.MAX_VALUE};
        System.out.println("Input: " + Arrays.toString(keys));
        for (DigitRadix.Pass pass : DigitRadix.trace(keys).passes()) {
            System.out.println("Shift " + pass.shift() + ": " + pass.originalIndices() + " values " + pass.values());
        }
        System.out.println("Sorted: " + Arrays.toString(DigitRadix.sortedCopy(keys)));
        System.out.println("Decimal: " + Arrays.toString(DigitRadix.decimalCopy(new int[]{21, 12, 11, 22})));
    }
}
