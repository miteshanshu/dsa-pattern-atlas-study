package atlas.lifoops;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.Random;
import org.junit.jupiter.api.Test;

class LifoPracticeTest {
    @Test
    void removeStarsMatchesTheOfficialExamples() {
        assertEquals("lecoe", Q2390.removeStars("leet**cod*e"));
        assertEquals("", Q2390.removeStars("erase*****"));
    }

    @Test
    void removeStarsOnRandomStringsMatchesTheReference() {
        Random random = new Random(2390);
        for (int round = 0; round < 200; round++) {
            String s = randomStars(random);
            assertEquals(LifoOracle.removeStars(s), Q2390.removeStars(s), s);
        }
    }

    @Test
    void removeStarsLeavesNoStarBehind() {
        Random random = new Random(2391);
        for (int round = 0; round < 100; round++) {
            String answer = Q2390.removeStars(randomStars(random));
            assertFalse(answer.indexOf('*') >= 0, answer);
        }
    }

    @Test
    void makeGoodMatchesTheOfficialExamples() {
        assertEquals("leetcode", Q1544.makeGood("leEeetcode"));
        assertEquals("", Q1544.makeGood("abBAcC"));
        assertEquals("s", Q1544.makeGood("s"));
    }

    @Test
    void makeGoodOnRandomStringsMatchesTheReference() {
        Random random = new Random(1544);
        for (int round = 0; round < 200; round++) {
            String s = randomLetters(random);
            assertEquals(LifoOracle.makeGood(s), Q1544.makeGood(s), s);
        }
    }

    @Test
    void makeGoodCancelsWhatACancellationBringsTogether() {
        assertEquals("", Q1544.makeGood("aAbB"));
        assertEquals("", Q1544.makeGood("abBA"));
        assertEquals("a", Q1544.makeGood("abcCB"));
        assertEquals("x", Q1544.makeGood("xYy"));
    }

    private static String randomStars(Random random) {
        StringBuilder s = new StringBuilder();
        int letters = 0;
        int steps = 1 + random.nextInt(12);
        for (int i = 0; i < steps; i++) {
            if (letters == 0 || random.nextInt(3) > 0) {
                s.append((char) ('a' + random.nextInt(4)));
                letters++;
            } else {
                s.append('*');
                letters--;
            }
        }
        return s.toString();
    }

    private static String randomLetters(Random random) {
        StringBuilder s = new StringBuilder();
        int steps = 1 + random.nextInt(10);
        for (int i = 0; i < steps; i++) {
            char c = (char) ('a' + random.nextInt(3));
            s.append(random.nextBoolean() ? Character.toUpperCase(c) : c);
        }
        return s.toString();
    }
}
