package atlas.balanceops;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class BalanceTest {
    @Test
    void theLessonStringsNeedWhatTheTableSays() {
        assertEquals(2, BalanceCounter.count(")(").additions());
        assertEquals(4, BalanceCounter.count("))((").additions());
        assertEquals(1, BalanceCounter.count("())").additions());
        assertEquals(3, BalanceCounter.count("(((").additions());
        assertEquals(0, BalanceCounter.count("()").additions());
    }

    @Test
    void bothRoutesAgreeOnTheLesson() {
        for (String s : BalanceDemo.lesson()) {
            assertEquals(BalanceCounter.count(s).additions(), BalanceStack.count(s).additions(), s);
        }
    }

    @Test
    void additionsSplitIntoWhatIsNeededBeforeAndAfter() {
        for (String s : BalanceDemo.lesson()) {
            BalanceResult result = BalanceCounter.count(s);
            assertEquals(result.additions(), result.before() + result.after(), s);
        }
    }

    @Test
    void aBalancedStringNeedsNothing() {
        assertEquals(0, BalanceCounter.count("()()").additions());
        assertEquals(0, BalanceCounter.count("(())").additions());
        assertEquals(0, BalanceCounter.count("((()))").additions());
    }

    @Test
    void onlyClosersNeedOneOpenerEach() {
        assertEquals(3, BalanceCounter.count(")))").additions());
        assertEquals(3, BalanceCounter.count(")))").before());
        assertEquals(0, BalanceCounter.count(")))").after());
    }

    @Test
    void onlyOpenersNeedOneCloserEach() {
        assertEquals(4, BalanceCounter.count("((((").additions());
        assertEquals(0, BalanceCounter.count("((((").before());
        assertEquals(4, BalanceCounter.count("((((").after());
    }

    @Test
    void theCounterReadsEveryCharacterOnce() {
        String s = "(()))(";
        BalanceResult result = BalanceCounter.count(s);
        assertEquals(s.length(), result.reads());
        assertEquals(0, result.pushes());
        assertEquals(0, result.pops());
    }

    @Test
    void theStackRoutePushesEveryOpenerAndPopsEveryMatch() {
        BalanceResult result = BalanceStack.count("(()))(");
        assertEquals(3, result.pushes());
        assertEquals(2, result.pops());
    }

    @Test
    void randomStringsAgreeWithTheTable() {
        Random random = new Random(1504);
        for (int round = 0; round < 300; round++) {
            String s = randomString(random, 1 + random.nextInt(10));
            int expected = BalanceOracle.additions(s);
            assertEquals(expected, BalanceCounter.count(s).additions(), s);
            assertEquals(expected, BalanceStack.count(s).additions(), s);
        }
    }

    @Test
    void addingTheCharactersTheRoutesAskForBalancesTheString() {
        Random random = new Random(1505);
        for (int round = 0; round < 200; round++) {
            String s = randomString(random, 1 + random.nextInt(8));
            BalanceResult result = BalanceCounter.count(s);
            String repaired = "(".repeat(result.before()) + s + ")".repeat(result.after());
            assertEquals(0, BalanceCounter.count(repaired).additions(), s + " -> " + repaired);
        }
    }

    @Test
    void theLowestBalanceIsTheDipBelowZero() {
        assertEquals(-1, BalanceCounter.count(")(").lowestBalance());
        assertEquals(-1, BalanceCounter.count("())").lowestBalance());
        assertEquals(0, BalanceCounter.count("(((").lowestBalance());
        assertEquals(0, BalanceCounter.count("()").lowestBalance());
    }

    @Test
    void everyAdditionIsNeeded() {
        Random random = new Random(1506);
        for (int round = 0; round < 100; round++) {
            String s = randomString(random, 1 + random.nextInt(6));
            int additions = BalanceCounter.count(s).additions();
            for (int removed = 1; removed <= additions; removed++) {
                String shorter = repaired(s, additions - removed);
                assertTrue(BalanceCounter.count(shorter).additions() > 0, s);
            }
        }
    }

    private static String repaired(String s, int additions) {
        BalanceResult result = BalanceCounter.count(s);
        int before = Math.min(additions, result.before());
        int after = additions - before;
        return "(".repeat(before) + s + ")".repeat(after);
    }

    private static String randomString(Random random, int length) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < length; i++) {
            out.append(random.nextBoolean() ? '(' : ')');
        }
        return out.toString();
    }
}
