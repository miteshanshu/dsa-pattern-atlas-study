package atlas.atvrt;

import java.util.List;

/** The 18.17 lesson: one tree read by column, and the two problems. */
public final class VrtDemo {

    private VrtDemo() {
    }

    private static VrtNode lesson() {
        return new VrtNode(1,
                new VrtNode(2, new VrtNode(4), new VrtNode(5)),
                new VrtNode(3, null, new VrtNode(6)));
    }

    public static void main(String[] args) {
        Columns walk = new Columns();
        List<List<Integer>> columns = walk.vertical(lesson());
        System.out.println("lesson: vertical " + columns + " visits " + walk.visits() + " levels " + walk.levels()
                + " columns " + walk.lowest() + ".." + walk.highest());
        System.out.println("662 first -> " + Q662.widthOfBinaryTree(VrtOracle.fromSlots(new Integer[] {1, 3, 2, 5, 3, null, 9})));
        System.out.println("662 second -> " + Q662.widthOfBinaryTree(VrtOracle.fromSlots(new Integer[] {1, 3, 2, 5, null, null, 9, 6, null, null, null, null, null, 7})));
        System.out.println("662 third -> " + Q662.widthOfBinaryTree(VrtOracle.fromSlots(new Integer[] {1, 3, 2, 5})));
        System.out.println("958 first -> " + Q958.isCompleteTree(VrtOracle.fromSlots(new Integer[] {1, 2, 3, 4, 5, 6})));
        System.out.println("958 second -> " + Q958.isCompleteTree(VrtOracle.fromSlots(new Integer[] {1, 2, 3, 4, 5, null, 7})));
        System.out.println("oracle -> vertical " + VrtOracle.vertical(new Integer[] {1, 2, 3, 4, 5, null, 6})
                + " width " + VrtOracle.width(new Integer[] {1, 3, 2, 5, 3, null, 9})
                + " complete " + VrtOracle.complete(new Integer[] {1, 2, 3, 4, 5, 6}));
    }
}
