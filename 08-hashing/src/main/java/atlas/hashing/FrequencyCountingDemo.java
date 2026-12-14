package atlas.hashing;

public final class FrequencyCountingDemo {
    private FrequencyCountingDemo() { }
    public static void main(String[] args) {
        var sparse = new FrequencyCounting.Sparse<Integer>();
        var dense = new FrequencyCounting.Dense(-2, 6);
        for (int key : new int[]{-2, 3, -2, 0, 3, -2}) {
            sparse.add(key);
            dense.add(key);
            System.out.println("add " + key + " count=" + sparse.count(key)
                    + " total=" + sparse.total() + " distinct=" + sparse.distinct());
        }
        var before = dense.snapshot();
        sparse.remove(-2, 2);
        dense.remove(-2, 2);
        System.out.println("remove two -2: " + dense.snapshot());
        System.out.println("refuse four 3: " + sparse.remove(3, 4));
        System.out.println("retained before: " + before);
        System.out.println("current total=" + sparse.total() + " distinct=" + sparse.distinct());
    }
}
