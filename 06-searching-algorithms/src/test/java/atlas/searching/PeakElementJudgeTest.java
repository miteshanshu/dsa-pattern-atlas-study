package atlas.searching;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PeakElementJudgeTest {
    @Test void allFiveOfficialExamples() {
        assertEquals(2, PeakElementJudge.findPeakElement(new int[]{1,2,3,1}));
        assertEquals(5, PeakElementJudge.findPeakElement(new int[]{1,2,1,3,5,6,4}));
        assertEquals(1, PeakElementJudge.peakIndexInMountainArray(new int[]{0,1,0}));
        assertEquals(1, PeakElementJudge.peakIndexInMountainArray(new int[]{0,2,1,0}));
        assertEquals(1, PeakElementJudge.peakIndexInMountainArray(new int[]{0,10,5,2}));
    }
    @Test void everySmallMountainAndLargeBoundaryShape() {
        for (int n = 3; n <= 400; n++) for (int peak = 1; peak < n - 1; peak++) {
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = i <= peak ? i : 2 * peak - i + n;
            // Build both slopes below a shared high apex without an accidental second rise.
            a[peak] = 2 * n;
            for (int i = peak + 1; i < n; i++) a[i] = 2 * n - (i - peak);
            assertEquals(peak, PeakElementJudge.peakIndexInMountainArray(a));
        }
        for (int peak : new int[]{1, 50000, 99998}) {
            int[] a = new int[100000];
            for (int i = 0; i < a.length; i++) a[i] = 1000000 - Math.abs(i - peak);
            assertEquals(peak, PeakElementJudge.peakIndexInMountainArray(a));
        }
    }
    @Test void official162SizesAndFullIntValues() {
        Random random = new Random(162L);
        for (int n = 1; n <= 1000; n++) {
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                do { a[i] = random.nextInt(); } while (i > 0 && a[i] == a[i - 1]);
            }
            assertTrue(PeakElement.isStrictPeak(a, PeakElementJudge.findPeakElement(a)));
        }
        assertEquals(0, PeakElementJudge.findPeakElement(new int[]{Integer.MIN_VALUE}));
    }
    @Test void rejectsWrongDomainsWithoutMutating() {
        assertThrows(NullPointerException.class, () -> PeakElementJudge.findPeakElement(null));
        assertThrows(NullPointerException.class, () -> PeakElementJudge.peakIndexInMountainArray(null));
        for (int[] a : new int[][]{{}, new int[1001], {1,1}, {1,2,2,1}}) {
            int[] before = a.clone();
            assertThrows(IllegalArgumentException.class, () -> PeakElementJudge.findPeakElement(a));
            assertArrayEquals(before, a);
        }
        for (int[] a : new int[][]{{}, {1}, {1,2}, {1,2,3}, {3,2,1}, {1,1,1},
                {0,2,2,0}, {0,2,1,3,0}, {-1,2,0}, {0,1000001,0}, new int[100001]}) {
            int[] before = a.clone();
            assertThrows(IllegalArgumentException.class, () -> PeakElementJudge.peakIndexInMountainArray(a));
            assertArrayEquals(before, a);
        }
    }
}
