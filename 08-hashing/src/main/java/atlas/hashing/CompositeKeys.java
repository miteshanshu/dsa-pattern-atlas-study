package atlas.hashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Exact state identity is separate from a table's possibly colliding hash. */
public final class CompositeKeys {
    private CompositeKeys() { }
    public record Pair(int first, int second) { }

    /** Both full signed int fields survive in disjoint halves. */
    public static long pack(int first, int second) {
        return ((long) first << 32) | (second & 0xffff_ffffL);
    }
    public static Pair unpack(long bits) { return new Pair((int) (bits >>> 32), (int) bits); }
    public static Pair unordered(int a, int b) { return new Pair(Math.min(a,b), Math.max(a,b)); }

    public static Map<Pair,Long> frequencies(int[][] pairs, boolean ignoreOrder) {
        Objects.requireNonNull(pairs, "pairs");
        Map<Pair,Long> result = new HashMap<>();
        for (int[] p : pairs) {
            if (p == null || p.length != 2) throw new IllegalArgumentException("two fields required");
            Pair key = ignoreOrder ? unordered(p[0],p[1]) : new Pair(p[0],p[1]);
            result.merge(key, 1L, Long::sum);
        }
        return Map.copyOf(result);
    }
    /** A copied variable-length state, unlike an array component in a plain record. */
    public static final class VectorKey {
        private final int[] values;
        public VectorKey(int[] values) { this.values = Objects.requireNonNull(values,"values").clone(); }
        public int[] values() { return values.clone(); }
        @Override public boolean equals(Object other) {
            return other instanceof VectorKey k && Arrays.equals(values,k.values);
        }
        @Override public int hashCode() { return Arrays.hashCode(values); }
    }
    /** An unoriented line direction between int-coordinate points, not a full line. */
    public record Direction(long dy, long dx) {
        public Direction {
            long limit = 0xffff_ffffL;
            if (dy < -limit || dy > limit || dx < -limit || dx > limit || (dy == 0 && dx == 0))
                throw new IllegalArgumentException("nonzero int-coordinate difference required");
            long g = gcd(Math.abs(dy),Math.abs(dx)); dy /= g; dx /= g;
            if (dx < 0 || (dx == 0 && dy < 0)) { dy = -dy; dx = -dx; }
        }
    }
    public static Direction direction(int x1, int y1, int x2, int y2) {
        return new Direction((long)y2-y1,(long)x2-x1);
    }
    private static long gcd(long a, long b) {
        while (b != 0) { long next = a % b; a = b; b = next; }
        return a;
    }
}
