package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The fifteenth reading: the most frequent character first, held back for one round. */
class CharRefillTest {

    @Test
    void twoAsAndOneBArrangeAsAba() {
        assertEquals("aba", CharRefill.byHeap("aab").text());
        assertEquals("aba", CharRefill.bySlots("aab").text());
    }

    @Test
    void threeAsAndOneBCannotBeArranged() {
        assertEquals("", CharRefill.byHeap("aaab").text());
        assertEquals("", CharRefill.bySlots("aaab").text());
    }

    @Test
    void theFiveLetterLessonStringArranges() {
        assertEquals("vlvov", CharRefill.byHeap("vvvlo").text());
        assertEquals("vlvov", CharRefill.bySlots("vvvlo").text());
    }

    @Test
    void aSingleCharacterIsItsOwnArrangement() {
        CharRefill.Run run = CharRefill.byHeap("a");
        assertEquals("a", run.text());
        assertEquals(1, run.pops());
        assertEquals(0, run.pushes());
        assertEquals(0, run.holds());
    }

    @Test
    void threeOfEachAlternate() {
        assertEquals("ababab", CharRefill.byHeap("aaabbb").text());
        assertEquals(6, CharRefill.byHeap("aaabbb").rounds());
    }

    @Test
    void theCountsOfTheLessonRuns() {
        CharRefill.Run aab = CharRefill.byHeap("aab");
        assertEquals(3, aab.pops());
        assertEquals(1, aab.pushes());
        assertEquals(1, aab.holds());
        CharRefill.Run vvvlo = CharRefill.byHeap("vvvlo");
        assertEquals(5, vvvlo.pops());
        assertEquals(2, vvvlo.pushes());
        assertEquals(2, vvvlo.holds());
    }

    @Test
    void aThousandCharactersComeOutWithNoNeighbours() {
        StringBuilder text = new StringBuilder();
        int[] counts = new int[26];
        for (int i = 0; i < 1000; i++) {
            counts[i % 26]++;
        }
        for (int c = 0; c < 26; c++) {
            for (int i = 0; i < counts[c]; i++) {
                text.append((char) ('a' + c));
            }
        }
        CharRefill.Run heap = CharRefill.byHeap(text.toString());
        CharRefill.Run slots = CharRefill.bySlots(text.toString());
        assertEquals(1000, heap.text().length());
        assertNoNeighbours(heap.text());
        assertNoNeighbours(slots.text());
        assertTrue(Arrays.equals(countsOf(heap.text()), countsOf(slots.text())));
        assertEquals(1000, heap.pops());
        assertEquals(974, heap.pushes());
        assertEquals(974, heap.holds());
    }

    @Test
    void everyRandomFeasibleStringArrangesAndEveryOtherIsRefused() {
        Random random = new Random(2015);
        for (int trial = 0; trial < 300; trial++) {
            int length = 1 + random.nextInt(12);
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < length; i++) {
                text.append((char) ('a' + random.nextInt(3)));
            }
            String input = text.toString();
            boolean possible = CharRefill.feasible(countsOf(input), input.length());
            CharRefill.Run heap = CharRefill.byHeap(input);
            CharRefill.Run slots = CharRefill.bySlots(input);
            if (possible) {
                assertNoNeighbours(heap.text());
                assertNoNeighbours(slots.text());
                assertTrue(Arrays.equals(countsOf(heap.text()), countsOf(input)), "counts at trial " + trial);
            } else {
                assertEquals("", heap.text());
                assertEquals("", slots.text());
            }
        }
    }

    @Test
    void theFeasibilityCheckUsesTheCeilingOfHalf() {
        assertTrue(CharRefill.feasible(new int[] {2, 1}, 3));
        assertFalse(CharRefill.feasible(new int[] {3, 1}, 4));
        assertTrue(CharRefill.feasible(new int[] {3, 3}, 6));
    }

    private static void assertNoNeighbours(String text) {
        for (int i = 1; i < text.length(); i++) {
            assertFalse(text.charAt(i) == text.charAt(i - 1), "neighbours at " + i);
        }
    }

    private static int[] countsOf(String text) {
        int[] counts = new int[26];
        for (int i = 0; i < text.length(); i++) {
            counts[text.charAt(i) - 'a']++;
        }
        return counts;
    }
}
