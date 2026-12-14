package atlas.atpre;

import java.util.List;

/** The 18.03 lesson: one tree walked twice, and the two practice problems. */
public final class PreDemo {

    private PreDemo() {
    }

    private static PreNode lesson() {
        return new PreNode(1,
                new PreNode(2, new PreNode(4), new PreNode(5)),
                new PreNode(3, null, new PreNode(6)));
    }

    private static PreNode tree(Integer[] levelOrder) {
        return PreOracle.fromLevelOrder(levelOrder);
    }

    public static void main(String[] args) {
        Preorder walk = new Preorder();
        List<Integer> byRecursion = walk.recursive(lesson());
        System.out.println("lesson: recursive " + byRecursion + " visits " + walk.visits()
                + " depth " + walk.maxDepth());
        List<Integer> byStack = walk.iterative(lesson());
        System.out.println("lesson: iterative " + byStack + " pushes " + walk.pushes()
                + " max stack " + walk.maxStack());
        System.out.println("agree " + byRecursion.equals(byStack));
        System.out.println("144 first -> " + Q144.preorderTraversal(tree(new Integer[] {1, null, 2, 3})));
        System.out.println("144 second -> " + Q144.preorderTraversal(tree(
                new Integer[] {1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9})));
        System.out.println("144 empty -> " + Q144.preorderTraversal(null));
        System.out.println("144 single -> " + Q144.preorderTraversal(tree(new Integer[] {1})));
        System.out.println("257 first -> " + Q257.binaryTreePaths(tree(new Integer[] {1, 2, 3, null, 5})));
        System.out.println("257 single -> " + Q257.binaryTreePaths(tree(new Integer[] {1})));
        System.out.println("oracle -> " + PreOracle.preorder(PreOracle.slots(lesson())));
    }
}
