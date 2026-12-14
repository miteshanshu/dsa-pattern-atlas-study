package atlas.maze;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MazePracticeTest {
    @Test
    void floodFillOfficialCases() {
        assertArrayEquals(new int[][] {{2, 2, 2}, {2, 2, 0}, {2, 0, 1}},
                FloodFill.fill(new int[][] {{1, 1, 1}, {1, 1, 0}, {1, 0, 1}}, 1, 1, 2));
        assertArrayEquals(new int[][] {{0, 0, 0}, {0, 1, 1}},
                FloodFill.fill(new int[][] {{0, 0, 0}, {0, 1, 1}}, 1, 1, 1));
        assertArrayEquals(new int[][] {{0, 0, 0}, {0, 0, 0}},
                FloodFill.fill(new int[][] {{0, 0, 0}, {0, 1, 1}}, 1, 1, 0));
        assertThrows(IllegalArgumentException.class, () -> FloodFill.fill(null, 0, 0, 1));
        assertThrows(IllegalArgumentException.class, () -> FloodFill.fill(new int[][] {{0, 0}}, 0, 2, 1));
    }

    @Test
    void floodFillAgreesWithAQueue() {
        Random random = new Random(4071);
        for (int round = 0; round < 100; round++) {
            int rows = 1 + random.nextInt(4);
            int columns = 1 + random.nextInt(4);
            int[][] image = new int[rows][columns];
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    image[row][column] = random.nextInt(3);
                }
            }
            int startRow = random.nextInt(rows);
            int startColumn = random.nextInt(columns);
            int color = random.nextInt(3);
            assertArrayEquals(FloodFill.byQueue(image, startRow, startColumn, color),
                    FloodFill.fill(image, startRow, startColumn, color),
                    java.util.Arrays.deepToString(image) + " at " + startRow + "," + startColumn + " colour " + color);
        }
    }

    @Test
    void roomKeysOfficialCases() {
        assertTrue(RoomKeys.canVisitAllRooms(List.of(List.of(1), List.of(2), List.of(3), List.of())));
        assertFalse(RoomKeys.canVisitAllRooms(List.of(List.of(1, 3), List.of(3, 0, 1), List.of(2), List.of(0))));
        assertTrue(RoomKeys.canVisitAllRooms(List.of(List.of())));
        assertThrows(IllegalArgumentException.class, () -> RoomKeys.canVisitAllRooms(null));
        assertThrows(IllegalArgumentException.class, () -> RoomKeys.canVisitAllRooms(List.of(List.of(3))));
    }

    @Test
    void roomKeysAgreeWithAReachabilityWalk() {
        Random random = new Random(4073);
        for (int round = 0; round < 100; round++) {
            int rooms = 1 + random.nextInt(6);
            List<List<Integer>> keys = new ArrayList<>();
            for (int room = 0; room < rooms; room++) {
                List<Integer> found = new ArrayList<>();
                for (int other = 0; other < rooms; other++) {
                    if (random.nextInt(3) == 0) {
                        found.add(other);
                    }
                }
                keys.add(found);
            }
            assertEquals(reachable(keys), RoomKeys.canVisitAllRooms(keys), keys.toString());
        }
    }

    private static boolean reachable(List<List<Integer>> rooms) {
        boolean[] seen = new boolean[rooms.size()];
        List<Integer> open = new ArrayList<>();
        open.add(0);
        seen[0] = true;
        while (!open.isEmpty()) {
            int room = open.remove(open.size() - 1);
            for (int key : rooms.get(room)) {
                if (!seen[key]) {
                    seen[key] = true;
                    open.add(key);
                }
            }
        }
        for (boolean room : seen) {
            if (!room) {
                return false;
            }
        }
        return true;
    }

    @Test
    void increasingPathsOfficialCases() {
        assertEquals(8, IncreasingPaths.countPaths(new int[][] {{1, 1}, {3, 4}}));
        assertEquals(3, IncreasingPaths.countPaths(new int[][] {{1}, {2}}));
        assertEquals(1, IncreasingPaths.countPaths(new int[][] {{1}}));
        assertEquals(3, IncreasingPaths.countPaths(new int[][] {{1, 2}}));
        assertThrows(IllegalArgumentException.class, () -> IncreasingPaths.countPaths(null));
    }

    @Test
    void increasingPathsAgreeWithASlowWalk() {
        Random random = new Random(4074);
        for (int round = 0; round < 60; round++) {
            int rows = 1 + random.nextInt(3);
            int columns = 1 + random.nextInt(3);
            int[][] grid = new int[rows][columns];
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    grid[row][column] = 1 + random.nextInt(4);
                }
            }
            int wanted = 0;
            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    wanted += slowCount(grid, row, column);
                }
            }
            assertEquals(wanted, IncreasingPaths.countPaths(grid), java.util.Arrays.deepToString(grid));
        }
    }

    private static int slowCount(int[][] grid, int row, int column) {
        int total = 1;
        int[][] steps = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int[] step : steps) {
            int nextRow = row + step[0];
            int nextColumn = column + step[1];
            if (nextRow < 0 || nextRow >= grid.length || nextColumn < 0 || nextColumn >= grid[0].length) {
                continue;
            }
            if (grid[nextRow][nextColumn] > grid[row][column]) {
                total += slowCount(grid, nextRow, nextColumn);
            }
        }
        return total;
    }
}
