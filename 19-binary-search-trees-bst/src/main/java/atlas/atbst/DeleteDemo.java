package atlas.atbst;

import java.util.Arrays;

/** Prints the fourth row's counters: what each shape of removal costs and what it leaves. */
public final class DeleteDemo {

    private DeleteDemo() {
    }

    private static int[] order(BstNode root) {
        return BstEngine.wrapping(root).inorder();
    }

    public static void main(String[] args) {
        BstDelete delete = new BstDelete();
        int[] lesson = new int[] {50, 30, 70, 20, 40, 60, 80};

        BstNode tree = new BstInsert().build(lesson);
        delete.reset();
        BstNode withoutTwenty = delete.delete(tree, 20);
        System.out.println("remove 20 " + Arrays.toString(order(withoutTwenty)) + " size " + BstEngine.wrapping(withoutTwenty).size() + " steps " + delete.steps() + " replacements " + delete.replacements());

        tree = new BstInsert().build(lesson);
        delete.reset();
        BstNode withoutThirty = delete.delete(tree, 30);
        System.out.println("remove 30 " + Arrays.toString(order(withoutThirty)) + " size " + BstEngine.wrapping(withoutThirty).size() + " steps " + delete.steps() + " replacements " + delete.replacements());

        tree = new BstInsert().build(lesson);
        delete.reset();
        BstNode withoutFifty = delete.delete(tree, 50);
        System.out.println("remove 50 " + Arrays.toString(order(withoutFifty)) + " size " + BstEngine.wrapping(withoutFifty).size() + " steps " + delete.steps() + " replacements " + delete.replacements() + " root " + withoutFifty.value);

        tree = new BstInsert().build(lesson);
        delete.reset();
        BstNode byPredecessor = delete.deleteWithPredecessor(tree, 50);
        System.out.println("predecessor 50 " + Arrays.toString(order(byPredecessor)) + " root " + byPredecessor.value + " steps " + delete.steps());

        tree = new BstInsert().build(lesson);
        delete.reset();
        BstNode missing = delete.delete(tree, 45);
        System.out.println("remove 45 " + Arrays.toString(order(missing)) + " steps " + delete.steps());

        tree = new BstInsert().build(lesson);
        delete.reset();
        System.out.println("successor 50 " + delete.successor(tree, 50) + " steps " + delete.steps());
        delete.reset();
        System.out.println("predecessor 50 " + delete.predecessor(tree, 50) + " steps " + delete.steps());
        delete.reset();
        System.out.println("successor 40 " + delete.successor(tree, 40) + " steps " + delete.steps());

        BstNode single = new BstInsert().build(new int[] {7});
        System.out.println("remove only node " + Arrays.toString(BstNode.toQueue(delete.delete(single, 7))));
        System.out.println("remove from empty " + Arrays.toString(BstNode.toQueue(delete.delete(null, 7))));

        System.out.println("450 first " + Arrays.toString(BstNode.toQueue(Q450.deleteNode(BstNode.fromQueue(new Integer[] {5, 3, 6, 2, 4, null, 7}), 3))));
        System.out.println("450 second " + Arrays.toString(BstNode.toQueue(Q450.deleteNode(BstNode.fromQueue(new Integer[] {5, 3, 6, 2, 4, null, 7}), 0))));
        System.out.println("450 empty " + Arrays.toString(BstNode.toQueue(Q450.deleteNode(null, 0))));
        System.out.println("450 leaf " + Arrays.toString(BstNode.toQueue(Q450.deleteNode(BstNode.fromQueue(new Integer[] {5, 3, 6, 2, 4, null, 7}), 2))));
        System.out.println("2196 first " + Arrays.toString(BstNode.toQueue(Q2196.createBinaryTree(new int[][] {{20, 15, 1}, {20, 17, 0}, {50, 20, 1}, {50, 80, 0}, {80, 19, 1}}))));
        System.out.println("2196 second " + Arrays.toString(BstNode.toQueue(Q2196.createBinaryTree(new int[][] {{1, 2, 1}, {2, 3, 0}, {3, 4, 1}}))));
    }
}
