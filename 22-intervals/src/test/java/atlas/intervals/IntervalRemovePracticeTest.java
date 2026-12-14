package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class IntervalRemovePracticeTest {

    @Test
    void q2008FirstOfficialExample() {
        assertEquals(7L, Q2008.maxTaxiEarnings(5, new int[][] {{2, 5, 4}, {1, 5, 1}}));
    }

    @Test
    void q2008SecondOfficialExample() {
        assertEquals(20L, Q2008.maxTaxiEarnings(20,
                new int[][] {{1, 6, 1}, {3, 10, 2}, {10, 12, 3}, {11, 12, 2}, {12, 15, 2}, {13, 18, 1}}));
    }

    @Test
    void q2008RidesThatTouchCanFollow() {
        assertEquals(2L, Q2008.maxTaxiEarnings(3, new int[][] {{1, 2, 0}, {2, 3, 0}}));
    }

    @Test
    void q2008NoRidesEarnNothing() {
        assertEquals(0L, Q2008.maxTaxiEarnings(5, new int[][] {}));
    }

    @Test
    void q1751FirstOfficialExample() {
        assertEquals(7, Q1751.maxValue(new int[][] {{1, 2, 4}, {3, 4, 3}, {2, 3, 1}}, 2));
    }

    @Test
    void q1751SecondOfficialExample() {
        assertEquals(10, Q1751.maxValue(new int[][] {{1, 2, 4}, {3, 4, 3}, {2, 3, 10}}, 2));
    }

    @Test
    void q1751ThirdOfficialExample() {
        assertEquals(9, Q1751.maxValue(new int[][] {{1, 1, 1}, {2, 2, 2}, {3, 3, 3}, {4, 4, 4}}, 3));
    }

    @Test
    void q1751OneEventOnly() {
        assertEquals(4, Q1751.maxValue(new int[][] {{1, 1, 1}, {2, 2, 4}}, 1));
    }

    @Test
    void q1751EventsThatTouchCannotBothBeAttended() {
        assertEquals(4, Q1751.maxValue(new int[][] {{1, 2, 3}, {2, 3, 4}}, 2));
    }

    @Test
    void q1751BudgetAboveTheCountChangesNothing() {
        int[][] events = {{1, 2, 4}, {3, 4, 3}, {2, 3, 1}};
        assertEquals(Q1751.maxValue(events, 3), Q1751.maxValue(events, 10));
    }

    @Test
    void q1751NoEventsEarnNothing() {
        assertEquals(0, Q1751.maxValue(new int[][] {}, 2));
    }
}
