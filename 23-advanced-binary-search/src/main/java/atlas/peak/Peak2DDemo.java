package atlas.peak;

/** Demo for Atlas 23.17: the row's own lesson and both practice problems. */
public final class Peak2DDemo {

    private Peak2DDemo() {
    }

    public static void main(String[] args) {
        print("peak of the two by two", Peak2D.findPeak(new int[][] {{1, 2}, {3, 4}}));
        print("peak of the single row", Peak2D.findPeak(new int[][] {{5, 1, 2}}));
        print("peak of the single cell", Peak2D.findPeak(new int[][] {{7}}));
        print("q1901 first", Q1901.findPeakGrid(new int[][] {{1, 4}, {3, 2}}));
        print("q1901 second", Q1901.findPeakGrid(new int[][] {{10, 20, 15}, {21, 30, 14}, {7, 16, 32}}));
        int[][] sorted = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        System.out.println("q74 first: " + Q74.searchMatrix(sorted, 3));
        System.out.println("q74 second: " + Q74.searchMatrix(sorted, 13));
    }

    private static void print(String label, int[] position) {
        System.out.println(label + ": row " + position[0] + " column " + position[1]);
    }
}
