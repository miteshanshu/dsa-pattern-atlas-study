package atlas.sorting;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
class DigitRadixTest {
    private void check(int[] values) {
        int[] old = values.clone(), expected = values.clone(); Arrays.sort(expected);
        assertArrayEquals(expected, DigitRadix.sortedCopy(values));
        assertArrayEquals(expected, DigitRadixTemplates.sortedCopy(values));
        Integer[] order = new Integer[values.length]; for (int i = 0; i < order.length; i++) order[i] = i;
        Arrays.sort(order, Comparator.comparingInt((Integer i) -> values[i]).thenComparingInt(i -> i));
        int[] actual = DigitRadix.stableOrder(values);
        for (int i = 0; i < actual.length; i++) assertEquals(order[i].intValue(), actual[i]);
        assertArrayEquals(old, values);
    }
    @Test void exhaustiveSignedAndByteBoundaries() {
        int[] alphabet = {-256, -1, 0, 256};
        int total = 1;
        for (int length = 0; length <= 7; length++) {
            for (int code = 0; code < total; code++) {
                int[] values = new int[length]; int rest = code;
                for (int i = 0; i < length; i++) { values[i] = alphabet[rest % 4]; rest /= 4; }
                check(values);
            }
            total *= 4;
        }
        check(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE, -1, 0, 1, -256, 255, 256, -257});
    }
    @Test void randomFullWidthAndLargeInputs() {
        Random random = new Random(708);
        for (int t = 0; t < 3000; t++) {
            int[] a = new int[random.nextInt(100)]; for (int i = 0; i < a.length; i++) a[i] = random.nextInt(); check(a);
        }
        int[] large = new int[100003]; for (int i = 0; i < large.length; i++) large[i] = random.nextInt(); check(large);
    }
    @Test void everyTracePassMatchesIndependentMaskedOrder() {
        Random random = new Random(1708);
        for (int t = 0; t < 500; t++) {
            int[] a = new int[random.nextInt(65)]; for (int i = 0; i < a.length; i++) a[i] = random.nextInt();
            DigitRadix.Trace trace = DigitRadix.trace(a); assertEquals(4, trace.passes().size());
            for (DigitRadix.Pass pass : trace.passes()) {
                long mask = (1L << (pass.shift() + 8)) - 1;
                Integer[] expected = new Integer[a.length]; for (int i = 0; i < a.length; i++) expected[i] = i;
                Arrays.sort(expected, Comparator.comparingLong((Integer i) -> Integer.toUnsignedLong(a[i] ^ Integer.MIN_VALUE) & mask).thenComparingInt(i -> i));
                assertEquals(Arrays.asList(expected), pass.originalIndices());
                for (int i = 0; i < a.length; i++) assertEquals(a[expected[i]], pass.values().get(i).intValue());
            }
        }
    }
    @Test void ownershipRejectionAndExactDemo() {
        assertThrows(NullPointerException.class, () -> DigitRadix.stableOrder(null));
        assertThrows(NullPointerException.class, () -> DigitRadix.trace(null));
        assertThrows(IllegalArgumentException.class, () -> DigitRadix.trace(new int[65]));
        int[] keys = {256,-1,0,-256,256,Integer.MIN_VALUE,Integer.MAX_VALUE};
        DigitRadix.Trace trace = DigitRadix.trace(keys);
        assertEquals(List.of(5,3,1,2,0,4,6), trace.resultIndices()); keys[0] = 9;
        assertEquals(256, trace.passes().get(0).values().get(0).intValue());
        assertThrows(UnsupportedOperationException.class, () -> trace.resultIndices().set(0, 1));
        assertThrows(UnsupportedOperationException.class, () -> trace.passes().clear());
        assertThrows(UnsupportedOperationException.class, () -> trace.passes().get(0).values().clear());
        List<Integer> source = new ArrayList<>(List.of(1));
        DigitRadix.Pass pass = new DigitRadix.Pass(0, source, source); source.set(0, 5); assertEquals(List.of(1), pass.values());
        int[] order = DigitRadix.stableOrder(new int[]{2,1}); order[0] = 0;
        assertArrayEquals(new int[]{1,0}, DigitRadix.stableOrder(new int[]{2,1}));
    }
    @Test void decimalAlternativeBoundsAndOverflow() {
        Random random = new Random(2708);
        for (int t = 0; t < 2000; t++) {
            int[] a = new int[random.nextInt(100)]; for (int i = 0; i < a.length; i++) a[i] = random.nextInt(Integer.MAX_VALUE);
            int[] expected = a.clone(); Arrays.sort(expected); assertArrayEquals(expected, DigitRadix.decimalCopy(a));
        }
        assertArrayEquals(new int[]{0,0,Integer.MAX_VALUE}, DigitRadix.decimalCopy(new int[]{Integer.MAX_VALUE,0,0}));
        assertArrayEquals(new int[0], DigitRadix.decimalCopy(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> DigitRadix.decimalCopy(new int[]{1,-1}));
        assertThrows(NullPointerException.class, () -> DigitRadix.decimalCopy(null));
    }
}
