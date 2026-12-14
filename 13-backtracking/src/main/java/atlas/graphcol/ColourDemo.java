package atlas.graphcol;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Prints the lesson walk and the official examples of the three problems. */
public final class ColourDemo {
    private ColourDemo() { }

    public static void main(String[] args) {
        int[][] ring = {{0, 1}, {1, 2}, {2, 3}, {3, 0}};
        int[][] triangle = {{0, 1}, {1, 2}, {0, 2}};
        for (Object[] lesson : new Object[][] {{ring, 3}, {ring, 2}, {triangle, 2}}) {
            int[][] edges = (int[][]) lesson[0];
            int colours = (Integer) lesson[1];
            GraphColour.Result r = GraphColour.colour(4, edges, colours);
            System.out.println("edges=" + edges.length + " colours=" + colours + " colourings=" + r.count()
                    + " calls=" + r.calls() + " placements=" + r.placements() + " refusals=" + r.refusals()
                    + " depth=" + r.depth());
        }
        System.out.println("  " + Arrays.toString(GraphColour.first(4, ring, 3)));
        boolean same = true;
        for (int colours = 1; colours <= 3; colours++) {
            same = same && GraphColour.count(4, ring, colours) == ColourOracle.count(4, ring, colours);
        }
        System.out.println("oracle same=" + same);
        List<List<String>> paths = new ArrayList<>();
        paths.add(Arrays.asList("London", "New York"));
        paths.add(Arrays.asList("New York", "Lima"));
        paths.add(Arrays.asList("Lima", "Sao Paulo"));
        System.out.println("1436 -> " + DestinationCity.destCity(paths));
        System.out.println("2316 -> " + UnreachablePairs.countPairs(3, new int[][] {{0, 1}, {0, 2}, {1, 2}}));
        System.out.println("2316 split -> " + UnreachablePairs.countPairs(7, new int[][] {{0, 2}, {0, 5}, {2, 4}, {1, 6}, {5, 4}}));
        System.out.println("928 -> " + new MalwareSpread2().minMalwareSpread(
                new int[][] {{1, 1, 0}, {1, 1, 0}, {0, 0, 1}}, new int[] {0, 1}));
    }
}
