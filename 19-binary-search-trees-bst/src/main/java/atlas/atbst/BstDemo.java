package atlas.atbst;

import java.util.Arrays;

/** Prints the lesson's counters for the first row of the chapter. */
public final class BstDemo {

    private BstDemo() {
    }

    public static void main(String[] args) {
        BstEngine lesson = BstEngine.of(50, 30, 70, 20, 40, 60, 80);
        lesson.reset();
        int[] order = lesson.inorder();
        System.out.println("lesson values " + Arrays.toString(order) + " reads " + lesson.visits() + " visits");
        System.out.println("lesson nodes " + lesson.size() + " height " + lesson.height());
        lesson.reset();
        System.out.println("lesson smallest " + lesson.min() + " largest " + lesson.max() + " steps " + lesson.steps());
        lesson.reset();
        System.out.println("lesson local " + lesson.isValidLocal() + " reads " + lesson.visits() + " visits");
        lesson.reset();
        System.out.println("lesson bounded " + lesson.isValidBounded() + " violation '" + lesson.firstViolation() + "'");
        lesson.reset();
        System.out.println("lesson finds 40 " + lesson.contains(40) + " steps " + lesson.steps());
        lesson.reset();
        System.out.println("lesson finds 45 " + lesson.contains(45) + " steps " + lesson.steps());

        BstNode wrong = BstNode.fromQueue(new Integer[] {10, 5, 15, null, null, 6, 20});
        BstEngine broken = BstEngine.wrapping(wrong);
        System.out.println("wrong shape " + Arrays.toString(BstNode.toQueue(wrong)));
        broken.reset();
        System.out.println("wrong order " + Arrays.toString(broken.inorder()) + " reads " + broken.visits() + " visits");
        broken.reset();
        System.out.println("wrong local " + broken.isValidLocal() + " reads " + broken.visits() + " visits");
        broken.reset();
        System.out.println("wrong bounded " + broken.isValidBounded());
        System.out.println("wrong violation '" + broken.firstViolation() + "'");
        System.out.println("wrong inversions " + Arrays.toString(broken.inversions()));

        BstEngine equal = BstEngine.wrapping(BstNode.fromQueue(new Integer[] {10, 5, 15, 10, null, null, 20}));
        System.out.println("equal shape " + Arrays.toString(BstNode.toQueue(equal.root())));
        System.out.println("equal local " + equal.isValidLocal() + " bounded " + equal.isValidBounded());
        System.out.println("equal violation '" + equal.firstViolation() + "'");

        BstEngine sum = BstEngine.of(50, 30, 70, 20, 40, 60, 80);
        System.out.println("530 lesson " + Q530.getMinimumDifference(sum.root()));
        System.out.println("530 first example " + Q530.getMinimumDifference(BstNode.fromQueue(new Integer[] {4, 2, 6, 1, 3})));
        System.out.println("530 second example " + Q530.getMinimumDifference(BstNode.fromQueue(new Integer[] {1, 0, 48, null, null, 12, 49})));
        System.out.println("530 two nodes " + Q530.getMinimumDifference(BstNode.fromQueue(new Integer[] {1, null, 3})));

        BstEngine wide = BstEngine.of(50, 30, 70, 20, 40, 60, 80);
        System.out.println("669 lesson " + Arrays.toString(BstNode.toQueue(Q669.trimBST(wide.root(), 30, 60))));
        System.out.println("669 first example " + Arrays.toString(BstNode.toQueue(Q669.trimBST(BstNode.fromQueue(new Integer[] {1, 0, 2}), 1, 2))));
        System.out.println("669 second example " + Arrays.toString(BstNode.toQueue(Q669.trimBST(BstNode.fromQueue(new Integer[] {3, 0, 4, null, 2, null, null, 1}), 1, 3))));
        System.out.println("669 single node kept " + Arrays.toString(BstNode.toQueue(Q669.trimBST(BstNode.fromQueue(new Integer[] {5}), 1, 9))));
        System.out.println("669 single node gone " + Arrays.toString(BstNode.toQueue(Q669.trimBST(BstNode.fromQueue(new Integer[] {5}), 6, 9))));
        BstEngine tight = BstEngine.of(50, 30, 70, 20, 40, 60, 80);
        System.out.println("669 one value " + Arrays.toString(BstNode.toQueue(Q669.trimBST(tight.root(), 40, 40))));
    }
}
