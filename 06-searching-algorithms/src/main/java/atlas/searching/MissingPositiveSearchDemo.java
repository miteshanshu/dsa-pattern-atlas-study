package atlas.searching;

public final class MissingPositiveSearchDemo {
    private MissingPositiveSearchDemo() { }
    public static void main(String[] args) {
        int[] source = {2, 3, 4, 7, 11};
        var owned = MissingPositiveSearch.snapshot(source);
        var trace = owned.trace(5);
        for (var probe : trace.probes()) System.out.println(probe);
        System.out.println("answer=" + trace.answer() + " insertion=" + trace.insertionIndex());
        source[0] = -99;
        System.out.println("ownedAfterEdit=" + owned.kth(5));
        System.out.println("empty=" + MissingPositiveSearch.snapshot(new int[0]).kth(3));
        System.out.println("wide=" + MissingPositiveSearch.snapshot(new int[] {1}).kth(Integer.MAX_VALUE));
    }
}
