package atlas.hashing;

import java.util.Arrays;

public final class CollisionTablesDemo {
    private CollisionTablesDemo() { }
    public static void main(String[] args) {
        CollisionTables.LinearProbing map = new CollisionTables.LinearProbing(8);
        map.put(7, 10); map.put(15, 20); map.put(23, 30);
        System.out.println(Arrays.toString(map.slots()));
        System.out.println(map.remove(7));
        System.out.println(map.get(23));
        System.out.println(map.put(23, 31));
        map.put(31, 40);
        System.out.println(Arrays.toString(map.slots()));
        System.out.println("size=" + map.size() + ", tombstones=" + map.tombstones());
    }
}
