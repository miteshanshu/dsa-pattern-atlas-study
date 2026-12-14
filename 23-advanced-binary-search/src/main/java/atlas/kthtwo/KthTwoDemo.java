package atlas.kthtwo;

/** Prints the row's lesson and both practice answers. */
public final class KthTwoDemo {

    private KthTwoDemo() {
    }

    public static void main(String[] args) {
        int[] a = {1, 3};
        int[] b = {2};
        System.out.println("kth of 1,3 and 2 at 2: " + KthTwo.kthElement(a, b, 2));
        System.out.println("kth of 1,3 and 2 at 1: " + KthTwo.kthElement(a, b, 1));
        System.out.println("kth of 1,3 and 2 at 3: " + KthTwo.kthElement(a, b, 3));
        System.out.println("kth of empty and 1 at 1: " + KthTwo.kthElement(new int[0], new int[] {1}, 1));
        System.out.println("q668 first: " + Q668.findKthNumber(3, 3, 5));
        System.out.println("q668 second: " + Q668.findKthNumber(2, 3, 6));
        System.out.println("q2040 first: " + Q2040.kthSmallestProduct(new int[] {2, 5}, new int[] {3, 4}, 2));
        System.out.println("q2040 second: " + Q2040.kthSmallestProduct(new int[] {-4, -2, 0, 3}, new int[] {2, 4}, 6));
        System.out.println("q2040 third: " + Q2040.kthSmallestProduct(new int[] {-2, -1, 0, 1, 2}, new int[] {-3, -1, 2, 4, 5}, 3));
    }
}
