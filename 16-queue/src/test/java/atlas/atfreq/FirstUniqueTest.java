package atlas.atfreq;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class FirstUniqueTest {

    @Test
    void lessonAnswersAndCounters() {
        FirstUnique unique = new FirstUnique(2);
        StringBuilder seen = new StringBuilder();
        for (char value : "aabcbd".toCharArray()) {
            seen.append(unique.feed(value));
        }
        assertEquals("a#bbcc", seen.toString());
        assertEquals("fed 6 trims 3 pending 3 peak 3 repeats 2", unique.stats().toString());
        assertEquals(6, unique.stats().fed());
        assertEquals(3, unique.stats().trims());
        assertEquals(3, unique.stats().pending());
        assertEquals(3, unique.stats().peak());
        assertEquals(2, unique.stats().repeats());
    }

    @Test
    void singleCharacterAndAllRepeats() {
        FirstUnique single = new FirstUnique(1);
        assertEquals('a', single.feed('a'));
        assertEquals('#', single.feed('a'));
        FirstUnique pairs = new FirstUnique(1);
        assertEquals('a', pairs.feed('a'));
        assertEquals('#', pairs.feed('a'));
        assertEquals('#', pairs.feed('a'));
        assertEquals("fed 3 trims 3 pending 0 peak 2 repeats 1", pairs.stats().toString());
    }

    @Test
    void agreesWithTheRecountingOracle() {
        Random random = new Random(1610);
        for (int round = 0; round < 150; round++) {
            int length = 1 + random.nextInt(60);
            FirstUnique unique = new FirstUnique(1 + random.nextInt(3));
            FirstUniqueOracle oracle = new FirstUniqueOracle();
            for (int i = 0; i < length; i++) {
                char value = (char) ('a' + random.nextInt(4));
                assertEquals(oracle.feed(value), unique.feed(value), "round " + round + " step " + i);
            }
        }
    }

    @Test
    void everyAnswerIsTheFirstUnrepeated() {
        Random random = new Random(1611);
        for (int round = 0; round < 80; round++) {
            int length = 1 + random.nextInt(40);
            StringBuilder stream = new StringBuilder();
            FirstUnique unique = new FirstUnique(2);
            for (int i = 0; i < length; i++) {
                char value = (char) ('a' + random.nextInt(5));
                stream.append(value);
                char answer = unique.feed(value);
                if (answer == '#') {
                    assertEquals('#', firstUnrepeated(stream.toString()), stream.toString());
                } else {
                    assertEquals(1, count(stream.toString(), answer), stream.toString());
                    assertEquals(answer, firstUnrepeated(stream.toString()), stream.toString());
                }
            }
        }
    }

    @Test
    void lineGrowsAndKeepsItsOrder() {
        CharQueue line = new CharQueue(2);
        for (int value = 0; value < 40; value++) {
            line.enqueue((char) ('a' + value % 26));
        }
        assertEquals(40, line.size());
        assertEquals(40, line.enqueues());
        assertEquals(40, line.peak());
        for (int value = 0; value < 40; value++) {
            assertEquals((char) ('a' + value % 26), line.dequeue());
        }
        assertEquals(40, line.dequeues());
    }

    @Test
    void emptyLineRefuses() {
        CharQueue line = new CharQueue(2);
        assertThrows(IllegalStateException.class, line::dequeue);
        assertThrows(IllegalStateException.class, line::front);
    }

    @Test
    void badInputsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> new CharQueue(0));
        assertThrows(IllegalArgumentException.class, () -> new CountTable().bump('A'));
        assertThrows(IllegalArgumentException.class, () -> new CountTable().count('1'));
    }

    @Test
    void countersAddUp() {
        Random random = new Random(1612);
        FirstUnique unique = new FirstUnique(2);
        int fed = 0;
        for (int i = 0; i < 500; i++) {
            unique.feed((char) ('a' + random.nextInt(26)));
            fed++;
            StreamStats stats = unique.stats();
            assertEquals(fed, stats.fed());
            assertEquals(fed, stats.trims() + stats.pending());
            assertTrue(stats.pending() >= 0 && stats.pending() <= fed);
            assertTrue(stats.peak() >= stats.pending());
        }
    }

    private static char firstUnrepeated(String stream) {
        for (int i = 0; i < stream.length(); i++) {
            if (count(stream, stream.charAt(i)) == 1) {
                return stream.charAt(i);
            }
        }
        return '#';
    }

    private static int count(String stream, char value) {
        int total = 0;
        for (int i = 0; i < stream.length(); i++) {
            if (stream.charAt(i) == value) {
                total++;
            }
        }
        return total;
    }
}
