package atlas.lrucache;

/** One cache entry: the key it is stored under, its value, and its two neighbours in the recency list. */
public final class CacheNode {
    public final int key;
    public int value;
    public CacheNode prev;
    public CacheNode next;

    public CacheNode(int key, int value) {
        this.key = key;
        this.value = value;
    }

    @Override
    public String toString() {
        return key + "=" + value;
    }
}
