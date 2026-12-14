package atlas.searching;
public final class IterativeBinarySearchDemo {
    private IterativeBinarySearchDemo() { }
    public static void main(String[] args) {
        int[] a = {99, -8, -3, 0, 5, 12, -99};
        System.out.println(IterativeBinarySearch.inspect(a, 1, 6, 12));
        System.out.println(IterativeBinarySearch.inspect(a, 1, 6, 4));
        System.out.println(IterativeBinarySearch.halfOpen(a, 1, 6, -8));
        System.out.println(IterativeBinarySearch.closed(a, 3, 3, 0));
    }
}
