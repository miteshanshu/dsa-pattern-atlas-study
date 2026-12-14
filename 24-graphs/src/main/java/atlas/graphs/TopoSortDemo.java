package atlas.graphs;

import java.util.Arrays;

/** Prints the row's lesson and both practice problems. */
public final class TopoSortDemo {
    private TopoSortDemo() {
    }

    public static void main(String[] args) {
        int[][] chain = {{0, 1}, {1, 2}, {0, 2}};
        int[][] loop = {{0, 1}, {1, 2}, {2, 0}};
        System.out.println("chain kahn: " + Arrays.toString(TopoSort.kahnOrder(3, chain)));
        System.out.println("chain postorder: " + Arrays.toString(TopoSort.postorderOrder(3, chain)));
        System.out.println("chain is order: " + TopoSort.isOrder(3, chain, TopoSort.kahnOrder(3, chain)));
        System.out.println("loop kahn: " + Arrays.toString(TopoSort.kahnOrder(3, loop)));
        System.out.println("loop postorder: " + Arrays.toString(TopoSort.postorderOrder(3, loop)));
        System.out.println("q310 first: " + Q310.findMinHeightTrees(4, new int[][] {{1, 0}, {1, 2}, {1, 3}}));
        System.out.println("q310 second: " + Q310.findMinHeightTrees(6,
                new int[][] {{3, 0}, {3, 1}, {3, 2}, {3, 4}, {5, 4}}));
        System.out.println("q851 first: " + Arrays.toString(Q851.loudAndRich(
                new int[][] {{1, 0}, {2, 1}, {3, 1}, {3, 7}, {4, 3}, {5, 3}, {6, 3}},
                new int[] {3, 2, 5, 4, 6, 1, 7, 0})));
        System.out.println("q851 second: " + Arrays.toString(Q851.loudAndRich(
                new int[][] {{0, 1}, {0, 2}}, new int[] {1, 0, 2})));
    }
}
