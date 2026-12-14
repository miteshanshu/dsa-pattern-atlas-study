package atlas.atzerone;

import java.util.Arrays;

/** The lesson's walk, the relaxation beside it and both practice problems. */
public final class ZeroOneDemo {

    private ZeroOneDemo() {
    }

    public static void main(String[] args) {
        WeightedRoads roads = new WeightedRoads(6, new int[][] {
            {0, 1, 0}, {1, 2, 0}, {0, 2, 1}, {2, 3, 1}, {3, 4, 0}, {1, 4, 1}, {4, 5, 1},
        });
        System.out.println("lesson: six nodes, seven roads, three of them free");
        ZeroOneStats stats = new ZeroOneStats();
        Route route = ZeroOneBfs.from(roads, 0, stats);
        System.out.println("costs " + Arrays.toString(Relaxation.costs(roads, 0)));
        System.out.println("order " + Arrays.toString(route.order()));
        System.out.println("counters " + stats);
        System.out.println("relaxation agrees " + Arrays.equals(Relaxation.costs(roads, 0), costsOf(route)));
        System.out.println("1368 first -> " + Q1368.minCost(new int[][] {{1, 1, 1, 1}, {2, 2, 2, 2}, {1, 1, 1, 1}, {2, 2, 2, 2}}));
        System.out.println("1368 second -> " + Q1368.minCost(new int[][] {{1, 1, 3}, {3, 2, 2}, {1, 1, 4}}));
        System.out.println("1368 third -> " + Q1368.minCost(new int[][] {{1, 2}, {4, 3}}));
        System.out.println("2290 first -> " + Q2290.minimumObstacles(new int[][] {{0, 1, 1}, {1, 1, 0}, {1, 1, 0}}));
        System.out.println("2290 second -> " + Q2290.minimumObstacles(new int[][] {{0, 1, 0, 0, 0}, {0, 1, 0, 1, 0}, {0, 0, 0, 1, 0}}));
    }

    private static int[] costsOf(Route route) {
        int[] costs = new int[6];
        for (int node = 0; node < costs.length; node++) {
            costs[node] = route.costTo(node);
        }
        return costs;
    }
}
