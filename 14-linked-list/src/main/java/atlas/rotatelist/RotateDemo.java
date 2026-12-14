package atlas.rotatelist;

import java.util.Arrays;

/** Prints the rotate lesson's measured numbers and the official examples of its two problems. */
public final class RotateDemo {
    public static void main(String[] args) {
        int[] seven = {1, 2, 3, 4, 5, 6, 7};
        Rotator circular = new Rotator();
        System.out.println("seven nodes, k three " + TNodeList.text(circular.byCircular(TNodeList.of(seven), 3)) + " moves=" + circular.moves() + " writes=" + circular.writes() + " passes=" + circular.passes());
        Rotator array = new Rotator();
        System.out.println("array route " + TNodeList.text(array.byArray(TNodeList.of(seven), 3)) + " moves=" + array.moves() + " writes=" + array.writes() + " passes=" + array.passes());
        Rotator reversals = new Rotator();
        System.out.println("reversal route " + TNodeList.text(reversals.byReversals(TNodeList.of(seven), 3)) + " moves=" + reversals.moves() + " writes=" + reversals.writes() + " passes=" + reversals.passes());
        Rotator one = new Rotator();
        System.out.println("seven nodes, k one " + TNodeList.text(one.byCircular(TNodeList.of(seven), 1)) + " moves=" + one.moves() + " writes=" + one.writes());
        Rotator whole = new Rotator();
        System.out.println("k seven " + TNodeList.text(whole.byCircular(TNodeList.of(seven), 7)) + " moves=" + whole.moves() + " writes=" + whole.writes());
        Rotator big = new Rotator();
        System.out.println("k nine " + TNodeList.text(big.byCircular(TNodeList.of(seven), 9)) + " moves=" + big.moves() + " writes=" + big.writes());
        Rotator zero = new Rotator();
        System.out.println("k zero " + TNodeList.text(zero.byCircular(TNodeList.of(seven), 0)) + " moves=" + zero.moves() + " writes=" + zero.writes());
        Rotator single = new Rotator();
        System.out.println("single node " + TNodeList.text(single.byCircular(TNodeList.of(9), 4)) + " moves=" + single.moves() + " writes=" + single.writes());
        Rotator two = new Rotator();
        System.out.println("two nodes, k one " + TNodeList.text(two.byCircular(TNodeList.of(1, 2), 1)) + " moves=" + two.moves() + " writes=" + two.writes());
        Rotator negative = new Rotator();
        System.out.println("k minus one " + TNodeList.text(negative.byCircular(TNodeList.of(seven), -1)) + " moves=" + negative.moves() + " writes=" + negative.writes());
        Similarity2946 similar = new Similarity2946();
        System.out.println("2946 example one " + similar.areSimilar(new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}, 4));
        System.out.println("2946 example two " + similar.areSimilar(new int[][] {{1, 2, 1, 2}, {5, 5, 5, 5}, {6, 3, 6, 3}}, 2));
        System.out.println("2946 example three " + similar.areSimilar(new int[][] {{2, 2}, {2, 2}}, 3));
        VisitedSectors1560 visited = new VisitedSectors1560();
        System.out.println("1560 example one " + visited.mostVisited(4, new int[] {1, 3, 1, 2}));
        System.out.println("1560 example two " + visited.mostVisited(2, new int[] {2, 1, 2, 1, 2, 1, 2, 1, 2}));
        System.out.println("1560 example three " + visited.mostVisited(7, new int[] {1, 3, 5, 7}));
        System.out.println("1560 rounds " + Arrays.toString(new int[] {1, 3, 1, 2}));
    }
}
