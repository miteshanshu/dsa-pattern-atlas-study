package atlas.twopointers;

import static org.junit.jupiter.api.Assertions.*;
import atlas.twopointers.adapters.Colors75;
import atlas.twopointers.adapters.StablePivot2161;
import java.util.*;
import org.junit.jupiter.api.Test;

class ThreeClassPracticeTest {
    @Test void nativeColorsExamplesAndExhaustive() {
        var solution = new Colors75();
        int[] first = {2,0,2,1,1,0}; solution.sortColors(first);
        assertArrayEquals(new int[]{0,0,1,1,2,2}, first);
        int[] second = {2,0,1}; solution.sortColors(second);
        assertArrayEquals(new int[]{0,1,2}, second);
        for (int n = 1, count = 3; n <= 8; n++, count *= 3) for (int mask = 0; mask < count; mask++) {
            int[] a = new int[n]; int code = mask;
            for (int i = 0; i < n; i++, code /= 3) a[i] = code % 3;
            int[] expected = a.clone(); Arrays.sort(expected); solution.sortColors(a); assertArrayEquals(expected, a);
        }
    }
    @Test void stablePivotOfficialAndFullIntOracle() {
        var solution = new StablePivot2161();
        assertArrayEquals(new int[]{9,5,3,10,10,12,14}, solution.pivotArray(new int[]{9,12,5,10,14,3,10},10));
        assertArrayEquals(new int[]{-3,2,4,3}, solution.pivotArray(new int[]{-3,4,3,2},2));
        Random random = new Random(21612026);
        for (int t = 0; t < 10000; t++) {
            int[] a = random.ints(1+random.nextInt(80)).toArray();
            int pivot = t % 3 == 0 ? Integer.MIN_VALUE : t % 3 == 1 ? Integer.MAX_VALUE : a[random.nextInt(a.length)];
            int[] before = a.clone(); List<Integer> expected = new ArrayList<>();
            for (int kind = -1; kind <= 1; kind++) for (int value : before) if (Integer.compare(value,pivot)==kind) expected.add(value);
            int[] out = solution.pivotArray(a,pivot);
            assertNotSame(a,out); assertArrayEquals(before,a);
            assertArrayEquals(expected.stream().mapToInt(Integer::intValue).toArray(),out);
        }
    }
}
