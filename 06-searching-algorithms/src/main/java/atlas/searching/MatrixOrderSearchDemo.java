package atlas.searching;

/** Two orders imply different legal eliminations. */
public final class MatrixOrderSearchDemo {
    private MatrixOrderSearchDemo() { }
    public static void main(String[] args) {
        int[][] readingOrder = {{2, 5, 9}, {12, 14, 18}, {23, 28, 31}};
        var flat = MatrixOrderSearch.traceFlattened(MatrixOrderSearch.view(readingOrder), 18);
        System.out.println(flat.position());
        for (var probe : flat.probes()) System.out.println(probe);
        int[][] partialOrder = {{2, 5, 9}, {4, 8, 13}, {7, 11, 16}};
        var corner = MatrixOrderSearch.traceStaircase(MatrixOrderSearch.view(partialOrder), 11);
        System.out.println(corner.position());
        for (var probe : corner.probes()) System.out.println(probe);
        System.out.println(MatrixOrderSearch.countNegativesDescending(
                MatrixOrderSearch.view(new int[][] {{4, 1, -1}, {2, -1, -3}})));
    }
}
