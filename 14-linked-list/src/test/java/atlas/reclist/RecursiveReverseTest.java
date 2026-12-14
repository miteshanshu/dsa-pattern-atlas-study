package atlas.reclist;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class RecursiveReverseTest {

    private static RecursiveReverse five() {
        return RecursiveReverse.of(3, 1, 4, 1, 5);
    }

    @Test
    void buildsFiveNodesInOrder() {
        RecursiveReverse list = five();
        assertEquals(5, list.size());
        assertArrayEquals(new int[] {3, 1, 4, 1, 5}, list.toArray());
    }

    @Test
    void reverseOfFiveNodes() {
        RecursiveReverse list = five();
        assertArrayEquals(new int[] {5, 1, 4, 1, 3}, RecNodeArray.toArray(list.reverse()));
        assertEquals(5, list.size());
    }

    @Test
    void reverseCostsOneCallPerNodeAndTwoWritesForAllButTheLast() {
        RecursiveReverse list = five();
        list.resetCounters();
        list.reverse();
        assertEquals(5, list.calls());
        assertEquals(8, list.writes());
        assertEquals(5, list.maxDepth());
    }

    @Test
    void reverseOfASingleNodeMakesOneCallAndNoWrite() {
        RecursiveReverse list = RecursiveReverse.of(7);
        list.resetCounters();
        assertArrayEquals(new int[] {7}, RecNodeArray.toArray(list.reverse()));
        assertEquals(1, list.calls());
        assertEquals(0, list.writes());
        assertEquals(1, list.maxDepth());
        assertNull(list.head().next);
    }

    @Test
    void reverseOfTheEmptyChainMakesOneCall() {
        RecursiveReverse list = new RecursiveReverse();
        list.resetCounters();
        assertNull(list.reverse());
        assertEquals(1, list.calls());
        assertEquals(0, list.writes());
        assertEquals(1, list.maxDepth());
    }

    @Test
    void reverseTwiceRestoresTheChain() {
        RecursiveReverse list = five();
        list.reverse();
        assertArrayEquals(new int[] {3, 1, 4, 1, 5}, RecNodeArray.toArray(list.reverse()));
    }

    @Test
    void theAccumulatorFormWritesOncePerNodeAndMakesOneMoreCall() {
        RecursiveReverse list = five();
        list.resetCounters();
        assertArrayEquals(new int[] {5, 1, 4, 1, 3}, RecNodeArray.toArray(list.reverseWithAccumulator()));
        assertEquals(6, list.calls());
        assertEquals(5, list.writes());
        assertEquals(6, list.maxDepth());
    }

    @Test
    void firstKOfTwo() {
        RecursiveReverse list = five();
        list.resetCounters();
        assertArrayEquals(new int[] {1, 3, 4, 1, 5}, RecNodeArray.toArray(list.reverseFirstK(2)));
        assertEquals(2, list.calls());
        assertEquals(2, list.writes());
        assertEquals(2, list.maxDepth());
    }

    @Test
    void firstKOfZeroAndOneChangeNothing() {
        RecursiveReverse zero = five();
        zero.resetCounters();
        assertArrayEquals(new int[] {3, 1, 4, 1, 5}, RecNodeArray.toArray(zero.reverseFirstK(0)));
        assertEquals(1, zero.calls());
        assertEquals(0, zero.writes());
        RecursiveReverse one = five();
        one.resetCounters();
        assertArrayEquals(new int[] {3, 1, 4, 1, 5}, RecNodeArray.toArray(one.reverseFirstK(1)));
        assertEquals(1, one.calls());
        assertEquals(0, one.writes());
    }

    @Test
    void firstKLargerThanTheChainReversesTheWholeChain() {
        RecursiveReverse list = five();
        list.resetCounters();
        assertArrayEquals(new int[] {5, 1, 4, 1, 3}, RecNodeArray.toArray(list.reverseFirstK(9)));
        assertEquals(5, list.calls());
        assertEquals(8, list.writes());
    }

    @Test
    void firstKRefusesANegativeCount() {
        assertThrows(IllegalArgumentException.class, () -> five().reverseFirstK(-1));
    }

    @Test
    void everyFormAgreesWithAnArrayOnRandomChains() {
        Random random = new Random(1408);
        for (int round = 0; round < 300; round++) {
            int length = random.nextInt(9);
            int[] values = new int[length];
            for (int i = 0; i < length; i++) values[i] = random.nextInt(20);
            assertArrayEquals(RecursiveOracle.reversed(values), RecNodeArray.toArray(RecursiveReverse.of(values).reverse()));
            assertArrayEquals(RecursiveOracle.reversed(values), RecNodeArray.toArray(RecursiveReverse.of(values).reverseWithAccumulator()));
            int k = random.nextInt(length + 3);
            assertArrayEquals(RecursiveOracle.reversedFirstK(values, k), RecNodeArray.toArray(RecursiveReverse.of(values).reverseFirstK(k)));
        }
    }

    @Test
    void aReversedChainEndsOnNothing() {
        RecursiveReverse list = five();
        RecNode node = list.reverse();
        int count = 1;
        while (node.next != null) {
            node = node.next;
            count++;
        }
        assertEquals(5, count);
        assertEquals(3, node.value);
    }

    @Test
    void theStackDepthIsTheChainLength() {
        RecursiveReverse list = RecursiveReverse.of(1, 2, 3, 4, 5, 6, 7);
        list.resetCounters();
        list.reverse();
        assertEquals(7, list.maxDepth());
        assertEquals(7, list.calls());
        assertEquals(12, list.writes());
    }

    @Test
    void theAccumulatorFormDoesNotSaveStackInJava() {
        RecursiveReverse list = RecursiveReverse.of(1, 2, 3, 4, 5, 6, 7);
        list.resetCounters();
        list.reverseWithAccumulator();
        assertEquals(8, list.maxDepth());
        assertEquals(8, list.calls());
        assertEquals(7, list.writes());
    }
}
