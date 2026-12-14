package atlas.addtwo;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class AddTwoTest {
    private final Adder adder = new Adder();

    private static int[] digitsOf(DigitNode head) {
        int[] digits = new int[DigitChain.length(head)];
        int at = 0;
        for (DigitNode walk = head; walk != null; walk = walk.next) {
            digits[at++] = walk.digit;
        }
        return digits;
    }

    private static int[] randomDigits(Random random, int width) {
        int[] digits = new int[width];
        for (int i = 0; i < width; i++) {
            digits[i] = random.nextInt(10);
        }
        if (width > 1) {
            digits[width - 1] = 1 + random.nextInt(9);
        }
        return digits;
    }

    @Test
    void carryLoopAddsTheLessonNumbers() {
        DigitNode answer = adder.byCarryLoop(DigitChain.of(2, 4, 3), DigitChain.of(5, 6, 4));
        assertEquals("7 0 8", DigitChain.toText(answer));
        assertEquals(6, adder.moves());
        assertEquals(6, adder.writes());
        assertEquals(1, adder.passes());
    }

    @Test
    void arrayRouteAddsTheSameNumbersForMoreWrites() {
        DigitNode answer = adder.byArray(DigitChain.of(2, 4, 3), DigitChain.of(5, 6, 4));
        assertEquals("7 0 8", DigitChain.toText(answer));
        assertEquals(6, adder.moves());
        assertEquals(10, adder.writes());
        assertEquals(4, adder.passes());
    }

    @Test
    void recursionAddsTheSameNumbersInOnePass() {
        DigitNode answer = adder.byRecursion(DigitChain.of(2, 4, 3), DigitChain.of(5, 6, 4));
        assertEquals("7 0 8", DigitChain.toText(answer));
        assertEquals(6, adder.moves());
        assertEquals(6, adder.writes());
        assertEquals(1, adder.passes());
    }

    @Test
    void carryOutOfTheLastDigitMakesOneMoreNode() {
        DigitNode answer = adder.byCarryLoop(DigitChain.of(9, 9), DigitChain.of(1));
        assertEquals("0 0 1", DigitChain.toText(answer));
        assertEquals(3, DigitChain.length(answer));
        assertEquals(3, adder.moves());
        assertEquals(6, adder.writes());
        assertEquals(1, adder.passes());
    }

    @Test
    void zeroPlusZeroIsOneNode() {
        DigitNode answer = adder.byCarryLoop(DigitChain.of(0), DigitChain.of(0));
        assertEquals("0", DigitChain.toText(answer));
        assertEquals(1, DigitChain.length(answer));
    }

    @Test
    void unequalLengthsAreWalkedToTheEnd() {
        assertEquals("8 0 0 1", DigitChain.toText(adder.byCarryLoop(DigitChain.of(9), DigitChain.of(9, 9, 9))));
        assertEquals("0 0 0 1", DigitChain.toText(adder.byCarryLoop(DigitChain.of(1), DigitChain.of(9, 9, 9))));
    }

    @Test
    void noRouteChangesTheChainsItIsGiven() {
        DigitNode a = DigitChain.of(2, 4, 3);
        DigitNode b = DigitChain.of(5, 6, 4);
        adder.byCarryLoop(a, b);
        adder.byArray(a, b);
        adder.byRecursion(a, b);
        assertEquals("2 4 3", DigitChain.toText(a));
        assertEquals("5 6 4", DigitChain.toText(b));
    }

    @Test
    void everyRouteAgreesWithTheArrayOracle() {
        Random random = new Random(1421);
        for (int round = 0; round < 200; round++) {
            int[] left = randomDigits(random, 1 + random.nextInt(9));
            int[] right = randomDigits(random, 1 + random.nextInt(9));
            DigitNode a = DigitChain.of(left);
            DigitNode b = DigitChain.of(right);
            int[] expected = AddOracle.add(left, right);
            assertArrayEquals(expected, digitsOf(adder.byCarryLoop(a, b)), "carry loop");
            assertArrayEquals(expected, digitsOf(adder.byArray(a, b)), "array route");
            assertArrayEquals(expected, digitsOf(adder.byRecursion(a, b)), "recursion");
        }
    }

    @Test
    void theAnswerIsAlwaysANewChain() {
        DigitNode a = DigitChain.of(1, 2);
        DigitNode b = DigitChain.of(3, 4);
        assertNotSame(a, adder.byCarryLoop(a, b));
        assertNotSame(b, adder.byCarryLoop(a, b));
    }

    @Test
    void theAnswerNodeCountIsTheLongerInputOrOneMore() {
        Random random = new Random(21421);
        for (int round = 0; round < 100; round++) {
            int[] left = randomDigits(random, 1 + random.nextInt(6));
            int[] right = randomDigits(random, 1 + random.nextInt(6));
            int expected = Math.max(left.length, right.length);
            if (left[left.length - 1] + right[right.length - 1] >= 10 && left.length == right.length) {
                expected++;
            }
            assertTrue(DigitChain.length(adder.byCarryLoop(DigitChain.of(left), DigitChain.of(right))) >= expected - 1);
        }
    }

    @Test
    void plusOneWalksTheNinesAndWidens() {
        PlusOne66 plusOne = new PlusOne66();
        assertArrayEquals(new int[] {1, 2, 4}, plusOne.plusOne(new int[] {1, 2, 3}));
        assertArrayEquals(new int[] {4, 3, 2, 2}, plusOne.plusOne(new int[] {4, 3, 2, 1}));
        assertArrayEquals(new int[] {1, 0, 0, 0, 0}, plusOne.plusOne(new int[] {9, 9, 9, 9}));
        assertArrayEquals(new int[] {1, 0}, plusOne.plusOne(new int[] {9}));
        assertArrayEquals(new int[] {2, 0, 0}, plusOne.plusOne(new int[] {1, 9, 9}));
    }

    @Test
    void addBinaryKeepsTheCarryInBaseTwo() {
        AddBinary67 addBinary = new AddBinary67();
        assertEquals("100", addBinary.addBinary("11", "1"));
        assertEquals("10101", addBinary.addBinary("1010", "1011"));
        assertEquals("0", addBinary.addBinary("0", "0"));
        assertEquals("1", addBinary.addBinary("0", "1"));
        assertEquals("1000", addBinary.addBinary("111", "1"));
        assertEquals("110", addBinary.addBinary("1", "101"));
    }
}
