package atlas.atkdigits;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class KdTest {
    @Test
    void bruteAndStackAgreeOnLesson() {
        assertEquals("1219", RemoveKDigits.stack("1432219", 3).text());
        assertEquals(RemoveKDigits.brute("1432219", 3).text(), RemoveKDigits.stack("1432219", 3).text());
    }

    @Test
    void lessonReadsAndWork() {
        KResult stack = RemoveKDigits.stack("1432219", 3);
        assertEquals(7, stack.reads());
        assertEquals(7, stack.pushes());
        assertEquals(3, stack.pops());
        assertEquals(4, stack.waiting());
        assertEquals(3, stack.removals());
    }

    @Test
    void zerosAndFullRemoval() {
        assertEquals("200", RemoveKDigits.stack("10200", 1).text());
        assertEquals("0", RemoveKDigits.stack("10", 2).text());
        assertEquals("0", RemoveKDigits.stack("0", 0).text());
    }

    @Test
    void risingKeepsThePrefix() {
        assertEquals("1234", RemoveKDigits.stack("12345", 1).text());
        assertEquals("123", RemoveKDigits.stack("12345", 2).text());
    }

    @Test
    void fallingRemovesThePrefix() {
        assertEquals("321", RemoveKDigits.stack("54321", 2).text());
        assertEquals("1", RemoveKDigits.stack("54321", 4).text());
    }

    @Test
    void smallestMatchesEveryChoice() {
        Random random = new Random(1514);
        for (int t = 0; t < 150; t++) {
            int n = 1 + random.nextInt(7);
            StringBuilder num = new StringBuilder();
            for (int i = 0; i < n; i++) {
                num.append(random.nextInt(10));
            }
            int k = random.nextInt(n + 1);
            String expected = KOracle.smallest(num.toString(), k);
            assertEquals(expected, RemoveKDigits.stack(num.toString(), k).text(), num + " k=" + k + " stack");
            assertEquals(expected, RemoveKDigits.brute(num.toString(), k).text(), num + " k=" + k + " brute");
        }
    }

    @Test
    void noRemovalKeepsTheNumber() {
        assertEquals("123", RemoveKDigits.stack("123", 0).text());
        assertEquals("100", RemoveKDigits.stack("100", 0).text());
    }
}
