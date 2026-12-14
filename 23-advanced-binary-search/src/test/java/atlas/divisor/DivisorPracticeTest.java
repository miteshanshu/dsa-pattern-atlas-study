package atlas.divisor;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DivisorPracticeTest {

    @Test
    void q1283FirstOfficialExample() {
        assertEquals(5, Q1283.smallestDivisor(new int[] {1, 2, 5, 9}, 6));
    }

    @Test
    void q1283SecondOfficialExample() {
        assertEquals(44, Q1283.smallestDivisor(new int[] {44, 22, 33, 11, 1}, 5));
    }

    @Test
    void q1201FirstOfficialExample() {
        assertEquals(4, Q1201.nthUglyNumber(3, 2, 3, 5));
    }

    @Test
    void q1201SecondOfficialExample() {
        assertEquals(6, Q1201.nthUglyNumber(4, 2, 3, 4));
    }

    @Test
    void q1201ThirdOfficialExample() {
        assertEquals(10, Q1201.nthUglyNumber(5, 2, 11, 13));
    }

    @Test
    void q1201FirstUglyNumberIsTheSmallestDivisor() {
        assertEquals(2, Q1201.nthUglyNumber(1, 2, 3, 5));
    }
}
