package atlas.atbst;

import java.util.Arrays;

/** Prints the seventh row's counters: what the kth value costs and what each problem answers. */
public final class KthDemo {

    private KthDemo() {
    }

    public static void main(String[] args) {
        BstKth kth = new BstKth();
        BstNode lesson = new BstInsert().build(new int[] {50, 30, 70, 20, 40, 60, 80});
        System.out.println("lesson order " + Arrays.toString(BstEngine.wrapping(lesson).inorderOf(lesson)));
        for (int k : new int[] {1, 3, 7}) {
            kth.reset();
            System.out.println("lesson k " + k + " value " + kth.kthSmallest(lesson, k) + " visits " + kth.visits()
                    + " pushes " + kth.pushes());
        }
        kth.reset();
        System.out.println("recursive k 4 value " + kth.kthSmallestRecursive(lesson, 4) + " visits " + kth.visits());
        kth.reset();
        System.out.println("first three " + Arrays.toString(kth.firstK(lesson, 3)) + " visits " + kth.visits());
        kth.reset();
        System.out.println("sorted k 3 value " + kth.kthBySorting(lesson, 3) + " visits " + kth.visits());

        BstNode chain = new BstInsert().build(new int[] {1, 2, 3, 4, 5, 6, 7});
        kth.reset();
        System.out.println("chain k 7 value " + kth.kthSmallest(chain, 7) + " visits " + kth.visits());
        kth.reset();
        System.out.println("chain k 1 value " + kth.kthSmallest(chain, 1) + " visits " + kth.visits());

        System.out.println("k zero " + refused(kth, lesson, 0));
        System.out.println("k eight " + refused(kth, lesson, 8));
        kth.reset();
        System.out.println("empty k 1 " + refused(kth, null, 1) + " visits " + kth.visits());

        BstNode twoSum = BstNode.fromQueue(new Integer[] {5, 3, 6, 2, 4, null, 7});
        System.out.println("653 nine " + Q653.findTarget(twoSum, 9));
        System.out.println("653 twenty eight " + Q653.findTarget(twoSum, 28));
        System.out.println("897 first " + Arrays.toString(BstNode.toQueue(Q897.increasingBST(
                BstNode.fromQueue(new Integer[] {5, 3, 6, 2, 4, null, 8, 1, null, null, null, 7, 9})))));
        System.out.println("897 second " + Arrays.toString(BstNode.toQueue(Q897.increasingBST(
                BstNode.fromQueue(new Integer[] {5, 1, 7})))));
    }

    private static String refused(BstKth kth, BstNode root, int k) {
        try {
            kth.kthSmallest(root, k);
            return "no";
        } catch (IllegalArgumentException expected) {
            return "refused";
        }
    }
}
