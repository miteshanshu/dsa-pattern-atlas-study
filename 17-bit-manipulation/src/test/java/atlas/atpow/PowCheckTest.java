package atlas.atpow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PowCheckTest {

    @Test
    void zeroIsNotAPower() {
        assertFalse(PowCheck.isPower(0));
        assertEquals(new PowStats(0, 0, false), PowCheck.byClearing(0));
        assertEquals(new PowStats(0, 0, false), PowCheck.byCounting(0));
        assertEquals(new PowStats(0, 0, false), PowCheck.byBuiltIn(0));
    }

    @Test
    void oneIsAPower() {
        assertTrue(PowCheck.isPower(1));
        assertEquals(new PowStats(1, 1, true), PowCheck.byClearing(1));
        assertEquals(new PowStats(1, 1, true), PowCheck.byCounting(1));
        assertEquals(new PowStats(0, 1, true), PowCheck.byBuiltIn(1));
    }

    @Test
    void sixteenIsAPower() {
        assertTrue(PowCheck.isPower(16));
        assertTrue(PowCheck.byClearing(16).power());
        assertTrue(PowCheck.byCounting(16).power());
        assertTrue(PowCheck.byBuiltIn(16).power());
    }

    @Test
    void clearingCostsOneStepForSixteen() {
        assertEquals(new PowStats(1, 1, true), PowCheck.byClearing(16));
    }

    @Test
    void countingCostsFiveStepsForSixteen() {
        assertEquals(new PowStats(5, 1, true), PowCheck.byCounting(16));
    }

    @Test
    void builtInReportsNoSteps() {
        assertEquals(0, PowCheck.byBuiltIn(16).steps());
        assertEquals(0, PowCheck.byBuiltIn(1023).steps());
    }

    @Test
    void allThreeAgreeOnEveryValueUpTo1024() {
        for (int n = 0; n <= 1024; n++) {
            boolean clearing = PowCheck.byClearing(n).power();
            assertEquals(clearing, PowCheck.byCounting(n).power(), "value " + n);
            assertEquals(clearing, PowCheck.byBuiltIn(n).power(), "value " + n);
            assertEquals(clearing, PowCheck.isPower(n), "value " + n);
        }
    }

    @Test
    void allThreeAgreeOnFiveHundredRandomValues() {
        Random random = new Random(1708);
        for (int i = 0; i < 500; i++) {
            int n = random.nextInt(Integer.MAX_VALUE);
            boolean clearing = PowCheck.byClearing(n).power();
            assertEquals(clearing, PowCheck.byCounting(n).power(), "value " + n);
            assertEquals(clearing, PowCheck.byBuiltIn(n).power(), "value " + n);
            assertEquals(clearing, PowCheck.byClearing(n).ones() == 1, "value " + n);
        }
    }

    @Test
    void negativeValueIsRefusedByAllThree() {
        assertThrows(IllegalArgumentException.class, () -> PowCheck.isPower(-1));
        assertThrows(IllegalArgumentException.class, () -> PowCheck.byClearing(-16));
        assertThrows(IllegalArgumentException.class, () -> PowCheck.byCounting(-16));
        assertThrows(IllegalArgumentException.class, () -> PowCheck.byBuiltIn(-16));
    }
}
