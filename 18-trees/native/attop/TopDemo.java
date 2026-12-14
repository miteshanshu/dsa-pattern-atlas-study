package atlas.attop;

import java.util.Collections;
import java.util.List;

/** The 18.18 lesson: two views of one tree, and the two problems. */
public final class TopDemo {

    private TopDemo() {
    }

    private static TopNode lesson() {
        return new TopNode(1,
                new TopNode(2, new TopNode(4), new TopNode(5)),
                new TopNode(3, null, new TopNode(6)));
    }

    public static void main(String[] args) {
        Views walk = new Views();
        List<Integer> top = walk.top(lesson());
        System.out.println("lesson: top " + top + " distances " + walk.lowest() + ".." + walk.highest() + " visits " + walk.visits());
        System.out.println("lesson: bottom " + walk.bottom(lesson()) + " visits " + walk.visits());
        List<Integer> first = Q863.distanceK(TopOracle.fromSlots(new Integer[] {3, 5, 1, 6, 2, 0, 8, null, null, 7, 4}), 5, 2);
        Collections.sort(first);
        System.out.println("863 first -> " + first);
        System.out.println("863 second -> " + Q863.distanceK(TopOracle.fromSlots(new Integer[] {1}), 1, 3));
        System.out.println("1161 first -> " + Q1161.maxLevelSum(TopOracle.fromSlots(new Integer[] {1, 7, 0, 7, -8, null, null})));
        System.out.println("1161 second -> " + Q1161.maxLevelSum(TopOracle.fromSlots(new Integer[] {989, null, 10250, 98693, -89388, null, null, null, -32127})));
        System.out.println("oracle -> top " + TopOracle.top(new Integer[] {1, 2, 3, 4, 5, null, 6})
                + " bottom " + TopOracle.bottom(new Integer[] {1, 2, 3, 4, 5, null, 6})
                + " level " + TopOracle.bestLevel(new Integer[] {1, 7, 0, 7, -8, null, null}));
    }
}
