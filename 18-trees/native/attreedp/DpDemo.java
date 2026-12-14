package atlas.attreedp;

/** The 18.28 lesson: answers that travel up a tree, and the two problems. */
public final class DpDemo {

    private DpDemo() {
    }

    public static void main(String[] args) {
        TreeDp engine = new TreeDp();
        DpNode six = TreeDp.fromSlots(new Integer[] {1, 2, 3, 4, 5, 6});
        System.out.println("lesson: cameras on six nodes " + engine.minCameras(six) + " visits " + engine.visits());
        DpNode wide = TreeDp.fromSlots(new Integer[] {1, 2, 3, 4, 5});
        System.out.println("lesson: cameras on five nodes " + engine.minCameras(wide) + " visits " + engine.visits());
        System.out.println("lesson: cameras on one node " + engine.minCameras(new DpNode(1)) + " visits " + engine.visits());
        System.out.println("lesson: cameras on empty " + engine.minCameras(null));
        System.out.println("lesson: subtree sums " + java.util.Arrays.toString(engine.subtreeSums(six)));
        long product = engine.maxProduct(six);
        System.out.println("lesson: total " + engine.total() + " best product " + product
                + " splits " + engine.splits());
        System.out.println("lesson: one node has no edge, product " + engine.maxProduct(new DpNode(5)) + " splits " + engine.splits());
        System.out.println("968 first -> " + Q968.minCameraCover(TreeDp.fromQueue(new Integer[] {0, 0, null, 0, 0})));
        System.out.println("968 second -> " + Q968.minCameraCover(
                TreeDp.fromQueue(new Integer[] {0, 0, null, 0, null, 0, null, null, 0})));
        System.out.println("1339 first -> " + Q1339.maxProduct(TreeDp.fromSlots(new Integer[] {1, 2, 3, 4, 5, 6})));
        System.out.println("1339 second -> " + Q1339.maxProduct(
                TreeDp.fromQueue(new Integer[] {1, null, 2, 3, 4, null, null, 5, 6})));
    }
}
