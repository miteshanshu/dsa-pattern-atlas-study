package atlas.atrotate;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class RotatingStackPracticeTest {

    @Test
    void exclusiveTimeFirstExample() {
        Q636 frames = new Q636();
        assertArrayEquals(new int[] {3, 4},
                frames.exclusiveTime(2, List.of("0:start:0", "1:start:2", "1:end:5", "0:end:6")));
    }

    @Test
    void exclusiveTimeRecursiveExample() {
        Q636 frames = new Q636();
        assertArrayEquals(new int[] {13}, frames.exclusiveTime(1,
                List.of("0:start:0", "0:start:2", "0:end:5", "0:start:6", "0:end:9", "0:end:12")));
    }

    @Test
    void exclusiveTimeOneTick() {
        Q636 frames = new Q636();
        assertArrayEquals(new int[] {1}, frames.exclusiveTime(1, List.of("0:start:0", "0:end:0")));
    }

    @Test
    void fancyStringFirstExample() {
        assertEquals("leetcode", new Q1957().makeFancy("leeetcode"));
    }

    @Test
    void fancyStringKeepsTwoOfEachRun() {
        Q1957 fancy = new Q1957();
        assertEquals("aabaa", fancy.makeFancy("aaabaaaa"));
        assertEquals("aab", fancy.makeFancy("aab"));
    }

    @Test
    void fancyStringOfNothing() {
        assertEquals("", new Q1957().makeFancy(""));
        assertEquals("z", new Q1957().makeFancy("z"));
    }
}
