package atlas.twopointers;

import atlas.twopointers.adapters.p2006.CountDifference2006;
import atlas.twopointers.adapters.p532.UniqueDifference532;
import atlas.twopointers.adapters.p719.PairDistance719;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class PairDifferencePracticeTest {
    @Test void ordinaryAdaptersAgainstIndependentPairs() {
        Random random = new Random(2006532);
        for (int round = 0; round < 2000; round++) {
            int[] a = new int[1 + random.nextInt(18)];
            for (int i = 0; i < a.length; i++) a[i] = 1 + random.nextInt(100);
            int k = 1 + random.nextInt(99), count = 0;
            var unique = new HashSet<String>();
            for (int i = 0; i < a.length; i++) for (int j = i + 1; j < a.length; j++) {
                if (Math.abs(a[i] - a[j]) == k) { count++; unique.add(Math.min(a[i], a[j]) + "," + Math.max(a[i], a[j])); }
            }
            int[] before = a.clone();
            assertEquals(count, new CountDifference2006().countKDifference(a, k));
            assertEquals(unique.size(), new UniqueDifference532().findPairs(a, k));
            assertArrayEquals(before, a);
        }
        assertEquals(1, new UniqueDifference532().findPairs(new int[]{1, 1, 1}, 0));
        assertEquals(0, new UniqueDifference532().findPairs(new int[]{1}, 0));
        assertEquals(2, new UniqueDifference532().findPairs(new int[]{3, 1, 4, 1, 5}, 2));
        assertEquals(4, new CountDifference2006().countKDifference(new int[]{1, 2, 2, 1}, 1));
    }

    @Test void rankAdapterUsesIndexMultiplicity() {
        Random random = new Random(719);
        for (int round = 0; round < 300; round++) {
            int[] a = new int[2 + random.nextInt(10)];
            for (int i = 0; i < a.length; i++) a[i] = random.nextInt(1000001);
            var gaps = new ArrayList<Integer>();
            for (int i = 0; i < a.length; i++) for (int j = i + 1; j < a.length; j++) gaps.add(Math.abs(a[i] - a[j]));
            gaps.sort(Integer::compare);
            int[] before = a.clone();
            for (int k = 1; k <= gaps.size(); k++) assertEquals(gaps.get(k - 1).intValue(), new PairDistance719().smallestDistancePair(a, k));
            assertArrayEquals(before, a);
        }
        assertEquals(0, new PairDistance719().smallestDistancePair(new int[]{1, 1, 1}, 2));
        int[] boundary = new int[10000];
        boundary[9999] = 1000000;
        assertEquals(1000000, new PairDistance719().smallestDistancePair(boundary, 49995000));
    }
}
