package atlas.atpref;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PrefPracticeTest {

    @Test
    void official201Examples() {
        assertEquals(4, Q201.rangeBitwiseAnd(5, 7));
        assertEquals(0, Q201.rangeBitwiseAnd(0, 0));
        assertEquals(0, Q201.rangeBitwiseAnd(1, 2147483647));
    }

    @Test
    void official201Edges() {
        assertEquals(7, Q201.rangeBitwiseAnd(7, 7));
        assertEquals(8, Q201.rangeBitwiseAnd(8, 9));
        assertThrows(IllegalArgumentException.class, () -> Q201.rangeBitwiseAnd(-1, 3));
        assertThrows(IllegalArgumentException.class, () -> Q201.rangeBitwiseAnd(3, 2));
    }

    @Test
    void official1680Examples() {
        assertEquals(1, Q1680.concatenatedBinary(1));
        assertEquals(27, Q1680.concatenatedBinary(3));
        assertEquals(505379714, Q1680.concatenatedBinary(12));
    }

    @Test
    void official1680Edges() {
        assertEquals(6, Q1680.concatenatedBinary(2));
        assertThrows(IllegalArgumentException.class, () -> Q1680.concatenatedBinary(0));
        assertThrows(IllegalArgumentException.class, () -> Q1680.concatenatedBinary(-3));
    }

    @Test
    void q201AgreesWithTheOracleOnFiveHundredRandomRanges() {
        Random random = new Random(201);
        for (int i = 0; i < 500; i++) {
            int left = random.nextInt(4096);
            int right = left + random.nextInt(64);
            assertEquals(PrefOracle.andRange(left, right), Q201.rangeBitwiseAnd(left, right), "range " + left + " " + right);
        }
    }

    @Test
    void q1680AgreesWithBuildingTheStringOnFiveHundredRandomValues() {
        Random random = new Random(1680);
        for (int i = 0; i < 500; i++) {
            int n = random.nextInt(60) + 1;
            StringBuilder written = new StringBuilder();
            for (int value = 1; value <= n; value++) {
                written.append(Integer.toBinaryString(value));
            }
            long expected = 0;
            for (int j = 0; j < written.length(); j++) {
                expected = (expected * 2 + (written.charAt(j) - '0')) % 1_000_000_007L;
            }
            assertEquals(expected, Q1680.concatenatedBinary(n), "value " + n);
        }
    }

    @Test
    void aReversedRangeIsRefusedByBothProblems() {
        assertThrows(IllegalArgumentException.class, () -> Q201.rangeBitwiseAnd(4, 3));
        assertThrows(IllegalArgumentException.class, () -> Q1680.concatenatedBinary(0));
    }
}
