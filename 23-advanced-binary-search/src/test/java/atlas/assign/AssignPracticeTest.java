package atlas.assign;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class AssignPracticeTest {

    @Test
    void q2861FirstExample() {
        assertEquals(2, Q2861.maxNumberOfAlloys(3, 2, 15,
                List.of(List.of(1, 1, 1), List.of(1, 1, 10)),
                List.of(0, 0, 0), List.of(1, 2, 3)));
    }

    @Test
    void q2861SecondExample() {
        assertEquals(5, Q2861.maxNumberOfAlloys(3, 2, 15,
                List.of(List.of(1, 1, 1), List.of(1, 1, 10)),
                List.of(0, 0, 100), List.of(1, 2, 3)));
    }

    @Test
    void q2861ThirdExample() {
        assertEquals(2, Q2861.maxNumberOfAlloys(2, 3, 10,
                List.of(List.of(2, 1), List.of(1, 2), List.of(1, 1)),
                List.of(1, 1), List.of(5, 5)));
    }

    @Test
    void q2861WithNoBudgetAndNoStock() {
        assertEquals(0, Q2861.maxNumberOfAlloys(1, 1, 0,
                List.of(List.of(1)), List.of(0), List.of(5)));
    }

    @Test
    void q2861WithStockAlreadyEnough() {
        assertEquals(10, Q2861.maxNumberOfAlloys(1, 1, 0,
                List.of(List.of(1)), List.of(10), List.of(5)));
    }

    @Test
    void q2071WithoutPillsFallsShort() {
        assertEquals(0, Q2071.maxTaskAssign(new int[] {5},
                new int[] {3}, 0, 4));
    }

    @Test
    void noWorkersCoversNothing() {
        assertEquals(0, Assign.maxCovered(new int[] {}, new int[] {1, 2},
                2, 3));
    }
}
