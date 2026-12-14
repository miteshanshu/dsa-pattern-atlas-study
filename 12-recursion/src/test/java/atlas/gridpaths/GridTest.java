package atlas.gridpaths;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class GridTest {
    static int[][] random(Random r, int m, int n, int landPercent) {
        int[][] g = new int[m][n];
        for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) g[i][j] = r.nextInt(100) < landPercent ? 1 : 0;
        return g;
    }

    /** Runs a check on a thread with a 64 MB stack, so a long chain of calls is tested at its official size without depending on the default stack of the test thread. */
    static void withBigStack(Runnable check) {
        Throwable[] failure = new Throwable[1];
        Thread t = new Thread(null, () -> {
            try {
                check.run();
            } catch (Throwable e) {
                failure[0] = e;
            }
        }, "deep", 64L << 20);
        t.start();
        try {
            t.join();
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        }
        if (failure[0] instanceof Error) throw (Error) failure[0];
        if (failure[0] instanceof RuntimeException) throw (RuntimeException) failure[0];
    }

    @Test
    void regionsAndCallsOfTheLessonGrid() {
        int[][] g = GridBuild.of("0100", "1110", "0100", "1100");
        assertEquals(7, GridPaths.regionSize(g, 0, 1));
        assertEquals(7, GridPaths.regionSize(g, 3, 0));
        assertEquals(0, GridPaths.regionSize(g, 0, 0));
        assertEquals(0, GridPaths.regionSize(g, -1, 2));
        assertEquals(29, GridPaths.callsByRunning(g, 0, 1));
        assertEquals(1, GridPaths.callsByRunning(g, 0, 0));
        int[][] two = GridBuild.of("110", "001", "001");
        assertEquals(2, GridPaths.regionSize(two, 0, 0));
        assertEquals(2, GridPaths.regionSize(two, 1, 2));
        assertEquals(1, GridPaths.regionSize(GridBuild.of("1"), 0, 0));
    }

    @Test
    void regionsMatchTheStackOracleAndTheCallFormula() {
        Random r = new Random(1215);
        for (int rep = 0; rep < 800; rep++) {
            int[][] g = random(r, 1 + r.nextInt(9), 1 + r.nextInt(9), 30 + r.nextInt(50));
            int sr = r.nextInt(g.length), sc = r.nextInt(g[0].length);
            int size = GridPaths.regionSize(g, sr, sc);
            assertEquals(GridOracle.regionByStack(g, sr, sc), size, GridBuild.show(g));
            assertEquals(size == 0 ? 1 : 1 + 4L * size, GridPaths.callsByRunning(g, sr, sc), GridBuild.show(g));
        }
    }

    @Test
    void pathsAreLegalAndExistExactlyWhenABreadthFirstSearchFindsOne() {
        int[][] g = GridBuild.of("111", "101", "111");
        List<String> p = GridPaths.findPath(g, 0, 0, 2, 2);
        assertEquals(List.of("0,0", "0,1", "0,2", "1,2", "2,2"), p);
        assertEquals(List.of(), GridPaths.findPath(GridBuild.of("101", "101"), 0, 0, 0, 2));
        assertEquals(List.of("0,0"), GridPaths.findPath(g, 0, 0, 0, 0));
        Random r = new Random(1216);
        for (int rep = 0; rep < 800; rep++) {
            int[][] h = random(r, 1 + r.nextInt(8), 1 + r.nextInt(8), 40 + r.nextInt(40));
            int sr = r.nextInt(h.length), sc = r.nextInt(h[0].length), tr = r.nextInt(h.length), tc = r.nextInt(h[0].length);
            List<String> path = GridPaths.findPath(h, sr, sc, tr, tc);
            boolean exists = GridOracle.reachable(h, sr, sc, tr, tc);
            assertEquals(exists, !path.isEmpty(), GridBuild.show(h));
            if (exists) assertTrue(GridOracle.legalPath(h, sr, sc, tr, tc, path), GridBuild.show(h));
        }
    }

    @Test
    void aFullGridOfTenThousandCellsIsExploredOnALargeStack() {
        withBigStack(() -> {
            int[][] g = GridBuild.full(100, 100);
            assertEquals(10000, GridPaths.regionSize(g, 0, 0));
            assertEquals(40001, GridPaths.callsByRunning(g, 50, 50));
            assertEquals(10000, GridOracle.regionByStack(g, 99, 99));
        });
    }
}
