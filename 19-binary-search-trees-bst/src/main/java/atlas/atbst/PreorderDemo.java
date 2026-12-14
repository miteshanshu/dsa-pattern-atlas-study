package atlas.atbst;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Prints the sixteenth row's lesson readings and both practice problems. */
public final class PreorderDemo {

    private PreorderDemo() {
    }

    private static int[] inorderOf(BstNode node) {
        List<Integer> out = new ArrayList<>();
        fill(node, out);
        int[] values = new int[out.size()];
        for (int i = 0; i < values.length; i++) {
            values[i] = out.get(i);
        }
        return values;
    }

    private static void fill(BstNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        fill(node.left, out);
        out.add(node.value);
        fill(node.right, out);
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[] preorder = {50, 30, 20, 40, 70, 60, 80};
        BstPreorder builder = BstPreorder.of(preorder);
        BstNode root = builder.build();
        System.out.println("lesson inorder " + Arrays.toString(inorderOf(root)));
        System.out.println("lesson calls " + builder.calls() + " bound checks " + builder.boundChecks()
                + " size " + builder.size());
        BstPreorder.Naive naive = new BstPreorder.Naive(preorder);
        System.out.println("naive comparisons " + naive.comparisons() + " height " + naive.height());

        BstPreorder chain = BstPreorder.of(1, 2, 3, 4, 5, 6, 7);
        BstNode chained = chain.build();
        System.out.println("chain inorder " + Arrays.toString(inorderOf(chained)) + " calls " + chain.calls()
                + " bound checks " + chain.boundChecks());
        BstPreorder empty = BstPreorder.of();
        System.out.println("empty root " + empty.build() + " calls " + empty.calls()
                + " bound checks " + empty.boundChecks());

        BstNode q1008 = Q1008.bstFromPreorder(new int[] {8, 5, 1, 7, 10, 12});
        System.out.println("1008 inorder " + Arrays.toString(inorderOf(q1008)));
        BstNode q105 = Q105.buildTree(new int[] {3, 9, 20, 15, 7}, new int[] {9, 3, 15, 20, 7});
        System.out.println("105 preorder " + Arrays.toString(preorderOf(q105)));
    }

    private static int[] preorderOf(BstNode node) {
        List<Integer> out = new ArrayList<>();
        fillPre(node, out);
        int[] values = new int[out.size()];
        for (int i = 0; i < values.length; i++) {
            values[i] = out.get(i);
        }
        return values;
    }

    private static void fillPre(BstNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        out.add(node.value);
        fillPre(node.left, out);
        fillPre(node.right, out);
    }
}
