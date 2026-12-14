package atlas.nthroot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NthRootPracticeTest {

    @Test
    void q483FirstOfficialExample() {
        assertEquals("3", Q483.smallestGoodBase("13"));
    }

    @Test
    void q483SecondOfficialExample() {
        assertEquals("8", Q483.smallestGoodBase("4681"));
    }

    @Test
    void q483ThirdOfficialExample() {
        assertEquals("999999999999999999", Q483.smallestGoodBase("1000000000000000000"));
    }

    @Test
    void q483AlwaysHasTheTwoDigitBase() {
        assertEquals("2", Q483.smallestGoodBase("3"));
        assertEquals("3", Q483.smallestGoodBase("4"));
    }

    @Test
    void q400FirstOfficialExample() {
        assertEquals(3, Q400.findNthDigit(3));
    }

    @Test
    void q400SecondOfficialExample() {
        assertEquals(0, Q400.findNthDigit(11));
    }

    @Test
    void q400AcrossTheFirstDigitBoundary() {
        assertEquals(9, Q400.findNthDigit(9));
        assertEquals(1, Q400.findNthDigit(10));
        assertTrue(Q400.findNthDigit(2147483647) >= 0);
    }
}
