package atlas.atbst;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Prints the seventeenth row's lesson readings and both practice problems. */
public final class BalancedDemo {

    private BalancedDemo() {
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
        int[] lesson = {-10, -3, 0, 5, 9};
        BstBalanced lower = BstBalanced.of(lesson);
        BstNode lowTree = lower.build();
        System.out.println("lesson lower preorder " + Arrays.toString(orderOf(lowTree, true)));
        System.out.println("lesson lower inorder " + Arrays.toString(orderOf(lowTree, false)));
        System.out.println("lesson lower calls " + lower.calls() + " nodes " + lower.nodes()
                + " height " + BstBalanced.height(lowTree) + " balanced " + BstBalanced.balanced(lowTree));
        BstBalanced upper = BstBalanced.of(lesson);
        BstNode upTree = upper.buildUpperMiddle();
        System.out.println("lesson upper preorder " + Arrays.toString(orderOf(upTree, true)));
        System.out.println("lesson upper height " + BstBalanced.height(upTree)
                + " balanced " + BstBalanced.balanced(upTree));

        BstNode seven = BstBalanced.of(1, 2, 3, 4, 5, 6, 7).build();
        System.out.println("seven lower preorder " + Arrays.toString(orderOf(seven, true))
                + " height " + BstBalanced.height(seven));
        BstNode sevenUpper = BstBalanced.of(1, 2, 3, 4, 5, 6, 7).buildUpperMiddle();
        System.out.println("seven upper preorder " + Arrays.toString(orderOf(sevenUpper, true))
                + " height " + BstBalanced.height(sevenUpper));

        BstBalanced.FromList list = new BstBalanced.FromList();
        BstNode fromList = list.build(BstBalanced.Chain.of(lesson));
        System.out.println("list preorder " + Arrays.toString(orderOf(fromList, true)) + " calls " + list.calls());
        System.out.println("empty array root " + BstBalanced.of().build()
                + " balanced " + BstBalanced.balanced(null));

        BstNode q108 = Q108.sortedArrayToBST(lesson);
        System.out.println("108 preorder " + Arrays.toString(orderOf(q108, true))
                + " height " + BstBalanced.height(q108));
        BstNode q109 = Q109.sortedListToBST(BstBalanced.Chain.of(lesson));
        System.out.println("109 preorder " + Arrays.toString(orderOf(q109, true))
                + " height " + BstBalanced.height(q109));
    }
}
