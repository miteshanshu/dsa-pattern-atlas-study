package atlas.graphs;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TopoSortPracticeTest {
    @Test
    void minimumHeightTreesFollowsTheFirstExample() {
        assertEquals(List.of(1), Q310.findMinHeightTrees(4, new int[][] {{1, 0}, {1, 2}, {1, 3}}));
    }

    @Test
    void minimumHeightTreesFollowsTheSecondExample() {
        assertEquals(List.of(3, 4),
                Q310.findMinHeightTrees(6, new int[][] {{3, 0}, {3, 1}, {3, 2}, {3, 4}, {5, 4}}));
    }

    @Test
    void minimumHeightTreesAnswersASingleNodeAndAPathMiddle() {
        assertEquals(List.of(0), Q310.findMinHeightTrees(1, new int[0][]));
        assertEquals(List.of(1), Q310.findMinHeightTrees(3, new int[][] {{0, 1}, {1, 2}}));
        assertEquals(List.of(1, 2), Q310.findMinHeightTrees(4, new int[][] {{0, 1}, {1, 2}, {2, 3}}));
    }

    @Test
    void minimumHeightTreesRefusesUnusableInput() {
        assertThrows(IllegalArgumentException.class, () -> Q310.findMinHeightTrees(0, new int[0][]));
        assertThrows(IllegalArgumentException.class, () -> Q310.findMinHeightTrees(2, null));
        assertThrows(IllegalArgumentException.class, () -> Q310.findMinHeightTrees(2, new int[][] {{0, 2}}));
    }

    @Test
    void loudAndRichFollowsTheFirstExample() {
        assertArrayEquals(new int[] {5, 5, 2, 5, 4, 5, 6, 7}, Q851.loudAndRich(
                new int[][] {{1, 0}, {2, 1}, {3, 1}, {3, 7}, {4, 3}, {5, 3}, {6, 3}},
                new int[] {3, 2, 5, 4, 6, 1, 7, 0}));
    }

    @Test
    void loudAndRichFollowsTheSecondExample() {
        assertArrayEquals(new int[] {0, 1, 0},
                Q851.loudAndRich(new int[][] {{0, 1}, {0, 2}}, new int[] {1, 0, 2}));
    }

    @Test
    void loudAndRichAnswersEachPersonAloneAndACycleIsRefused() {
        assertArrayEquals(new int[] {0, 1, 2}, Q851.loudAndRich(new int[0][], new int[] {3, 1, 2}));
        assertThrows(IllegalArgumentException.class,
                () -> Q851.loudAndRich(new int[][] {{0, 1}, {1, 0}}, new int[] {1, 2}));
        assertThrows(IllegalArgumentException.class, () -> Q851.loudAndRich(new int[][] {{0, 2}}, new int[] {1}));
    }

    @Test
    void bothPracticeAnswersAgreeWithAKahnOrderOfTheirOwnGraph() {
        int[][] edges = {{0, 1}, {1, 2}, {0, 2}};
        int[] order = TopoSort.kahnOrder(3, edges);
        assertTrue(TopoSort.isOrder(3, edges, order));
        assertEquals(List.of(0, 1), Q310.findMinHeightTrees(2, new int[][] {{0, 1}}));
        assertArrayEquals(new int[] {0, 1, 2}, Q851.loudAndRich(new int[][] {{0, 1}, {1, 2}}, new int[] {2, 1, 0}));
    }
}
