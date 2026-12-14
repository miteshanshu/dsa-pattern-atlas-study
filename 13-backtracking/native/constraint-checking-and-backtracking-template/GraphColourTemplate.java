import java.util.ArrayList;
import java.util.List;

/**
 * Constraint checking with backtracking, standalone: one decision per vertex, a candidate that a neighbour
 * already wears is refused before it is placed, and the assignment is recorded when every vertex holds a
 * colour. The rule here is the colouring rule; a reader swaps the safe method for another rule that reads
 * the neighbours of the vertex being decided.
 */
public final class GraphColourTemplate {
    private GraphColourTemplate() { }

    public static List<int[]> colourings(int vertices, int[][] edges, int colours) {
        boolean[][] joined = new boolean[vertices][vertices];
        for (int[] edge : edges) {
            joined[edge[0]][edge[1]] = true;
            joined[edge[1]][edge[0]] = true;
        }
        List<int[]> out = new ArrayList<>();
        step(joined, colours, new int[vertices], 0, out);
        return out;
    }

    private static void step(boolean[][] joined, int colours, int[] current, int vertex, List<int[]> out) {
        if (vertex == joined.length) {
            out.add(current.clone());
            return;
        }
        for (int colour = 1; colour <= colours; colour++) {
            if (!safe(joined, current, vertex, colour)) {
                continue;
            }
            current[vertex] = colour;
            step(joined, colours, current, vertex + 1, out);
            current[vertex] = 0;
        }
    }

    private static boolean safe(boolean[][] joined, int[] current, int vertex, int colour) {
        for (int other = 0; other < current.length; other++) {
            if (joined[vertex][other] && current[other] == colour) {
                return false;
            }
        }
        return true;
    }

    public static int count(int vertices, int[][] edges, int colours) {
        return colourings(vertices, edges, colours).size();
    }

    public static void main(String[] args) {
        System.out.println(count(4, new int[][] {{0, 1}, {1, 2}, {2, 3}, {3, 0}}, 3));
        System.out.println(count(4, new int[][] {{0, 1}, {1, 2}, {0, 2}}, 2));
    }
}
