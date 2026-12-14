package atlas.atbst;

import java.util.Arrays;

/** Prints the third row's counters: the descent of an insert and the shape an order builds. */
public final class InsertDemo {

    private InsertDemo() {
    }

    public static void main(String[] args) {
        BstInsert insert = new BstInsert();
        int[] lesson = new int[] {50, 30, 70, 20, 40, 60, 80};
        BstNode root = insert.build(lesson);
        System.out.println("lesson order " + Arrays.toString(BstEngine.wrapping(root).inorder()));
        System.out.println("lesson nodes " + BstEngine.wrapping(root).size() + " height " + BstEngine.wrapping(root).height());
        System.out.println("lesson insert steps " + insert.stepsFor(lesson));
        System.out.println("path to 90 " + Arrays.toString(insert.pathTo(root, 90)));
        BstNode withNinety = insert.insert(root, 90);
        System.out.println("after 90 order " + Arrays.toString(BstEngine.wrapping(withNinety).inorder()));
        System.out.println("after 90 height " + BstEngine.wrapping(withNinety).height());
        System.out.println("path to 10 " + Arrays.toString(insert.pathTo(root, 10)));
        BstNode withTen = insert.insert(root, 10);
        System.out.println("after 10 height " + BstEngine.wrapping(withTen).height());

        int[] sorted = new int[] {1, 2, 3, 4, 5, 6, 7};
        BstNode chain = insert.build(sorted);
        System.out.println("sorted height " + BstEngine.wrapping(chain).height() + " steps " + insert.stepsFor(sorted));
        int[] mixed = new int[] {4, 2, 6, 1, 3, 5, 7};
        BstNode shallow = insert.build(mixed);
        System.out.println("mixed height " + BstEngine.wrapping(shallow).height() + " steps " + insert.stepsFor(mixed));

        BstInsert recursion = new BstInsert();
        BstNode viaRecursion = null;
        for (int value : lesson) {
            viaRecursion = recursion.insertRecursive(viaRecursion, value);
        }
        System.out.println("recursive order " + Arrays.toString(BstEngine.wrapping(viaRecursion).inorder()));
        System.out.println("recursive height " + BstEngine.wrapping(viaRecursion).height() + " steps " + recursion.steps());
        BstInsert duplicate = new BstInsert();
        BstNode same = duplicate.build(new int[] {50, 50, 30});
        System.out.println("duplicate order " + Arrays.toString(BstEngine.wrapping(same).inorder()) + " size " + BstEngine.wrapping(same).size());
        System.out.println("empty insert " + Arrays.toString(BstNode.toQueue(insert.insert(null, 7))));

        System.out.println("701 first " + Arrays.toString(BstNode.toQueue(Q701.insertIntoBST(BstNode.fromQueue(new Integer[] {4, 2, 7, 1, 3}), 5))));
        System.out.println("701 second " + Arrays.toString(BstNode.toQueue(Q701.insertIntoBST(BstNode.fromQueue(new Integer[] {40, 20, 60, 10, 30, 50, 70}), 25))));
        System.out.println("701 empty " + Arrays.toString(BstNode.toQueue(Q701.insertIntoBST(null, 5))));
        System.out.println("1569 first " + Q1569.numOfWays(new int[] {2, 1, 3}));
        System.out.println("1569 second " + Q1569.numOfWays(new int[] {3, 4, 5, 1, 2}));
        System.out.println("1569 third " + Q1569.numOfWays(new int[] {1, 2, 3}));
        System.out.println("1569 single " + Q1569.numOfWays(new int[] {7}));
    }
}
