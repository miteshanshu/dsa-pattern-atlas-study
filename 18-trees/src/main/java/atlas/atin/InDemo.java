package atlas.atin;

import java.util.ArrayList;
import java.util.List;

/** The 18.04 lesson: one tree walked three ways, and the two practice problems. */
public final class InDemo {

    private InDemo() {
    }

    private static InNode lesson() {
        return new InNode(1,
                new InNode(2, new InNode(4), new InNode(5)),
                new InNode(3, null, new InNode(6)));
    }

    public static void main(String[] args) {
        Inorder walk = new Inorder();
        List<Integer> byRecursion = walk.recursive(lesson());
        System.out.println("lesson: recursive " + byRecursion + " visits " + walk.visits()
                + " depth " + walk.maxDepth());
        List<Integer> byStack = walk.iterative(lesson());
        System.out.println("lesson: iterative " + byStack + " pushes " + walk.pushes()
                + " max stack " + walk.maxStack());
        List<Integer> byThread = walk.morris(lesson());
        System.out.println("lesson: morris " + byThread + " threads " + walk.threadsMade()
                + " removed " + walk.threadsRemoved());
        System.out.println("agree " + (byRecursion.equals(byStack) && byStack.equals(byThread)));
        System.out.println("94 first -> " + Q94.inorderTraversal(InOracle.fromLevelOrder(new Integer[] {1, null, 2, 3})));
        System.out.println("94 second -> " + Q94.inorderTraversal(InOracle.fromLevelOrder(
                new Integer[] {1, 2, 3, 4, 5, null, 8, null, null, 6, 7, 9})));
        System.out.println("94 empty -> " + Q94.inorderTraversal(null));
        System.out.println("94 single -> " + Q94.inorderTraversal(new InNode(1)));
        Q173 iterator = new Q173(InOracle.fromLevelOrder(new Integer[] {7, 3, 15, null, null, 9, 20}));
        List<String> seen = new ArrayList<>();
        while (iterator.hasNext()) {
            seen.add(Integer.toString(iterator.next()));
        }
        System.out.println("173 first -> " + seen + " then hasNext " + iterator.hasNext());
        Q173 empty = new Q173(null);
        System.out.println("173 empty -> hasNext " + empty.hasNext());
        System.out.println("oracle -> " + InOracle.inorder(new Integer[] {1, 2, 3, 4, 5, null, 6}));
    }
}
