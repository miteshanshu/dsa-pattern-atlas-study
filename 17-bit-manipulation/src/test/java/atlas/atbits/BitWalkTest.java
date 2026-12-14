package atlas.atbits;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BitWalkTest {

    private static final BitOp[] OPS = {BitOp.AND, BitOp.OR, BitOp.XOR, BitOp.NOT};
    private static final int[] OPERANDS = {10, 3, 5, 4};

    @Test
    @DisplayName("the lesson chain runs twelve to eight, eleven, fourteen and one")
    void lessonChain() {
        int[] results = BitWalk.run(12, 4, OPS, OPERANDS, new BitStats());
        assertArrayEquals(new int[] {12, 8, 11, 14, 1}, results);
    }

    @Test
    @DisplayName("the lesson reads four steps, sixteen bits and one flip")
    void lessonCounters() {
        BitStats stats = new BitStats();
        BitWalk.run(12, 4, OPS, OPERANDS, stats);
        assertEquals("steps 4 bitsRead 16 flips 1", stats.toString());
    }

    @Test
    @DisplayName("the chain agrees with a bit by bit oracle on five hundred random chains")
    void chainAgreesWithOracle() {
        Random random = new Random(1701);
        BitOp[] all = BitOp.values();
        for (int trial = 0; trial < 500; trial++) {
            int width = 1 + random.nextInt(8);
            int start = random.nextInt(1 << width);
            int steps = 1 + random.nextInt(4);
            BitOp[] ops = new BitOp[steps];
            int[] operands = new int[steps];
            for (int step = 0; step < steps; step++) {
                ops[step] = all[random.nextInt(all.length)];
                operands[step] = ops[step] == BitOp.NOT ? width : random.nextInt(1 << width);
            }
            assertArrayEquals(BitOracle.run(start, width, ops, operands),
                    BitWalk.run(start, width, ops, operands, new BitStats()), "trial " + trial);
        }
    }

    @Test
    @DisplayName("the four operations answer their own truth table")
    void truthTable() {
        assertArrayEquals(new String[] {"0 0 0 0 0", "0 1 0 1 1", "1 0 0 1 1", "1 1 1 1 0"}, TruthTable.rows());
        assertEquals(1, TruthTable.complement(0));
        assertEquals(0, TruthTable.complement(1));
        assertThrows(IllegalArgumentException.class, () -> TruthTable.complement(2));
    }

    @Test
    @DisplayName("a mask is that many ones and the complement stays inside the width")
    void masksAndComplement() {
        assertEquals(15, Bits.mask(4));
        assertEquals(1, Bits.mask(1));
        assertEquals(1, Bits.not(14, 4));
        assertEquals(2, Bits.not(5, 3));
        assertEquals(0, Bits.not(15, 4));
        assertThrows(IllegalArgumentException.class, () -> Bits.mask(0));
        assertThrows(IllegalArgumentException.class, () -> Bits.mask(31));
    }

    @Test
    @DisplayName("a single bit reads true only where it is set")
    void singleBits() {
        assertTrue(Bits.bit(12, 3));
        assertTrue(Bits.bit(12, 2));
        assertFalse(Bits.bit(12, 1));
        assertFalse(Bits.bit(12, 0));
        assertThrows(IllegalArgumentException.class, () -> Bits.bit(1, -1));
        assertThrows(IllegalArgumentException.class, () -> Bits.bit(1, 30));
    }

    @Test
    @DisplayName("a value is written over its width, most significant bit first")
    void textOverAWidth() {
        assertEquals("1100", Bits.text(12, 4));
        assertEquals("0011", Bits.text(3, 4));
        assertEquals("1", Bits.text(1, 1));
        assertThrows(IllegalArgumentException.class, () -> Bits.text(16, 4));
    }

    @Test
    @DisplayName("a chain of no steps answers its start, and the walk refuses what does not fit")
    void chainRefusals() {
        assertArrayEquals(new int[] {5}, BitWalk.run(5, 4, new BitOp[0], new int[0], new BitStats()));
        assertThrows(IllegalArgumentException.class, () -> BitWalk.run(16, 4, OPS, OPERANDS, new BitStats()));
        assertThrows(IllegalArgumentException.class,
                () -> BitWalk.run(1, 4, new BitOp[] {BitOp.AND}, new int[] {16}, new BitStats()));
        assertThrows(IllegalArgumentException.class,
                () -> BitWalk.run(1, 4, new BitOp[] {BitOp.AND}, new int[0], new BitStats()));
        assertThrows(IllegalArgumentException.class, () -> BitWalk.run(1, 4, null, new int[0], new BitStats()));
        assertThrows(IllegalArgumentException.class, () -> BitWalk.run(1, 4, OPS, OPERANDS, null));
        assertThrows(IllegalArgumentException.class,
                () -> BitWalk.run(1, 4, new BitOp[] {null}, new int[] {1}, new BitStats()));
        assertThrows(IllegalArgumentException.class, () -> BitOracle.run(1, 4, null, new int[0]));
        assertThrows(IllegalArgumentException.class, () -> BitOracle.run(16, 4, OPS, OPERANDS));
    }

    @Test
    @DisplayName("a step that changes nothing is not counted as a step")
    void unchangedStepsAreNotCounted() {
        BitStats stats = new BitStats();
        BitWalk.run(3, 2, new BitOp[] {BitOp.OR, BitOp.AND}, new int[] {0, 3}, stats);
        assertEquals(0, stats.steps());
        assertEquals(0, stats.bitsRead());
    }
}
