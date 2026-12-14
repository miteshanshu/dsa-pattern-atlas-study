import java.util.Arrays;

/**
 * Graph colouring by backtracking, standalone: one vertex is decided per call, a colour a neighbour already
 * wears is refused before it is placed, and the search stops at the first complete colouring. A reader
 * swaps the safe method for another rule that reads the neighbours of the vertex being decided.
 */
public final class MColourTemplate {
    private MColourTemplate() { }

    public static int[] firstColouring(int vertices, int[][] edges, int colours) {
        boolean[][] joined = new boolean[vertices][vertices];
        for (int[] edge : edges) {
            joined[edge[0]][edge[1]] = true;
            joined[edge[1]][edge[0]] = true;
        }
        int[] assignment = new int[vertices];
        return step(joined, colours, assignment, 0) ? assignment : null;
    }

    private static boolean step(boolean[][] joined, int colours, int[] assignment, int vertex) {
        if (vertex == assignment.length) {
            return true;
        }
        for (int colour = 1; colour <= colours; colour++) {
            if (safe(joined, assignment, vertex, colour)) {
                assignment[vertex] = colour;
                if (step(joined, colours, assignment, vertex + 1)) {
                    return true;
                }
                assignment[vertex] = 0;
            }
        }
        return false;
    }

    private static boolean safe(boolean[][] joined, int[] assignment, int vertex, int colour) {
        for (int other = 0; other < assignment.length; other++) {
            if (joined[vertex][other] && assignment[other] == colour) {
                return false;
            }
        }
        return true;
    }

    public static boolean proper(int[] assignment, int[][] edges) {
        if (assignment == null) {
            return false;
        }
        for (int[] edge : edges) {
            if (assignment[edge[0]] == assignment[edge[1]]) {
                return false;
            }
        }
        return true;
    }

    public static String show(int[] assignment) {
        return assignment == null ? "none" : Arrays.toString(assignment);
    }
}
