package atlas.atgray;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class GrayWalkTest {

    @Test
    void theLessonSequenceRunsZeroOneThreeTwoSixSevenFiveFour() {
        assertArrayEquals(new int[] {0, 1, 3, 2, 6, 7, 5, 4}, GrayWalk.sequence(3));
        assertEquals(new GrayStats(8, 8, 7), GrayWalk.build(3));
    }

    @Test
    void noBitsIsASingleZero() {
        assertArrayEquals(new int[] {0}, GrayWalk.sequence(0));
        assertEquals(new GrayStats(1, 1, 0), GrayWalk.build(0));
    }

    @Test
    void theFirstEightCodesAreTheReflectedTable() {
        int[] expected = {0, 1, 3, 2, 6, 7, 5, 4};
        for (int position = 0; position < expected.length; position++) {
            assertEquals(expected[position], GrayWalk.encode(position), "position " + position);
        }
    }

    @Test
    void decodingUndoesEncodingOnFiveHundredRandomValues() {
        Random random = new Random(1718);
        for (int i = 0; i < 500; i++) {
            int position = random.nextInt(1 << 20);
            assertEquals(position, GrayWalk.decode(GrayWalk.encode(position)), "position " + position);
        }
    }

    @Test
    void encodingUndoesDecodingOnFiveHundredRandomCodes() {
        Random random = new Random(8117);
        for (int i = 0; i < 500; i++) {
            int code = random.nextInt(1 << 20);
            assertEquals(code, GrayWalk.encode(GrayWalk.decode(code)), "code " + code);
        }
    }

    @Test
    void theSequenceMatchesTheReflectedBuildUpToTenBits() {
        for (int bits = 0; bits <= 10; bits++) {
            assertArrayEquals(GrayOracle.sequence(bits), GrayWalk.sequence(bits), "bits " + bits);
        }
    }

    @Test
    void everyNeighbourIncludingTheWrapDiffersByOneBit() {
        for (int bits = 1; bits <= 10; bits++) {
            int[] codes = GrayWalk.sequence(bits);
            for (int i = 0; i < codes.length; i++) {
                assertTrue(GrayWalk.oneBitApart(codes[i], codes[(i + 1) % codes.length]), "bits " + bits + " at " + i);
            }
        }
    }

    @Test
    void oneBitApartRefusesEqualAndTwoBitPairs() {
        assertTrue(GrayWalk.oneBitApart(5, 4));
        assertTrue(GrayWalk.oneBitApart(0, 1));
        assertFalse(GrayWalk.oneBitApart(0, 0));
        assertFalse(GrayWalk.oneBitApart(5, 6));
        assertFalse(GrayWalk.oneBitApart(0, 3));
    }

    @Test
    void aNegativeValueAndAnImpossibleWidthAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> GrayWalk.encode(-1));
        assertThrows(IllegalArgumentException.class, () -> GrayWalk.decode(-1));
        assertThrows(IllegalArgumentException.class, () -> GrayWalk.sequence(-1));
        assertThrows(IllegalArgumentException.class, () -> GrayWalk.sequence(31));
        assertThrows(IllegalArgumentException.class, () -> GrayOracle.sequence(-1));
        assertThrows(IllegalArgumentException.class, () -> GrayOracle.sequence(31));
    }
}
