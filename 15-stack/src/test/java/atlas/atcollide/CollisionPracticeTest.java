package atlas.atcollide;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class CollisionPracticeTest {
    @Test
    void asteroidCollisionOfficialExamples() {
        assertArrayEquals(new int[] {5, 10}, AsteroidCollision.stack(new int[] {5, 10, -5}).kept());
        assertArrayEquals(new int[] {}, AsteroidCollision.stack(new int[] {8, -8}).kept());
        assertArrayEquals(new int[] {10}, AsteroidCollision.stack(new int[] {10, 2, -5}).kept());
        assertArrayEquals(new int[] {-6, 2, 4}, AsteroidCollision.stack(new int[] {3, 5, -6, 2, -1, 4}).kept());
    }

    @Test
    void removeDuplicatesOfficialExamples() {
        assertEquals("abcd", Q1209.removeDuplicates("abcd", 2));
        assertEquals("aa", Q1209.removeDuplicates("deeedbbcccbdaa", 3));
        assertEquals("ps", Q1209.removeDuplicates("pbbcggttciiippooaais", 2));
    }

    @Test
    void removeDuplicatesChainsTheRuns() {
        assertEquals("", Q1209.removeDuplicates("aaa", 3));
        assertEquals("d", Q1209.removeDuplicates("abbbaacccd", 3));
        assertEquals("a", Q1209.removeDuplicates("a", 2));
    }

    @Test
    void crawlerLogFolderOfficialExamples() {
        assertEquals(2, Q1598.minOperations(new String[] {"d1/", "d2/", "../", "d21/", "./"}));
        assertEquals(3, Q1598.minOperations(new String[] {"d1/", "d2/", "./", "d3/", "../", "d31/"}));
        assertEquals(0, Q1598.minOperations(new String[] {"d1/", "../", "../", "../"}));
    }

    @Test
    void removeDuplicatesMatchesRepeatedScan() {
        Random random = new Random(1516);
        for (int t = 0; t < 120; t++) {
            int n = 1 + random.nextInt(10);
            StringBuilder s = new StringBuilder();
            for (int i = 0; i < n; i++) {
                s.append((char) ('a' + random.nextInt(3)));
            }
            int k = 2 + random.nextInt(2);
            assertEquals(CollisionOracle.removeDuplicates(s.toString(), k), Q1209.removeDuplicates(s.toString(), k),
                    s + " k=" + k);
        }
    }

    @Test
    void crawlerLogMatchesAListWalk() {
        Random random = new Random(1599);
        String[] moves = {"../", "./", "d1/", "d2/", "d3/"};
        for (int t = 0; t < 120; t++) {
            int n = random.nextInt(12);
            String[] logs = new String[n];
            for (int i = 0; i < n; i++) {
                logs[i] = moves[random.nextInt(moves.length)];
            }
            assertEquals(CollisionOracle.minOperations(logs), Q1598.minOperations(logs));
        }
    }
}
