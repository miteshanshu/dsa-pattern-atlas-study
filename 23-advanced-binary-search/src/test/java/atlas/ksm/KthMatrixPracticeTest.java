package atlas.ksm;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

class KthMatrixPracticeTest {

    @Test
    void q1508FirstExample() {
        assertEquals(13, Q1508.rangeSum(new int[] {1, 2, 3, 4}, 4, 1, 5));
    }

    @Test
    void q1508SecondExample() {
        assertEquals(6, Q1508.rangeSum(new int[] {1, 2, 3, 4}, 4, 3, 4));
    }

    @Test
    void q1508ThirdExample() {
        assertEquals(50, Q1508.rangeSum(new int[] {1, 2, 3, 4}, 4, 1, 10));
    }

    @Test
    void q2812FirstExample() {
        assertEquals(0, Q2812.maximumSafenessFactor(List.of(
                List.of(1, 0, 0), List.of(0, 0, 0), List.of(0, 0, 1))));
    }

    @Test
    void q2812SecondExample() {
        assertEquals(2, Q2812.maximumSafenessFactor(List.of(
                List.of(0, 0, 1), List.of(0, 0, 0), List.of(0, 0, 0))));
    }

    @Test
    void q2812ThirdExample() {
        assertEquals(2, Q2812.maximumSafenessFactor(List.of(
                List.of(0, 0, 0, 1), List.of(0, 0, 0, 0), List.of(0, 0, 0, 0), List.of(1, 0, 0, 0))));
    }

    @Test
    void q2812ThiefInTheCentre() {
        assertEquals(1, Q2812.maximumSafenessFactor(List.of(
                List.of(0, 0, 0), List.of(0, 1, 0), List.of(0, 0, 0))));
    }
}
