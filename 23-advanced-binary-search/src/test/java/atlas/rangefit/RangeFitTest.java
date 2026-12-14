package atlas.rangefit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class RangeFitTest {

    @Test
    void raisesToTheHighestLevelTheBudgetAllows() {
        assertEquals(4, RangeFit.raiseTo(new int[] {2, 2, 3, 8}, 5));
    }

    @Test
    void aZeroBudgetRaisesNothing() {
        assertEquals(2, RangeFit.raiseTo(new int[] {2, 2, 3, 8}, 0));
    }

    @Test
    void aBudgetThatLiftsEveryValueToTheTop() {
        assertEquals(8, RangeFit.raiseTo(new int[] {2, 2, 3, 8}, 20));
    }

    @Test
    void anEmptyArrayHasNoLevel() {
        assertEquals(0, RangeFit.raiseTo(new int[] {}, 5));
    }

    @Test
    void refusesANegativeBudget() {
        assertThrows(IllegalArgumentException.class,
                () -> RangeFit.raiseTo(new int[] {1}, -1));
    }

    @Test
    void costsARangeFromThePrefix() {
        int[] sorted = {2, 2, 3, 8};
        long[] prefix = RangeFit.prefix(sorted);
        assertEquals(5, RangeFit.cost(sorted, prefix, 4));
        assertEquals(0, RangeFit.cost(sorted, prefix, 2));
    }
}
