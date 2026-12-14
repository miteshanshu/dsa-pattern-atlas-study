package atlas.atdecode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class DecodeTest {
    @Test
    void bruteAndStackAgreeOnLesson() {
        assertEquals("aaabcbc", DecodeString.stack("3[a]2[bc]").text());
        assertEquals(DecodeString.brute("3[a]2[bc]").text(), DecodeString.stack("3[a]2[bc]").text());
    }

    @Test
    void lessonReadsAndFrames() {
        DecodeResult stack = DecodeString.stack("3[a]2[bc]");
        assertEquals(9, stack.reads());
        assertEquals(2, stack.pushes());
        assertEquals(2, stack.pops());
        assertEquals(0, stack.waiting());
        assertEquals(10, DecodeString.brute("3[a]2[bc]").reads());
    }

    @Test
    void nestingRepeatsTheInnerFirst() {
        assertEquals("accaccacc", DecodeString.stack("3[a2[c]]").text());
        assertEquals("accaccacc", DecodeString.brute("3[a2[c]]").text());
        assertEquals("abcabccdcdcdef", DecodeString.stack("2[abc]3[cd]ef").text());
        assertEquals("abcabccdcdcdef", DecodeString.brute("2[abc]3[cd]ef").text());
    }

    @Test
    void plainTextPassesThrough() {
        assertEquals("abc", DecodeString.stack("abc").text());
        assertEquals("abc", DecodeString.brute("abc").text());
        assertEquals("", DecodeString.stack("").text());
        assertEquals(0, DecodeString.stack("").pushes());
    }

    @Test
    void oneCharacterAndOneFrame() {
        assertEquals("a", DecodeString.stack("1[a]").text());
        assertEquals("aaaaaaaaaa", DecodeString.stack("10[a]").text());
        assertEquals("a", DecodeString.stack("1[1[a]]").text());
        assertEquals(1, DecodeString.stack("1[a]").pushes());
    }

    @Test
    void randomEncodingsAgreeWithTheRecursiveReference() {
        Random random = new Random(1516);
        int cases = 0;
        for (int t = 0; t < 200; t++) {
            String encoding = build(random, 2);
            assertEquals(DecodeOracle.decode(encoding), DecodeString.stack(encoding).text(), encoding);
            assertEquals(DecodeOracle.decode(encoding), DecodeString.brute(encoding).text(), encoding);
            DecodeResult r = DecodeString.stack(encoding);
            assertEquals(r.pushes(), r.pops());
            assertTrue(r.reads() >= encoding.length());
            cases++;
        }
        assertEquals(200, cases);
    }

    private static String build(Random random, int depth) {
        StringBuilder out = new StringBuilder();
        int parts = 1 + random.nextInt(3);
        for (int p = 0; p < parts; p++) {
            int kind = random.nextInt(3);
            if (kind == 0 || depth == 0) {
                int n = random.nextInt(3);
                for (int i = 0; i < n; i++) {
                    out.append((char) ('a' + random.nextInt(3)));
                }
            } else {
                out.append(1 + random.nextInt(3)).append('[').append(build(random, depth - 1)).append(']');
            }
        }
        if (out.length() == 0) {
            out.append('a');
        }
        return out.toString();
    }
}
