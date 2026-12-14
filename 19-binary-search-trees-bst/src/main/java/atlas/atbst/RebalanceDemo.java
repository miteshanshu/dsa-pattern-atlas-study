package atlas.atbst;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Prints the eighteenth row's lesson readings and both practice problems. */
public final class RebalanceDemo {

    private RebalanceDemo() {
    }

    private static void fill(BstNode node, List<Integer> out, boolean pre) {
        if (node == null) {
            return;
        }
        if (pre) {
            out.add(node.value);
        }
        fill(node.left, out, pre);
        if (!pre) {
            out.add(node.value);
        }
        fill(node.right, out, pre);
    }

    private static void fillPost(BstNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        fillPost(node.left, out);
        fillPost(node.right, out);
        out.add(node.value);
    }

    private static int[] postorderOf(BstNode node) {
        List<Integer> out = new ArrayList<>();
        fillPost(node, out);
        int[] values = new int[out.size()];
        for (int i = 0; i < values.length; i++) {
            values[i] = out.get(i);
        }
        return values;
    }

    private static int[] orderOf(BstNode node, boolean pre) {
        List<Integer> out = new ArrayList<>();
        fill(node, out, pre);
        int[] values = new int[out.size()];
        for (int i = 0; i < values.length; i++) {
            values[i] = out.get(i);
        }
        return values;
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        BstNode chain = BstEngine.of(1, 2, 3, 4, 5, 6, 7).root();
        BstRebalance rebalance = BstRebalance.of(chain);
        BstNode balanced = rebalance.rebalance();
        System.out.println("chain height before " + BstBalanced.height(chain)
                + " after " + BstBalanced.height(balanced) + " balanced " + BstBalanced.balanced(balanced));
        System.out.println("chain order " + rebalance.orderValues());
        System.out.println("chain nodes " + rebalance.nodes() + " calls " + rebalance.calls());
        System.out.println("chain preorder " + Arrays.toString(orderOf(balanced, true)));

        BstNode lesson = BstEngine.of(50, 30, 70, 20, 40, 60, 80).root();
        BstRebalance lessonRebalance = BstRebalance.of(lesson);
        BstNode lessonBalanced = lessonRebalance.rebalance();
        System.out.println("lesson height before " + BstBalanced.height(lesson)
                + " after " + BstBalanced.height(lessonBalanced)
                + " same inorder " + Arrays.equals(orderOf(lesson, false), orderOf(lessonBalanced, false)));
        System.out.println("lesson preorder " + Arrays.toString(orderOf(lessonBalanced, true)));

        BstRebalance empty = BstRebalance.of(null);
        System.out.println("empty root " + empty.rebalance() + " nodes " + empty.nodes()
                + " calls " + empty.calls());

        BstNode q1382 = Q1382.balanceBST(BstEngine.of(1, 2, 3, 4).root());
        System.out.println("1382 preorder " + Arrays.toString(orderOf(q1382, true))
                + " height " + BstBalanced.height(q1382));

        BstNode q889 = Q889.constructFromPrePost(new int[] {1, 2, 4, 5, 3, 6, 7},
                new int[] {4, 5, 2, 6, 7, 3, 1});
        System.out.println("889 preorder " + Arrays.toString(orderOf(q889, true)));
        System.out.println("889 postorder " + Arrays.toString(postorderOf(q889))
                + " height " + BstBalanced.height(q889));
    }
}
