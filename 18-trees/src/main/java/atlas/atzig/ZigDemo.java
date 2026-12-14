package atlas.atzig;

import java.util.List;

/** The 18.07 lesson: one tree read in both zigzag forms, and the two practice problems. */
public final class ZigDemo {

    private ZigDemo() {
    }

    private static ZigNode lesson() {
        return new ZigNode(1,
                new ZigNode(2, new ZigNode(4), new ZigNode(5)),
                new ZigNode(3, null, new ZigNode(6)));
    }

    public static void main(String[] args) {
        Zigzag walk = new Zigzag();
        List<List<Integer>> byFlip = walk.byFlip(lesson());
        System.out.println("lesson: by flip " + byFlip + " visits " + walk.visits()
                + " queue max " + walk.queueMax() + " flips " + walk.flips() + " levels " + walk.levels());
        List<List<Integer>> byDepth = walk.byDepth(lesson());
        System.out.println("lesson: by depth " + byDepth + " visits " + walk.visits()
                + " max depth " + walk.maxDepth() + " front inserts " + walk.frontInserts() + " flips " + walk.flips());
        System.out.println("agree " + byFlip.equals(byDepth));
        System.out.println("103 first -> " + Q103.zigzagLevelOrder(ZigOracle.fromSlots(new Integer[] {3, 9, 20, null, null, 15, 7})));
        System.out.println("103 second -> " + Q103.zigzagLevelOrder(ZigOracle.fromSlots(new Integer[] {1})));
        System.out.println("103 empty -> " + Q103.zigzagLevelOrder(null));
        System.out.println("107 first -> " + Q107.levelOrderBottom(ZigOracle.fromSlots(new Integer[] {3, 9, 20, null, null, 15, 7})));
        System.out.println("107 second -> " + Q107.levelOrderBottom(ZigOracle.fromSlots(new Integer[] {1})));
        System.out.println("oracle -> " + ZigOracle.zigzag(new Integer[] {1, 2, 3, 4, 5, null, 6}));
    }
}
