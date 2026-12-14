package atlas.mcolour;

import java.util.Arrays;

/** Prints the lesson decisions and the official examples of the three problems. */
public final class MColourDemo {
    private MColourDemo() { }

    public static void main(String[] args) {
        int[][] ring = {{0, 1}, {1, 2}, {2, 3}, {3, 0}};
        int[][] triangle = {{0, 1}, {1, 2}, {0, 2}};
        int[][] complete = {{0, 1}, {0, 2}, {0, 3}, {1, 2}, {1, 3}, {2, 3}};
        for (Object[] lesson : new Object[][] {{ring, 2}, {triangle, 2}, {complete, 3}}) {
            int[][] edges = (int[][]) lesson[0];
            int colours = (Integer) lesson[1];
            MColour.Result r = MColour.search(4, edges, colours);
            System.out.println("edges=" + edges.length + " colours=" + colours + " exists=" + r.exists()
                    + " calls=" + r.calls() + " placements=" + r.placements() + " refusals=" + r.refusals()
                    + " backtracks=" + r.backtracks() + " depth=" + r.depth());
        }
        System.out.println("  ring first=" + Arrays.toString(MColour.first(4, ring, 2)));
        System.out.println("chromatic ring=" + MColour.chromaticNumber(4, ring)
                + " triangle=" + MColour.chromaticNumber(4, triangle)
                + " complete=" + MColour.chromaticNumber(4, complete));
        System.out.println("oracle same=" + (MColour.exists(4, complete, 3) == ColourOracle2.exists(4, complete, 3)));
        System.out.println("842 -> " + SplitFibonacci.splitIntoFibonacci("123456579"));
        System.out.println("1718 -> " + Arrays.toString(DistanceSequence.constructDistancedSequence(3)));
        System.out.println("1866 -> " + VisibleSticks.rearrangeSticks(3, 2));
    }
}
