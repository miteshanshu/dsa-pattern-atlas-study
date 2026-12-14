package atlas.atbst;

import java.util.Arrays;

/** Prints the eighth row's counters: what the kth largest costs and what each problem answers. */
public final class LargestDemo {

    private LargestDemo() {
    }

    public static void main(String[] args) {
        BstLargest largest = new BstLargest();
        BstNode lesson = new BstInsert().build(new int[] {50, 30, 70, 20, 40, 60, 80});
        System.out.println("lesson order " + Arrays.toString(BstEngine.wrapping(lesson).inorderOf(lesson)));
        for (int k : new int[] {1, 3, 7}) {
            largest.reset();
            System.out.println("lesson k " + k + " value " + largest.kthLargest(lesson, k) + " visits " + largest.visits()
                    + " pushes " + largest.pushes());
        }
        largest.reset();
        System.out.println("recursive k 4 value " + largest.kthLargestRecursive(lesson, 4) + " visits " + largest.visits());
        largest.reset();
        System.out.println("first three " + Arrays.toString(largest.firstKDescending(lesson, 3)) + " visits " + largest.visits());
        largest.reset();
        System.out.println("sorted k 3 value " + largest.kthLargestBySorting(lesson, 3) + " visits " + largest.visits());

        BstNode chain = new BstInsert().build(new int[] {1, 2, 3, 4, 5, 6, 7});
        largest.reset();
        System.out.println("chain k 1 value " + largest.kthLargest(chain, 1) + " visits " + largest.visits()
                + " pushes " + largest.pushes());
        largest.reset();
        System.out.println("chain k 7 value " + largest.kthLargest(chain, 7) + " visits " + largest.visits());

        System.out.println("k zero " + refused(largest, lesson, 0));
        System.out.println("k eight " + refused(largest, lesson, 8));
        largest.reset();
        System.out.println("empty k 1 " + refused(largest, null, 1) + " visits " + largest.visits());

        BstNode greater = BstNode.fromQueue(new Integer[] {4, 1, 6, 0, 2, 5, 7, null, null, null, 3, null, null, null, 8});
        System.out.println("1038 first " + Arrays.toString(BstNode.toQueue(Q1038.bstToGst(greater))));
        System.out.println("1038 second " + Arrays.toString(BstNode.toQueue(
                Q1038.bstToGst(BstNode.fromQueue(new Integer[] {0, null, 1})))));

        Q703.KthLargest stream = new Q703.KthLargest(3, new int[] {4, 5, 8, 2});
        System.out.println("703 first " + stream.add(3) + " " + stream.add(5) + " " + stream.add(10) + " "
                + stream.add(9) + " " + stream.add(4));
        Q703.KthLargest second = new Q703.KthLargest(4, new int[] {7, 7, 7, 7, 8, 3});
        System.out.println("703 second " + second.add(2) + " " + second.add(10) + " " + second.add(9) + " "
                + second.add(9));
    }

    private static String refused(BstLargest largest, BstNode root, int k) {
        try {
            largest.kthLargest(root, k);
            return "no";
        } catch (IllegalArgumentException expected) {
            return "refused";
        }
    }
}
