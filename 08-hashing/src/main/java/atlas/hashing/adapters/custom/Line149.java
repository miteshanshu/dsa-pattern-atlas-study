package atlas.hashing.adapters.custom;

public final class Line149 {
    public int maxPoints(int[][] points) {
        int best = 0;
        for (int i = 0; i < points.length; i++) {
            java.util.Map<Direction,Integer> count = new java.util.HashMap<>();
            int same = 1, largest = 0;
            for (int j = i+1; j < points.length; j++) {
                long dx = (long)points[j][0]-points[i][0];
                long dy = (long)points[j][1]-points[i][1];
                if (dx == 0 && dy == 0) { same++; continue; }
                long g = gcd(Math.abs(dx),Math.abs(dy)); dx /= g; dy /= g;
                if (dx < 0 || (dx == 0 && dy < 0)) { dx = -dx; dy = -dy; }
                Direction key = new Direction(dy,dx);
                int total = count.getOrDefault(key,0)+1;
                count.put(key,total); largest = Math.max(largest,total);
            }
            best = Math.max(best,same+largest);
        }
        return best;
    }
    private static long gcd(long a, long b) {
        while (b != 0) { long next = a%b; a = b; b = next; }
        return a;
    }
    private record Direction(long dy, long dx) { }
}
