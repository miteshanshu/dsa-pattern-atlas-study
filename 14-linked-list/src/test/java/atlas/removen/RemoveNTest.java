package atlas.removen;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RemoveNTest {
    private static final int[] LESSON = {1, 2, 3, 4, 5, 6, 7, 8, 9};
    private static final int[] AFTER = {1, 2, 3, 4, 5, 6, 8, 9};

    @Test
    @DisplayName("the two pass route removes the third node from the end of the lesson chain")
    void twoPassRoute() {
        GapRemover remover = new GapRemover();
        assertArrayEquals(AFTER, RNodeList.values(remover.removeTwoPass(RNodeList.of(LESSON), 3)));
    }

    @Test
    @DisplayName("the gap route removes the same node in one pass")
    void gapRoute() {
        GapRemover remover = new GapRemover();
        assertArrayEquals(AFTER, RNodeList.values(remover.removeGap(RNodeList.of(LESSON), 3)));
    }

    @Test
    @DisplayName("the two pass route costs fifteen moves and two passes, the gap route sixteen moves and one")
    void costs() {
        GapRemover remover = new GapRemover();
        remover.removeTwoPass(RNodeList.of(LESSON), 3);
        assertEquals(15, remover.moves());
        assertEquals(1, remover.writes());
        assertEquals(2, remover.passes());
        remover.removeGap(RNodeList.of(LESSON), 3);
        assertEquals(16, remover.moves());
        assertEquals(1, remover.writes());
        assertEquals(1, remover.passes());
    }

    @Test
    @DisplayName("a gap as wide as the chain removes the head")
    void headRemoval() {
        GapRemover remover = new GapRemover();
        assertArrayEquals(new int[]{2, 3}, RNodeList.values(remover.removeGap(RNodeList.of(1, 2, 3), 3)));
        assertEquals(4, remover.moves());
        assertEquals(1, remover.writes());
    }

    @Test
    @DisplayName("a gap of one removes the last node")
    void tailRemoval() {
        GapRemover remover = new GapRemover();
        assertArrayEquals(new int[]{1, 2, 3}, RNodeList.values(remover.removeGap(RNodeList.of(1, 2, 3, 4), 1)));
        assertEquals(8, remover.moves());
    }

    @Test
    @DisplayName("a single node chain becomes empty")
    void singleNode() {
        GapRemover remover = new GapRemover();
        assertEquals(0, RNodeList.size(remover.removeGap(RNodeList.of(7), 1)));
    }

    @Test
    @DisplayName("copying the values out answers the same chain and writes one node per survivor")
    void byValuesRoute() {
        GapRemover remover = new GapRemover();
        assertArrayEquals(AFTER, RNodeList.values(remover.removeByValues(RNodeList.of(LESSON), 3)));
        assertEquals(8, remover.writes());
        assertEquals(9, remover.moves());
    }

    @Test
    @DisplayName("all three routes agree with the array reference on two hundred random chains")
    void agreement() {
        Random random = new Random(1415);
        for (int round = 0; round < 200; round++) {
            int length = 1 + random.nextInt(12);
            int[] values = new int[length];
            for (int i = 0; i < length; i++) {
                values[i] = random.nextInt(6);
            }
            int n = 1 + random.nextInt(length);
            int[] expected = RemoveNOracle.removedValues(RNodeList.of(values), n);
            assertArrayEquals(expected, RNodeList.values(new GapRemover().removeTwoPass(RNodeList.of(values), n)));
            assertArrayEquals(expected, RNodeList.values(new GapRemover().removeGap(RNodeList.of(values), n)));
            assertArrayEquals(expected, RNodeList.values(new GapRemover().removeByValues(RNodeList.of(values), n)));
        }
    }

    @Test
    @DisplayName("equal values are counted as nodes, so the second from the end is the node after the last two")
    void duplicateValues() {
        GapRemover remover = new GapRemover();
        assertArrayEquals(new int[]{1, 2, 1, 1}, RNodeList.values(remover.removeGap(RNodeList.of(1, 2, 1, 2, 1), 2)));
    }

    @Test
    @DisplayName("a two node chain loses its last node, then its head")
    void twoNodeChain() {
        GapRemover remover = new GapRemover();
        assertArrayEquals(new int[]{4}, RNodeList.values(remover.removeGap(RNodeList.of(4, 5), 1)));
        assertArrayEquals(new int[]{5}, RNodeList.values(remover.removeGap(RNodeList.of(4, 5), 2)));
    }
}
