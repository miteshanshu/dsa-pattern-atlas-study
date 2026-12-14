package atlas.intersect;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigInteger;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class IntersectPracticeTest {
    @Test
    @DisplayName("415 example one answers 134")
    void addExampleOne() {
        AddStrings415 add = new AddStrings415();
        assertEquals("134", add.addStrings("11", "123"));
        assertEquals(3, add.steps());
    }

    @Test
    @DisplayName("415 example two answers 533")
    void addExampleTwo() {
        assertEquals("533", new AddStrings415().addStrings("456", "77"));
    }

    @Test
    @DisplayName("415 example three answers 0")
    void addExampleThree() {
        assertEquals("0", new AddStrings415().addStrings("0", "0"));
    }

    @Test
    @DisplayName("415 carries past the end when the strings are different lengths")
    void addCarry() {
        AddStrings415 add = new AddStrings415();
        assertEquals("10", add.addStrings("9", "1"));
        assertEquals(2, add.steps());
        assertEquals("1000", add.addStrings("1", "999"));
    }

    @Test
    @DisplayName("415 agrees with big integer addition on two hundred random pairs")
    void addAgreement() {
        Random random = new Random(415);
        for (int round = 0; round < 200; round++) {
            String first = digits(random, 1 + random.nextInt(20));
            String second = digits(random, 1 + random.nextInt(20));
            BigInteger expected = new BigInteger(first).add(new BigInteger(second));
            assertEquals(expected.toString(), new AddStrings415().addStrings(first, second));
        }
    }

    @Test
    @DisplayName("844 example one answers true")
    void backspaceExampleOne() {
        assertTrue(new BackspaceCompare844().backspaceCompare("ab#c", "ad#c"));
    }

    @Test
    @DisplayName("844 example two answers true because both strings become empty")
    void backspaceExampleTwo() {
        assertTrue(new BackspaceCompare844().backspaceCompare("ab##", "c#d#"));
    }

    @Test
    @DisplayName("844 example three answers false")
    void backspaceExampleThree() {
        assertFalse(new BackspaceCompare844().backspaceCompare("a#c", "b"));
    }

    @Test
    @DisplayName("844 treats a backspace on an empty text as empty and never reads past the start")
    void backspaceEdges() {
        BackspaceCompare844 compare = new BackspaceCompare844();
        assertTrue(compare.backspaceCompare("a##", "#"));
        assertTrue(compare.backspaceCompare("###", ""));
        assertFalse(compare.backspaceCompare("a", ""));
    }

    @Test
    @DisplayName("844 agrees with building both strings on two hundred random pairs")
    void backspaceAgreement() {
        Random random = new Random(844);
        for (int round = 0; round < 200; round++) {
            String first = typed(random, 1 + random.nextInt(12));
            String second = typed(random, 1 + random.nextInt(12));
            assertEquals(rebuilt(first).equals(rebuilt(second)), new BackspaceCompare844().backspaceCompare(first, second));
        }
    }

    private static String digits(Random random, int length) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < length; i++) {
            out.append((char) ('0' + random.nextInt(10)));
        }
        if (out.charAt(0) == '0') {
            out.setCharAt(0, '1');
        }
        return out.toString();
    }

    private static String typed(Random random, int length) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < length; i++) {
            out.append(random.nextInt(3) == 0 ? '#' : (char) ('a' + random.nextInt(3)));
        }
        return out.toString();
    }

    private static String rebuilt(String text) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '#') {
                if (out.length() > 0) {
                    out.deleteCharAt(out.length() - 1);
                }
            } else {
                out.append(c);
            }
        }
        return out.toString();
    }
}
