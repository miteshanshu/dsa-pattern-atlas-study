import java.util.List;

/** Keys and Rooms (LeetCode 841), standalone: walk the rooms reachable from room zero. */
public final class RoomWalk {
    public static boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] seen = new boolean[rooms.size()];
        seen[0] = true;
        walk(rooms, 0, seen);
        for (boolean room : seen) if (!room) return false;
        return true;
    }

    private static void walk(List<List<Integer>> rooms, int room, boolean[] seen) {
        for (int key : rooms.get(room)) {
            if (!seen[key]) {
                seen[key] = true;
                walk(rooms, key, seen);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("841 reachable -> " + canVisitAllRooms(List.of(List.of(1), List.of(2), List.of(3), List.of())));
    }
}
