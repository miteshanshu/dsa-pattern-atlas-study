package atlas.graphcol;

import java.util.ArrayList;
import java.util.List;

/**
 * The reference for the colour walk: every assignment of colours to vertices is written as one number in
 * base colours, and an assignment is kept when no edge joins two vertices of the same colour.
 */
public final class ColourOracle {
    private ColourOracle() { }

    public static List<int[]> colourings(int vertices, int[][] edges, int colours) {
        int total = 1;
        for (int i = 0; i < vertices; i++) {
            total *= colours;
        }
        List<int[]> out = new ArrayList<>();
        for (int code = 0; code < total; code++) {
            int[] assignment = new int[vertices];
            int rest = code;
            for (int vertex = 0; vertex < vertices; vertex++) {
                assignment[vertex] = rest % colours + 1;
                rest /= colours;
            }
            if (GraphColour.proper(assignment, edges)) {
                out.add(assignment);
            }
        }
        return out;
    }

    public static int count(int vertices, int[][] edges, int colours) {
        return colourings(vertices, edges, colours).size();
    }
}
