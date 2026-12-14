package atlas.balanceops;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class BalancePracticeTest {
    @Test
    void insertionsMatchTheOfficialExamples() {
        assertEquals(1, Q1541.minInsertions("(()))"));
        assertEquals(0, Q1541.minInsertions("())"));
        assertEquals(3, Q1541.minInsertions("))())("));
    }

    @Test
    void aDoubledBalancedStringNeedsNothing() {
        assertEquals(0, Q1541.minInsertions("())"));
        assertEquals(0, Q1541.minInsertions("())(())))"));
    }

    @Test
    void insertionsOnRandomStringsMatchTheSimulation() {
        Random random = new Random(1541);
        for (int round = 0; round < 200; round++) {
            String s = randomString(random, 1 + random.nextInt(10));
            assertEquals(BalanceOracle.insertions(s), Q1541.minInsertions(s), s);
        }
    }

    @Test
    void insertionsGrowWithALoneCloser() {
        assertEquals(1, Q1541.minInsertions("()"));
        assertEquals(2, Q1541.minInsertions(")"));
        assertEquals(2, Q1541.minInsertions("("));
    }

    @Test
    void swapsMatchTheOfficialExamples() {
        assertEquals(1, Q1963.minSwaps("][]["));
        assertEquals(2, Q1963.minSwaps("]]][[["));
        assertEquals(0, Q1963.minSwaps("[]"));
    }

    @Test
    void swapsOnRandomBalancedStringsMatchTheSimulation() {
        Random random = new Random(1963);
        for (int round = 0; round < 200; round++) {
            String s = shuffled(random, 2 * (1 + random.nextInt(5)));
            assertEquals(BalanceOracle.swaps(s), Q1963.minSwaps(s), s);
        }
    }

    @Test
    void oneSwapFixesTwoUnmatchedClosers() {
        assertEquals(1, Q1963.minSwaps("]][["));
        assertEquals(1, Q1963.minSwaps("]["));
        assertEquals(2, Q1963.minSwaps("]]]][[[["));
        assertEquals(0, Q1963.minSwaps("[[[]]]"));
        assertTrue(Q1963.minSwaps("[]][][") >= 1);
    }

    private static String randomString(Random random, int length) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < length; i++) {
            out.append(random.nextBoolean() ? '(' : ')');
        }
        return out.toString();
    }

    private static String shuffled(Random random, int length) {
        char[] chars = new char[length];
        for (int i = 0; i < length / 2; i++) {
            chars[i] = '[';
            chars[length / 2 + i] = ']';
        }
        for (int i = length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            char held = chars[i];
            chars[i] = chars[j];
            chars[j] = held;
        }
        return new String(chars);
    }
}
