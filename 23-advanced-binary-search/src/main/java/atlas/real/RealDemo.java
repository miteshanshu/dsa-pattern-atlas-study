package atlas.real;

/** Prints the row's own lesson and both practice problems. */
public final class RealDemo {

    private RealDemo() {
    }

    public static void main(String[] args) {
        int[] row = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.printf("smallest largest gap with nine stations: %.6f%n", RealAnswerSearch.minMaxGap(row, 9));
        System.out.printf("smallest largest gap with one station: %.6f%n",
                RealAnswerSearch.minMaxGap(new int[] {0, 4}, 1));
        System.out.printf("q1515 first: %.6f%n",
                Q1515.getMinDistSum(new int[][] {{0, 1}, {1, 0}, {1, 2}, {2, 1}}));
        System.out.printf("q1515 second: %.6f%n",
                Q1515.getMinDistSum(new int[][] {{1, 1}, {3, 3}}));
        System.out.printf("q3453 first: %.6f%n", Q3453.separateSquares(new int[][] {{0, 0, 1}, {2, 2, 1}}));
        System.out.printf("q3453 second: %.6f%n", Q3453.separateSquares(new int[][] {{0, 0, 2}, {1, 1, 1}}));
    }
}
