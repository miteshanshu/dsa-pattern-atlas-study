package atlas.atfreq;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class StreamPracticeTest {

    @Test
    void twiceFirstExample() {
        assertEquals('c', new Q2351().repeatedCharacter("abccbaacz"));
    }

    @Test
    void twiceSecondExample() {
        assertEquals('d', new Q2351().repeatedCharacter("abcdd"));
    }

    @Test
    void twiceShortAndRefused() {
        assertEquals('a', new Q2351().repeatedCharacter("aa"));
        assertEquals('b', new Q2351().repeatedCharacter("abb"));
        assertThrows(IllegalArgumentException.class, () -> new Q2351().repeatedCharacter("abcd"));
    }

    @Test
    void copiesFirstExample() {
        assertEquals(2, new Q2287().rearrangeCharacters("ilovecodingonleetcode", "code"));
    }

    @Test
    void copiesSecondAndThirdExamples() {
        Q2287 copies = new Q2287();
        assertEquals(1, copies.rearrangeCharacters("abcba", "abc"));
        assertEquals(1, copies.rearrangeCharacters("abbaccaddaeea", "aaaaa"));
    }

    @Test
    void copiesMissingLetterAndLongerRuns() {
        Q2287 copies = new Q2287();
        assertEquals(0, copies.rearrangeCharacters("abc", "abcd"));
        assertEquals(0, copies.rearrangeCharacters("a", "zz"));
        assertEquals(3, copies.rearrangeCharacters("aaabbbccc", "abc"));
        assertEquals(3, copies.rearrangeCharacters("aaaaaaaaaa", "aaa"));
    }
}
