package atlas.hashing;

import java.util.HashMap;
import java.util.Map;

public final class CompositeKeysDemo {
    private CompositeKeysDemo() { }
    private record Colliding(int first, int second) {
        @Override public int hashCode() { return 0; }
    }
    public static void main(String[] args) {
        long bits = CompositeKeys.pack(Integer.MIN_VALUE,-1);
        System.out.println("packed bits: " + Long.toHexString(bits));
        System.out.println("unpacked: " + CompositeKeys.unpack(bits));
        System.out.println("unordered equal: " + CompositeKeys.unordered(7,2).equals(CompositeKeys.unordered(2,7)));
        Map<Colliding,String> map = new HashMap<>();
        map.put(new Colliding(1,32),"first"); map.put(new Colliding(2,1),"second");
        System.out.println("same hash, distinct keys: " + map.size());
        System.out.println("look up second: " + map.get(new Colliding(2,1)));
        System.out.println("direction: " + CompositeKeys.direction(3,5,-1,3));
        int[] mutable = {4,8};
        CompositeKeys.VectorKey key = new CompositeKeys.VectorKey(mutable);
        mutable[0] = 999;
        System.out.println("copied state remains equal: " + key.equals(new CompositeKeys.VectorKey(new int[]{4,8})));
    }
}
