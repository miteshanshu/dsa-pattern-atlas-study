package atlas.printing;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

class PrintOrderPracticeTest {
    @Test
    void excelTitleExamplesBoundariesAndTheLoopOracle() {
        assertEquals("A", new ExcelTitle().convertToTitle(1));
        assertEquals("AB", new ExcelTitle().convertToTitle(28));
        assertEquals("ZY", new ExcelTitle().convertToTitle(701));
        assertEquals("Z", new ExcelTitle().convertToTitle(26));
        assertEquals("AA", new ExcelTitle().convertToTitle(27));
        assertEquals("ZZ", new ExcelTitle().convertToTitle(702));
        assertEquals("AAA", new ExcelTitle().convertToTitle(703));
        assertEquals("FXSHRXW", new ExcelTitle().convertToTitle(Integer.MAX_VALUE));
        for (int n = 1; n <= 20000; n++) {
            String title = new ExcelTitle().convertToTitle(n);
            assertEquals(PrintOrderOracle.titleByLoop(n), title);
            assertEquals(n, PrintOrderOracle.numberOfTitle(title));
        }
        assertEquals(Integer.MAX_VALUE, PrintOrderOracle.numberOfTitle("FXSHRXW"));
    }

    @Test
    void swapPairsExamplesKeepNodeIdentityAndMatchTheLoop() {
        assertEquals(List.of(2, 1, 4, 3), PrintOrderOracle.values(new SwapPairs().swapPairs(PrintOrderOracle.build(new int[] {1, 2, 3, 4}))));
        assertNull(new SwapPairs().swapPairs(null));
        assertEquals(List.of(1), PrintOrderOracle.values(new SwapPairs().swapPairs(PrintOrderOracle.build(new int[] {1}))));
        assertEquals(List.of(2, 1, 3), PrintOrderOracle.values(new SwapPairs().swapPairs(PrintOrderOracle.build(new int[] {1, 2, 3}))));
        ListNode a = new ListNode(1), b = new ListNode(2);
        a.next = b;
        ListNode head = new SwapPairs().swapPairs(a);
        assertSame(b, head);
        assertSame(a, head.next);
        assertNull(a.next);
    }

    @Test
    void swapPairsMatchesTheLoopOnEveryLengthUpToTheLimit() {
        for (int len = 0; len <= 100; len++) {
            int[] values = new int[len];
            for (int i = 0; i < len; i++) values[i] = (i * 37 + len) % 101;
            List<Integer> loop = PrintOrderOracle.values(PrintOrderOracle.swapByLoop(PrintOrderOracle.build(values)));
            List<Integer> rec = PrintOrderOracle.values(new SwapPairs().swapPairs(PrintOrderOracle.build(values)));
            assertEquals(loop, rec, "length " + len);
            assertEquals(len, rec.size());
        }
    }

    @Test
    void integerWordsExamplesBoundariesAndTheGroupOracle() {
        assertEquals("One Hundred Twenty Three", new IntegerWords().numberToWords(123));
        assertEquals("Twelve Thousand Three Hundred Forty Five", new IntegerWords().numberToWords(12345));
        assertEquals("One Million Two Hundred Thirty Four Thousand Five Hundred Sixty Seven", new IntegerWords().numberToWords(1234567));
        assertEquals("Zero", new IntegerWords().numberToWords(0));
        assertEquals("Ten", new IntegerWords().numberToWords(10));
        assertEquals("One Thousand", new IntegerWords().numberToWords(1000));
        assertEquals("One Billion", new IntegerWords().numberToWords(1_000_000_000));
        assertEquals("One Million Ten", new IntegerWords().numberToWords(1_000_010));
        assertEquals("Two Billion One Hundred Forty Seven Million Four Hundred Eighty Three Thousand Six Hundred Forty Seven", new IntegerWords().numberToWords(Integer.MAX_VALUE));
        for (int n = 0; n <= 5000; n++) assertEquals(PrintOrderOracle.wordsByGroups(n), new IntegerWords().numberToWords(n), "n=" + n);
        long step = 982_451_653L % 1_000_003;
        for (long x = 1; x < Integer.MAX_VALUE; x += 1_000_003L + step) {
            assertEquals(PrintOrderOracle.wordsByGroups((int) x), new IntegerWords().numberToWords((int) x), "n=" + x);
        }
    }
}
