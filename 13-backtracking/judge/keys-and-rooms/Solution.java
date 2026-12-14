import java.util.List;

class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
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

    private void walk(List<List<Integer>> rooms, int room, boolean[] seen) {
        for (int key : rooms.get(room)) {
            if (!seen[key]) {
                seen[key] = true;
                walk(rooms, key, seen);
            }
        }
    }
}
