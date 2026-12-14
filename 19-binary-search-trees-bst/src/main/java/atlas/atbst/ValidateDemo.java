package atlas.atbst;

import java.util.Arrays;

/** Prints the sixth row's counters: what each reading visits and what each problem answers. */
public final class ValidateDemo {

    private ValidateDemo() {
    }

    public static void main(String[] args) {
        BstValidate validate = new BstValidate();
        BstNode lesson = new BstInsert().build(new int[] {50, 30, 70, 20, 40, 60, 80});
        System.out.println("lesson bounded " + validate.bounded(lesson) + " visits " + validate.visits());
        validate.reset();
        System.out.println("lesson inorder " + validate.inorder(lesson) + " visits " + validate.visits());
        validate.reset();
        System.out.println("lesson stack " + validate.inorderStack(lesson) + " visits " + validate.visits());

        BstNode wrong = BstNode.fromQueue(new Integer[] {10, 5, 15, null, null, 6, 20});
        BstEngine engine = BstEngine.wrapping(wrong);
        System.out.println("wrong shape children only " + engine.isValidLocal());
        validate.reset();
        System.out.println("wrong shape bounded " + validate.bounded(wrong) + " visits " + validate.visits());
        System.out.println("wrong shape violation " + validate.boundedViolation(wrong));
        System.out.println("wrong shape order " + Arrays.toString(engine.inorderOf(wrong)));
        validate.reset();
        System.out.println("wrong shape inorder " + validate.inorder(wrong) + " visits " + validate.visits());
        System.out.println("wrong shape first descent " + validate.inorderViolation(wrong));

        BstNode repeated = BstNode.fromQueue(new Integer[] {10, 10, 15});
        validate.reset();
        System.out.println("repeated bounded " + validate.bounded(repeated) + " visits " + validate.visits());
        System.out.println("repeated violation " + validate.boundedViolation(repeated));
        validate.reset();
        System.out.println("repeated inorder " + validate.inorder(repeated) + " visits " + validate.visits());

        BstNode single = new BstNode(42);
        validate.reset();
        System.out.println("single bounded " + validate.bounded(single) + " visits " + validate.visits());
        validate.reset();
        System.out.println("empty bounded " + validate.bounded(null) + " visits " + validate.visits());
        validate.reset();
        System.out.println("empty stack " + validate.inorderStack(null) + " visits " + validate.visits());

        BstNode firstRange = BstNode.fromQueue(new Integer[] {10, 5, 15, 3, 7, null, 18});
        int[] reads = new int[1];
        System.out.println("938 first " + Q938.rangeSumBST(firstRange, 7, 15, reads) + " reads " + reads[0]);
        BstNode secondRange = BstNode.fromQueue(new Integer[] {10, 5, 15, 3, 7, 13, 18, 1, null, 6});
        reads = new int[1];
        System.out.println("938 second " + Q938.rangeSumBST(secondRange, 6, 10, reads) + " reads " + reads[0]);
        System.out.println("938 whole first " + Q938.rangeSumEverywhere(firstRange, 7, 15));

        System.out.println("99 first " + Arrays.toString(BstNode.toQueue(
                Q99.recoverTree(BstNode.fromQueue(new Integer[] {1, 3, null, null, 2})))));
        System.out.println("99 second " + Arrays.toString(BstNode.toQueue(
                Q99.recoverTree(BstNode.fromQueue(new Integer[] {3, 1, 4, null, null, 2})))));
    }
}
