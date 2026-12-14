package atlas.knight;

import java.util.Arrays;

public final class KnightDemo {
    public static void main(String[] args) {
        KnightTour.Result plainFour = KnightTour.search(4, 0, 0, false);
        System.out.println("4x4 plain exists=" + plainFour.exists() + " calls=" + plainFour.calls()
                + " placements=" + plainFour.placements() + " deadEnds=" + plainFour.deadEnds() + " depth=" + plainFour.depth());
        KnightTour.Result orderedFour = KnightTour.search(4, 0, 0, true);
        System.out.println("4x4 ordered exists=" + orderedFour.exists() + " calls=" + orderedFour.calls()
                + " placements=" + orderedFour.placements() + " deadEnds=" + orderedFour.deadEnds() + " depth=" + orderedFour.depth());
        KnightTour.Result plainFive = KnightTour.search(5, 0, 0, false);
        System.out.println("5x5 plain exists=" + plainFive.exists() + " calls=" + plainFive.calls()
                + " placements=" + plainFive.placements() + " deadEnds=" + plainFive.deadEnds() + " depth=" + plainFive.depth());
        KnightTour.Result orderedFive = KnightTour.search(5, 0, 0, true);
        System.out.println("5x5 ordered exists=" + orderedFive.exists() + " calls=" + orderedFive.calls()
                + " placements=" + orderedFive.placements() + " deadEnds=" + orderedFive.deadEnds() + " depth=" + orderedFive.depth());
        System.out.println("  order=" + Arrays.toString(orderedFive.order()));
        System.out.println("isTour five=" + KnightTour.isTour(orderedFive.order(), 5, 0, 0));
        System.out.println("oracle four=" + TourOracle.exists(4, 0, 0) + " five=" + TourOracle.exists(5, 0, 0) + " three=" + TourOracle.exists(3, 0, 0));
        System.out.println("tours five=" + TourOracle.countTours(5, 0, 0, 1000));
        System.out.println("999 -> " + RookCaptures.numRookCaptures(new char[][] {
                {'.', '.', '.', '.', '.', '.', '.', '.'},
                {'.', '.', '.', 'p', '.', '.', '.', '.'},
                {'.', '.', '.', 'R', '.', '.', '.', 'p'},
                {'.', '.', '.', '.', '.', '.', '.', '.'},
                {'.', '.', '.', '.', '.', '.', '.', '.'},
                {'.', '.', '.', 'p', '.', '.', '.', '.'},
                {'.', '.', '.', '.', '.', '.', '.', '.'},
                {'.', '.', '.', '.', '.', '.', '.', '.'}}));
        System.out.println("2596 -> " + KnightTourCheck.checkValidGrid(new int[][] {
                {0, 11, 16, 5, 20}, {17, 4, 19, 10, 15}, {12, 1, 8, 21, 6}, {3, 18, 23, 14, 9}, {24, 13, 2, 7, 22}}));
        System.out.println("2056 -> " + MoveCombinations.countCombinations(new String[] {"rook"}, new int[][] {{1, 1}}));
        System.out.println("2056 two -> " + MoveCombinations.countCombinations(new String[] {"rook", "rook"}, new int[][] {{1, 1}, {8, 8}}));
    }
}
