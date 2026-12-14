package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The two practice readings of the sixth row. */
class HeapSortPracticeTest {

    @Test
    void theRarestValueComesFirst() {
        assertArrayEquals(new int[] {3, 1, 1, 2, 2, 2}, Q1636.frequencySort(new int[] {1, 1, 2, 2, 2, 3}));
    }

    @Test
    void equalCountsPutTheLargerValueFirst() {
        assertArrayEquals(new int[] {1, 3, 3, 2, 2}, Q1636.frequencySort(new int[] {2, 3, 1, 3, 2}));
    }

    @Test
    void negativeValuesSortByCountToo() {
        assertArrayEquals(new int[] {5, -1, 4, 4, -6, -6, 1, 1, 1},
                Q1636.frequencySort(new int[] {-1, 1, -6, 4, 5, -6, 1, 4, 1}));
    }

    @Test
    void everyCountIsKeptOnRandomInput() {
        Random random = new Random(1636);
        for (int trial = 0; trial < 200; trial++) {
            int[] nums = new int[1 + random.nextInt(30)];
            for (int i = 0; i < nums.length; i++) {
                nums[i] = random.nextInt(21) - 10;
            }
            int[] got = Q1636.frequencySort(nums);
            int[] expected = nums.clone();
            int[] counts = new int[21];
            for (int value : expected) {
                counts[value + 10]++;
            }
            Integer[] boxed = Arrays.stream(expected).boxed().toArray(Integer[]::new);
            Arrays.sort(boxed, (x, y) -> counts[x + 10] != counts[y + 10]
                    ? counts[x + 10] - counts[y + 10] : y - x);
            assertArrayEquals(Arrays.stream(boxed).mapToInt(Integer::intValue).toArray(), got);
        }
    }

    @Test
    void theMostFrequentWordComesFirst() {
        assertEquals(List.of("i", "love"),
                Q692.topKFrequent(new String[] {"i", "love", "leetcode", "i", "love", "coding"}, 2));
    }

    @Test
    void theFourMostFrequentWordsInOrder() {
        assertEquals(List.of("the", "is", "sunny", "day"), Q692.topKFrequent(
                new String[] {"the", "day", "is", "sunny", "the", "the", "the", "sunny", "is", "is"}, 4));
    }

    @Test
    void tiesGoToTheAlphabeticallySmallerWord() {
        assertEquals(List.of("a", "b"), Q692.topKFrequent(new String[] {"b", "a"}, 2));
        assertEquals(List.of("c", "a"), Q692.topKFrequent(new String[] {"a", "b", "c", "c"}, 2));
        assertEquals(List.of("c"), Q692.topKFrequent(new String[] {"a", "b", "c", "c"}, 1));
    }
}
