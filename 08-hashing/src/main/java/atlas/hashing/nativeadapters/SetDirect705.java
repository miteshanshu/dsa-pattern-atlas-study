package atlas.hashing.nativeadapters;

/** Direct addressing is valid because the official key universe is bounded. */
public class SetDirect705 {
    private final boolean[] present = new boolean[1000001];
    public SetDirect705() { }
    private void check(int key) {
        if (key < 0 || key >= present.length) throw new IllegalArgumentException("key outside0through1000000");
    }
    public void add(int key) { check(key); present[key] = true; }
    public void remove(int key) { check(key); present[key] = false; }
    public boolean contains(int key) { check(key); return present[key]; }
}
