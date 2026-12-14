package atlas.twopointers;

public final class ValidSuffixDemo {
    private ValidSuffixDemo() {}

    public static void main(String[] args) {
        int[] values = {0, 2, 0, 3};
        for (var row : ValidSuffixCount.traceSumAtMost(values, 2)) {
            System.out.printf("right=%d left=%d sum=%d added=%d total=%d%n",
                    row.right(), row.left(), row.sum(), row.added(), row.total());
        }
        System.out.println("sum exactly 2 = " + ValidSuffixCount.sumExactly(values, 2));
        System.out.println("product below 100 = " + ValidSuffixCount.productBelow(new int[] {10, 5, 2, 6}, 100));
        System.out.println("score below 10 = " + ValidSuffixCount.scoreBelow(new int[] {2, 1, 4, 3, 5}, 10));
    }
}
