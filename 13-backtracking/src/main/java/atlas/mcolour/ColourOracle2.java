package atlas.mcolour;

/** The reference for the decision: every assignment of colours is written as one number and tested. */
public final class ColourOracle2 {
    private ColourOracle2() { }

    public static boolean exists(int vertices, int[][] edges, int colours) {
        int total = 1;
        for (int i = 0; i < vertices; i++) {
            total *= colours;
        }
        for (int code = 0; code < total; code++) {
            int[] assignment = new int[vertices];
            int rest = code;
            for (int vertex = 0; vertex < vertices; vertex++) {
                assignment[vertex] = rest % colours + 1;
                rest /= colours;
            }
            if (MColour.proper(assignment, edges)) {
                return true;
            }
        }
        return false;
    }

    public static int chromaticNumber(int vertices, int[][] edges) {
        for (int colours = 1; colours <= vertices; colours++) {
            if (exists(vertices, edges, colours)) {
                return colours;
            }
        }
        return vertices;
    }
}
