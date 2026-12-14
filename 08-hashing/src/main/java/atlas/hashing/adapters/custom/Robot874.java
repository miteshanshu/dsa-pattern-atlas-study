package atlas.hashing.adapters.custom;

public final class Robot874 {
    public int robotSim(int[] commands, int[][] obstacles) {
        java.util.Set<Long> blocked = new java.util.HashSet<>();
        for (int[] p : obstacles) blocked.add(key(p[0],p[1]));
        int[] dx = {0,1,0,-1}, dy = {1,0,-1,0};
        int direction = 0, x = 0, y = 0;
        long best = 0;
        for (int command : commands) {
            if (command == -1) direction = (direction+1)%4;
            else if (command == -2) direction = (direction+3)%4;
            else for (int step = 0; step < command; step++) {
                int nx = x+dx[direction], ny = y+dy[direction];
                if (blocked.contains(key(nx,ny))) break;
                x = nx; y = ny;
                best = Math.max(best,(long)x*x+(long)y*y);
            }
        }
        return Math.toIntExact(best);
    }
    private static long key(int x, int y) { return ((long)x << 32) | (y & 0xffff_ffffL); }
}
