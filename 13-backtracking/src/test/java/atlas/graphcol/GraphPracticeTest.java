package atlas.graphcol;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class GraphPracticeTest {
    @Test
    void destinationCityOfficialCases() {
        assertEquals("Sao Paulo", DestinationCity.destCity(paths(
                new String[] {"London", "New York"}, new String[] {"New York", "Lima"},
                new String[] {"Lima", "Sao Paulo"})));
        assertEquals("A", DestinationCity.destCity(paths(
                new String[] {"B", "C"}, new String[] {"D", "B"}, new String[] {"C", "A"})));
        assertEquals("Z", DestinationCity.destCity(paths(new String[] {"A", "Z"})));
        assertThrows(IllegalArgumentException.class, () -> DestinationCity.destCity(new ArrayList<>()));
    }

    private static List<List<String>> paths(String[]... rows) {
        List<List<String>> out = new ArrayList<>();
        for (String[] row : rows) {
            out.add(Arrays.asList(row));
        }
        return out;
    }

    @Test
    void destinationCityAgreesWithTheChainWalk() {
        Random random = new Random(4084);
        for (int round = 0; round < 100; round++) {
            int length = 1 + random.nextInt(6);
            String[] cities = new String[length + 1];
            for (int i = 0; i <= length; i++) {
                cities[i] = "c" + random.nextInt(40) + "x" + i;
            }
            List<List<String>> rows = new ArrayList<>();
            List<Integer> order = new ArrayList<>();
            for (int i = 0; i < length; i++) {
                order.add(i);
            }
            java.util.Collections.shuffle(order, random);
            for (int i : order) {
                rows.add(Arrays.asList(cities[i], cities[i + 1]));
            }
            assertEquals(cities[length], DestinationCity.destCity(rows), rows.toString());
        }
    }

    @Test
    void unreachablePairsOfficialCases() {
        assertEquals(0L, UnreachablePairs.countPairs(3, new int[][] {{0, 1}, {0, 2}, {1, 2}}));
        assertEquals(14L, UnreachablePairs.countPairs(7, new int[][] {{0, 2}, {0, 5}, {2, 4}, {1, 6}, {5, 4}}));
        assertEquals(0L, UnreachablePairs.countPairs(1, new int[0][]));
        assertEquals(6L, UnreachablePairs.countPairs(4, new int[0][]));
    }

    @Test
    void unreachablePairsAgreesWithAPairWalk() {
        Random random = new Random(4085);
        for (int round = 0; round < 60; round++) {
            int n = 1 + random.nextInt(7);
            boolean[][] joined = new boolean[n][n];
            List<int[]> edges = new ArrayList<>();
            for (int a = 0; a < n; a++) {
                for (int b = a + 1; b < n; b++) {
                    if (random.nextInt(3) == 0) {
                        joined[a][b] = true;
                        joined[b][a] = true;
                        edges.add(new int[] {a, b});
                    }
                }
            }
            assertEquals(slowPairs(joined), UnreachablePairs.countPairs(n, edges.toArray(new int[0][])));
        }
    }

    private static long slowPairs(boolean[][] joined) {
        int n = joined.length;
        long answer = 0;
        for (int a = 0; a < n; a++) {
            for (int b = a + 1; b < n; b++) {
                if (!reaches(joined, a, b)) {
                    answer++;
                }
            }
        }
        return answer;
    }

    private static boolean reaches(boolean[][] joined, int from, int to) {
        boolean[] seen = new boolean[joined.length];
        int[] queue = new int[joined.length];
        int head = 0;
        int tail = 0;
        queue[tail++] = from;
        seen[from] = true;
        while (head < tail) {
            int vertex = queue[head++];
            if (vertex == to) {
                return true;
            }
            for (int next = 0; next < joined.length; next++) {
                if (joined[vertex][next] && !seen[next]) {
                    seen[next] = true;
                    queue[tail++] = next;
                }
            }
        }
        return false;
    }

    @Test
    void malwareSpreadOfficialCases() {
        MalwareSpread2 spread = new MalwareSpread2();
        assertEquals(0, spread.minMalwareSpread(new int[][] {{1, 1, 0}, {1, 1, 0}, {0, 0, 1}}, new int[] {0, 1}));
        assertEquals(1, spread.minMalwareSpread(new int[][] {{1, 1, 0}, {1, 1, 1}, {0, 1, 1}}, new int[] {0, 1}));
        assertEquals(1, spread.minMalwareSpread(new int[][] {{1, 1, 0, 0}, {1, 1, 1, 0}, {0, 1, 1, 1}, {0, 0, 1, 1}}, new int[] {0, 1}));
    }

    @Test
    void malwareSpreadAgreesWithARelaxation() {
        Random random = new Random(4086);
        MalwareSpread2 spread = new MalwareSpread2();
        for (int round = 0; round < 80; round++) {
            int n = 2 + random.nextInt(4);
            int[][] graph = new int[n][n];
            for (int a = 0; a < n; a++) {
                graph[a][a] = 1;
                for (int b = a + 1; b < n; b++) {
                    int edge = random.nextInt(3) == 0 ? 1 : 0;
                    graph[a][b] = edge;
                    graph[b][a] = edge;
                }
            }
            int size = 1 + random.nextInt(n - 1);
            List<Integer> pool = new ArrayList<>();
            for (int node = 0; node < n; node++) {
                pool.add(node);
            }
            java.util.Collections.shuffle(pool, random);
            int[] initial = new int[size];
            for (int i = 0; i < size; i++) {
                initial[i] = pool.get(i);
            }
            Arrays.sort(initial);
            assertEquals(slowSpread(graph, initial), spread.minMalwareSpread(graph, initial),
                    Arrays.toString(initial));
        }
    }

    private static int slowSpread(int[][] graph, int[] initial) {
        int best = -1;
        int bestInfected = Integer.MAX_VALUE;
        for (int removed : initial) {
            boolean[] sick = new boolean[graph.length];
            for (int node : initial) {
                if (node != removed) {
                    sick[node] = true;
                }
            }
            boolean changed = true;
            while (changed) {
                changed = false;
                for (int a = 0; a < graph.length; a++) {
                    for (int b = 0; b < graph.length; b++) {
                        if (graph[a][b] == 1 && a != removed && b != removed && sick[a] != sick[b]) {
                            sick[a] = true;
                            sick[b] = true;
                            changed = true;
                        }
                    }
                }
            }
            int infected = 0;
            for (boolean one : sick) {
                if (one) {
                    infected++;
                }
            }
            if (infected < bestInfected || (infected == bestInfected && removed < best)) {
                bestInfected = infected;
                best = removed;
            }
        }
        return best;
    }
}
