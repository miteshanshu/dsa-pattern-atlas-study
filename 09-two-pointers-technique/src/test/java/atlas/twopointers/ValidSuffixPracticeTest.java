package atlas.twopointers;

import static org.junit.jupiter.api.Assertions.*;
import atlas.twopointers.adapters.p713.PositiveProduct713;
import atlas.twopointers.adapters.p2302.PositiveScore2302;
import java.math.BigInteger;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ValidSuffixPracticeTest {
    @Test void currentOfficialExamples() {
        assertEquals(8, new PositiveProduct713().numSubarrayProductLessThanK(new int[] {10, 5, 2, 6}, 100));
        assertEquals(0, new PositiveProduct713().numSubarrayProductLessThanK(new int[] {1, 2, 3}, 0));
        assertEquals(6, new PositiveScore2302().countSubarrays(new int[] {2, 1, 4, 3, 5}, 10));
        assertEquals(5, new PositiveScore2302().countSubarrays(new int[] {1, 1, 1}, 5));
    }

    @Test void nativeAdaptersAgainstIndependentEnumeration() {
        Random random = new Random(2302713);
        for (int t = 0; t < 3000; t++) {
            int[] a = new int[1 + random.nextInt(16)];
            for (int i = 0; i < a.length; i++) a[i] = 1 + random.nextInt(1000);
            int k = random.nextInt(1000001); long scoreK = 1 + random.nextInt(1000000);
            long products = 0, scores = 0;
            for (int l = 0; l < a.length; l++) {
                BigInteger product = BigInteger.ONE; long sum = 0;
                for (int r = l; r < a.length; r++) {
                    product = product.multiply(BigInteger.valueOf(a[r])); sum += a[r];
                    if (product.compareTo(BigInteger.valueOf(k)) < 0) products++;
                    if (sum * (r - l + 1L) < scoreK) scores++;
                }
            }
            int[] before = a.clone();
            assertEquals(products, new PositiveProduct713().numSubarrayProductLessThanK(a, k));
            assertEquals(scores, new PositiveScore2302().countSubarrays(a, scoreK));
            assertArrayEquals(before, a);
        }
    }
}
