package atlas.sorting;
import java.util.Arrays;
import java.util.Objects;
/** Minimal signed-int variant, without trace or occurrence-index output. */
public final class DigitRadixTemplates {
    private DigitRadixTemplates() { }
    public static int[] sortedCopy(int[] input) {
        Objects.requireNonNull(input, "input");
        int[] values = input.clone(), output = new int[input.length], cursor = new int[256];
        for (int shift = 0; shift < 32; shift += 8) {
            Arrays.fill(cursor, 0);
            for (int value : values) cursor[((value ^ Integer.MIN_VALUE) >>> shift) & 255]++;
            int start = 0;
            for (int d = 0; d < 256; d++) { int count = cursor[d]; cursor[d] = start; start += count; }
            for (int value : values) output[cursor[((value ^ Integer.MIN_VALUE) >>> shift) & 255]++] = value;
            int[] swap = values; values = output; output = swap;
        }
        return values;
    }
}
