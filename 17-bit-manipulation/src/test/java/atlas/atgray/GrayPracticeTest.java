package atlas.atgray;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class GrayPracticeTest {

    private static int[] neighbours(int value) {
        int[] moves = new int[7];
        int found = 0;
        moves[found++] = value ^ 1;
        for (int bit = 1; bit < 7; bit++) {
            boolean belowSet = ((value >>> (bit - 1)) & 1) == 1;
            boolean belowClear = (value & ((1 << (bit - 1)) - 1)) == 0;
            if (belowSet && belowClear) {
                moves[found++] = value ^ (1 << bit);
            }
        }
        return Arrays.copyOf(moves, found);
    }

    private static int[] breadthFirstDistances(int limit) {
        int[] distance = new int[128];
        Arrays.fill(distance, -1);
        distance[0] = 0;
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.add(0);
        while (!queue.isEmpty()) {
            int value = queue.poll();
            for (int next : neighbours(value)) {
                if (next >= 0 && next < 128 && distance[next] < 0) {
                    distance[next] = distance[value] + 1;
                    queue.add(next);
                }
            }
        }
        return Arrays.copyOf(distance, limit + 1);
    }

    @Test
    void official89Examples() {
        assertArrayEquals(new int[] {0, 1, 3, 2}, Q89.grayCode(2));
        assertArrayEquals(new int[] {0, 1}, Q89.grayCode(1));
    }

    @Test
    void everyWidthOf89IsAValidSequence() {
        for (int bits = 1; bits <= 12; bits++) {
            int[] codes = Q89.grayCode(bits);
            assertEquals(1 << bits, codes.length, "bits " + bits);
            assertTrue(GrayOracle.valid(codes, bits), "bits " + bits);
        }
    }

    @Test
    void official89RefusesAWidthOutsideItsRange() {
        assertThrows(IllegalArgumentException.class, () -> Q89.grayCode(0));
        assertThrows(IllegalArgumentException.class, () -> Q89.grayCode(17));
    }

    @Test
    void official1611Examples() {
        assertEquals(2, Q1611.minimumOneBitOperations(3));
        assertEquals(4, Q1611.minimumOneBitOperations(6));
    }

    @Test
    void q1611AgreesWithASearchOverTheMoves() {
        int[] distances = breadthFirstDistances(63);
        for (int value = 0; value <= 63; value++) {
            assertEquals(distances[value], Q1611.minimumOneBitOperations(value), "value " + value);
        }
    }

    @Test
    void q1611IsTheDecodeOfItsInput() {
        for (int value = 0; value <= 4096; value++) {
            assertEquals(GrayWalk.decode(value), Q1611.minimumOneBitOperations(value), "value " + value);
        }
    }

    @Test
    void aNegativeInputIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> Q1611.minimumOneBitOperations(-1));
        assertThrows(IllegalArgumentException.class, () -> Q1611.minimumOneBitOperations(-1024));
    }
}
