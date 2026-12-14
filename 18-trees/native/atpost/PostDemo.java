package atlas.atpost;

import java.util.ArrayList;
import java.util.List;

/** The 18.05 lesson: one tree walked three ways, and the two practice problems. */
public final class PostDemo {

    private PostDemo() {
    }

    private static PostNode lesson() {
        return new PostNode(1,
                new PostNode(2, new PostNode(4), new PostNode(5)),
                new PostNode(3, null, new PostNode(6)));
    }

    private static List<String> levelOrder(PostNode root) {
        List<String> out = new ArrayList<>();
        List<PostNode> queue = new ArrayList<>();
        if (root != null) {
            queue.add(root);
        }
        for (int at = 0; at < queue.size(); at++) {
            PostNode node = queue.get(at);
            out.add(Integer.toString(node.value));
            if (node.left != null) {
                queue.add(node.left);
            }
            if (node.right != null) {
                queue.add(node.right);
            }
        }
        return out;
    }

    public static void main(String[] args) {
        Postorder walk = new Postorder();
        List<Integer> byRecursion = walk.recursive(lesson());
        System.out.println("lesson: recursive " + byRecursion + " visits " + walk.visits()
                + " depth " + walk.maxDepth());
        List<Integer> byOne = walk.oneStack(lesson());
        System.out.println("lesson: one stack " + byOne + " pushes " + walk.pushes()
                + " max stack " + walk.maxStack());
        List<Integer> byTwo = walk.twoStacks(lesson());
        System.out.println("lesson: two stacks " + byTwo + " pushes " + walk.pushes()
                + " and " + walk.pushesSecond() + " max stack " + walk.maxStack());
        System.out.println("agree " + (byRecursion.equals(byOne) && byOne.equals(byTwo)));
        System.out.println("872 first -> " + Q872.leafSimilar(
                PostOracle.fromLevelOrder(new Integer[] {3, 5, 1, 6, 2, 9, 8, null, null, 7, 4}),
                PostOracle.fromLevelOrder(new Integer[] {3, 5, 1, 6, 7, 4, 2, null, null, null, null, null, null, 9, 8})));
        System.out.println("872 second -> " + Q872.leafSimilar(
                PostOracle.fromLevelOrder(new Integer[] {1, 2, 3}),
                PostOracle.fromLevelOrder(new Integer[] {1, 3, 2})));
        System.out.println("1325 first -> " + levelOrder(Q1325.removeLeafNodes(
                PostOracle.fromLevelOrder(new Integer[] {1, 2, 3, 2, null, 2, 4}), 2)));
        System.out.println("1325 second -> " + levelOrder(Q1325.removeLeafNodes(
                PostOracle.fromLevelOrder(new Integer[] {1, 3, 3, 3, 2}), 3)));
        System.out.println("oracle -> " + PostOracle.postorder(new Integer[] {1, 2, 3, 4, 5, null, 6}));
    }
}
