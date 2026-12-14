package atlas.atclear;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ClearPracticeTest {

    /** The two singles found by counting every value, used as the check on 260. */
    private static int[] slowSingles(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : nums) {
            counts.merge(value, 1, Integer::sum);
        }
        List<Integer> singles = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 1) {
                singles.add(entry.getKey());
            }
        }
        int first = singles.get(0);
        int second = singles.get(1);
        return first <= second ? new int[] {first, second} : new int[] {second, first};
    }

    /** The single found by counting every value, used as the check on 137. */
    private static int slowSingle(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : nums) {
            counts.merge(value, 1, Integer::sum);
        }
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        throw new IllegalStateException("no single value");
    }

    @Test
    @DisplayName("260 answers its first official example and both of its small ones")
    void singlesOfficial() {
        assertArrayEquals(new int[] {3, 5}, Q260.singleNumber(new int[] {1, 2, 1, 3, 2, 5}));
        assertArrayEquals(new int[] {-1, 0}, Q260.singleNumber(new int[] {-1, 0}));
        assertArrayEquals(new int[] {0, 1}, Q260.singleNumber(new int[] {0, 1}));
    }

    @Test
    @DisplayName("260 refuses a short list, a missing list and two equal singles")
    void singlesRefusals() {
        assertThrows(IllegalArgumentException.class, () -> Q260.singleNumber(null));
        assertThrows(IllegalArgumentException.class, () -> Q260.singleNumber(new int[] {1}));
        assertThrows(IllegalArgumentException.class, () -> Q260.singleNumber(new int[] {1, 1, 2, 2}));
    }

    @Test
    @DisplayName("260 agrees with a counted answer on five hundred random lists")
    void singlesRandom() {
        Random random = new Random(260);
        for (int trial = 0; trial < 500; trial++) {
            int pairs = 1 + random.nextInt(6);
            List<Integer> values = new ArrayList<>();
            for (int i = 0; i < pairs; i++) {
                int value = random.nextInt(50) - 25;
                values.add(value);
                values.add(value);
            }
            int first = random.nextInt(50) + 100;
            int second = random.nextInt(50) + 200;
            values.add(first);
            values.add(second);
            int[] nums = values.stream().mapToInt(Integer::intValue).toArray();
            assertArrayEquals(slowSingles(nums), Q260.singleNumber(nums), "trial " + trial);
        }
    }

    @Test
    @DisplayName("137 answers both of its official examples")
    void singleOfficial() {
        assertEquals(3, Q137.singleNumber(new int[] {2, 2, 3, 2}));
        assertEquals(99, Q137.singleNumber(new int[] {0, 1, 0, 1, 0, 1, 99}));
    }

    @Test
    @DisplayName("137 answers a single number and a negative one")
    void singleEdges() {
        assertEquals(5, Q137.singleNumber(new int[] {5}));
        assertEquals(-3, Q137.singleNumber(new int[] {-3, 7, 7, 7}));
        assertEquals(1, Q137.singleNumber(new int[] {1, 0, 0, 0}));
    }

    @Test
    @DisplayName("137 agrees with a counted answer on five hundred random lists")
    void singleRandom() {
        Random random = new Random(137);
        for (int trial = 0; trial < 500; trial++) {
            int triples = 1 + random.nextInt(6);
            List<Integer> values = new ArrayList<>();
            for (int i = 0; i < triples; i++) {
                int value = random.nextInt(60) - 30;
                values.add(value);
                values.add(value);
                values.add(value);
            }
            values.add(random.nextInt(1000) + 500);
            int[] nums = values.stream().mapToInt(Integer::intValue).toArray();
            assertEquals(slowSingle(nums), Q137.singleNumber(nums), "trial " + trial);
        }
    }

    @Test
    @DisplayName("137 refuses a missing list and an empty one")
    void singleRefusals() {
        assertThrows(IllegalArgumentException.class, () -> Q137.singleNumber(null));
        assertThrows(IllegalArgumentException.class, () -> Q137.singleNumber(new int[0]));
    }
}
