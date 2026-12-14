package atlas.reorder;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ReorderPracticeTest {
    @Test
    @DisplayName("1470 example one interleaves both halves")
    void shuffleOne() {
        assertArrayEquals(new int[] {2, 3, 5, 4, 1, 7}, new Shuffle1470().shuffle(new int[] {2, 5, 1, 3, 4, 7}, 3));
    }

    @Test
    @DisplayName("1470 example two keeps the pair order of both halves")
    void shuffleTwo() {
        assertArrayEquals(new int[] {1, 4, 2, 3, 3, 2, 4, 1}, new Shuffle1470().shuffle(new int[] {1, 2, 3, 4, 4, 3, 2, 1}, 4));
    }

    @Test
    @DisplayName("1470 example three interleaves two short halves")
    void shuffleThree() {
        assertArrayEquals(new int[] {1, 2, 1, 2}, new Shuffle1470().shuffle(new int[] {1, 1, 2, 2}, 2));
    }

    @Test
    @DisplayName("1470 with one element in each half swaps the two values")
    void shuffleShortest() {
        assertArrayEquals(new int[] {1, 2}, new Shuffle1470().shuffle(new int[] {1, 2}, 1));
    }

    @Test
    @DisplayName("1470 agrees with taking one element from each half on two hundred random arrays")
    void shuffleAgreement() {
        Random random = new Random(1470);
        for (int round = 0; round < 200; round++) {
            int n = 1 + random.nextInt(8);
            int[] nums = new int[2 * n];
            for (int i = 0; i < nums.length; i++) {
                nums[i] = random.nextInt(20);
            }
            int[] want = new int[2 * n];
            for (int i = 0; i < n; i++) {
                want[2 * i] = nums[i];
                want[2 * i + 1] = nums[i + n];
            }
            assertArrayEquals(want, new Shuffle1470().shuffle(nums, n));
        }
    }

    @Test
    @DisplayName("557 example one reverses every word and keeps the order")
    void wordsOne() {
        assertEquals("s'teL ekat edoCteeL tsetnoc", new ReverseWords557().reverseWords("Let's take LeetCode contest"));
    }

    @Test
    @DisplayName("557 example two reverses two short words")
    void wordsTwo() {
        assertEquals("rM gniD", new ReverseWords557().reverseWords("Mr Ding"));
    }

    @Test
    @DisplayName("557 with a single word reverses that word")
    void wordsSingle() {
        assertEquals("a", new ReverseWords557().reverseWords("a"));
        assertEquals("olleh", new ReverseWords557().reverseWords("hello"));
    }

    @Test
    @DisplayName("557 keeps every word in place and only turns its letters round")
    void wordsShape() {
        assertEquals("a bc def", new ReverseWords557().reverseWords("a cb fed"));
    }

    @Test
    @DisplayName("557 agrees with reversing each word separately on two hundred random sentences")
    void wordsAgreement() {
        Random random = new Random(557);
        for (int round = 0; round < 200; round++) {
            int words = 1 + random.nextInt(4);
            StringBuilder text = new StringBuilder();
            for (int w = 0; w < words; w++) {
                if (w > 0) {
                    text.append(' ');
                }
                int length = 1 + random.nextInt(5);
                for (int i = 0; i < length; i++) {
                    text.append((char) ('a' + random.nextInt(6)));
                }
            }
            assertEquals(reference(text.toString()), new ReverseWords557().reverseWords(text.toString()));
        }
    }

    private static String reference(String text) {
        String[] parts = text.split(" ");
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                out.append(' ');
            }
            out.append(new StringBuilder(parts[i]).reverse());
        }
        return out.toString();
    }
}
