package atlas.atbtm;

import java.util.List;

/** The 18.19 lesson: one view from below, the view from above for contrast, and the two problems. */
public final class BtmDemo {

    private BtmDemo() {
    }

    private static BtmNode lesson() {
        return new BtmNode(1,
                new BtmNode(2, new BtmNode(4), new BtmNode(5)),
                new BtmNode(3, null, new BtmNode(6)));
    }

    public static void main(String[] args) {
        BtmViews walk = new BtmViews();
        List<Integer> bottom = walk.bottom(lesson());
        System.out.println("lesson: bottom " + bottom + " distances " + walk.distances()
                + " range " + walk.lowest() + ".." + walk.highest() + " visits " + walk.visits());
        System.out.println("lesson: top " + walk.top(lesson()) + " visits " + walk.visits());
        System.out.println("993 first -> " + Q993.isCousins(BtmOracle.fromQueue(new Integer[] {1, 2, 3, 4}), 4, 3));
        System.out.println("993 second -> " + Q993.isCousins(BtmOracle.fromQueue(new Integer[] {1, 2, 3, null, 4, null, 5}), 5, 4));
        System.out.println("993 third -> " + Q993.isCousins(BtmOracle.fromQueue(new Integer[] {1, 2, 3, null, 4}), 2, 3));
        System.out.println("1302 first -> " + Q1302.deepestLeavesSum(BtmOracle.fromQueue(
                new Integer[] {1, 2, 3, 4, 5, null, 6, 7, null, null, null, null, 8})));
        System.out.println("1302 second -> " + Q1302.deepestLeavesSum(BtmOracle.fromQueue(
                new Integer[] {6, 7, 8, 2, 7, 1, 3, 9, null, 1, 4, null, null, null, 5})));
        System.out.println("oracle -> bottom " + BtmOracle.bottom(new Integer[] {1, 2, 3, 4, 5, null, 6})
                + " top " + BtmOracle.top(new Integer[] {1, 2, 3, 4, 5, null, 6})
                + " deepest " + BtmOracle.deepestSum(new Integer[] {1, 2, 3, 4, 5, null, 6}));
    }
}
