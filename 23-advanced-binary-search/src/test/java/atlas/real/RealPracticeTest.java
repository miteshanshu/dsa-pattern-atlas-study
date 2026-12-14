package atlas.real;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class RealPracticeTest {

    @Test
    void q1515FirstOfficialExample() {
        assertEquals(4.0, Q1515.getMinDistSum(new int[][] {{0, 1}, {1, 0}, {1, 2}, {2, 1}}), 1e-3);
    }

    @Test
    void q1515SecondOfficialExample() {
        assertEquals(2.8284271, Q1515.getMinDistSum(new int[][] {{1, 1}, {3, 3}}), 1e-3);
    }

    @Test
    void q1515SingleCustomerSitsOnTheCentre() {
        assertEquals(0.0, Q1515.getMinDistSum(new int[][] {{7, 9}}), 1e-6);
    }

    @Test
    void q1515RefusesAnEmptyMap() {
        assertThrows(IllegalArgumentException.class, () -> Q1515.getMinDistSum(new int[0][]));
        assertThrows(IllegalArgumentException.class, () -> Q1515.getMinDistSum(null));
    }

    @Test
    void q3453FirstOfficialExample() {
        assertEquals(1.0, Q3453.separateSquares(new int[][] {{0, 0, 1}, {2, 2, 1}}), 1e-6);
    }

    @Test
    void q3453SecondOfficialExample() {
        assertEquals(1.1666667, Q3453.separateSquares(new int[][] {{0, 0, 2}, {1, 1, 1}}), 1e-6);
    }

    @Test
    void q3453OneSquareIsSplitThroughItsMiddle() {
        assertEquals(1.0, Q3453.separateSquares(new int[][] {{0, 0, 2}}), 1e-6);
        assertEquals(6.0, Q3453.separateSquares(new int[][] {{3, 5, 2}}), 1e-6);
        assertThrows(IllegalArgumentException.class, () -> Q3453.separateSquares(new int[0][]));
    }
}
