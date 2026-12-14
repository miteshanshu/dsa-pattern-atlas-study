package atlas.atbits;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BitPracticeTest {

    /** The distance counted one position at a time, used as the check on 461. */
    private static int slowDistance(int left, int right) {
        int count = 0;
        for (int position = 0; position < 30; position++) {
            if (((left >> position) & 1) != ((right >> position) & 1)) {
                count++;
            }
        }
        return count;
    }

    /** The complement built from the bits of the number, used as the check on 476. */
    private static int slowComplement(int num) {
        int result = 0;
        int position = 0;
        int held = num;
        while (held != 0) {
            if ((held & 1) == 0) {
                result |= 1 << position;
            }
            held >>= 1;
            position++;
        }
        return result;
    }

    @Test
    @DisplayName("461 answers both of its official examples")
    void hammingOfficial() {
        assertEquals(2, Q461.hammingDistance(1, 4));
        assertEquals(1, Q461.hammingDistance(3, 1));
    }

    @Test
    @DisplayName("461 answers equal numbers, a zero against a one and the widest pair")
    void hammingEdges() {
        assertEquals(0, Q461.hammingDistance(7, 7));
        assertEquals(1, Q461.hammingDistance(0, 1));
        assertEquals(30, Q461.hammingDistance(0, Bits.mask(30)));
        assertThrows(IllegalArgumentException.class, () -> Q461.hammingDistance(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> Q461.hammingDistance(0, -1));
    }

    @Test
    @DisplayName("461 agrees with a position by position count on five hundred random pairs")
    void hammingRandom() {
        Random random = new Random(461);
        for (int trial = 0; trial < 500; trial++) {
            int left = random.nextInt(1 << 20);
            int right = random.nextInt(1 << 20);
            assertEquals(slowDistance(left, right), Q461.hammingDistance(left, right), "trial " + trial);
        }
    }

    @Test
    @DisplayName("476 answers both of its official examples")
    void complementOfficial() {
        assertEquals(2, Q476.findComplement(5));
        assertEquals(0, Q476.findComplement(1));
    }

    @Test
    @DisplayName("476 answers a single bit, an all-ones number and zero")
    void complementEdges() {
        assertEquals(1, Q476.findComplement(2));
        assertEquals(0, Q476.findComplement(7));
        assertEquals(1, Q476.findComplement(0));
        assertThrows(IllegalArgumentException.class, () -> Q476.findComplement(-1));
    }

    @Test
    @DisplayName("476 agrees with a bit by bit complement on five hundred random numbers")
    void complementRandom() {
        Random random = new Random(476);
        for (int trial = 0; trial < 500; trial++) {
            int num = random.nextInt(1 << 20);
            assertEquals(slowComplement(num), Q476.findComplement(num), "trial " + trial);
        }
    }

    @Test
    @DisplayName("the operations answer the values the row's table promises")
    void operationValues() {
        assertEquals(8, BitOp.AND.apply(12, 10));
        assertEquals(14, BitOp.OR.apply(12, 10));
        assertEquals(6, BitOp.XOR.apply(12, 10));
        assertEquals(1, BitOp.NOT.apply(14, 4));
        assertEquals("and", BitOp.AND.label());
    }
}
