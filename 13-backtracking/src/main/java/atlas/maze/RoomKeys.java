package atlas.maze;

import java.util.List;

/**
 * Keys and Rooms (LeetCode 841): walk from room zero through the keys found on the way, and answer
 * whether every room can be reached. The visited array is the room graph's version of a visited matrix.
 */
public final class RoomKeys {
    private RoomKeys() { }

    public static boolean canVisitAllRooms(List<List<Integer>> rooms) {
        if (rooms == null || rooms.isEmpty()) {
            throw new IllegalArgumentException("at least one room is needed");
        }
        boolean[] seen = new boolean[rooms.size()];
        seen[0] = true;
        walk(rooms, 0, seen);
        for (boolean room : seen) {
            if (!room) {
                return false;
            }
        }
        return true;
    }

    private static void walk(List<List<Integer>> rooms, int room, boolean[] seen) {
        for (int key : rooms.get(room)) {
            if (key < 0 || key >= rooms.size()) {
                throw new IllegalArgumentException("a key names a room that does not exist");
            }
            if (!seen[key]) {
                seen[key] = true;
                walk(rooms, key, seen);
            }
        }
    }
}
