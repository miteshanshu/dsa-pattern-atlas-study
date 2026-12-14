package atlas.searching;

public final class RecursiveBinarySearchDemo {
    private RecursiveBinarySearchDemo() { }
    public static void main(String[] args) {
        int[] values = {99, -8, -3, 0, 5, 12, -99};
        System.out.println(RecursiveBinarySearch.checked(values, 1, 6, 12));
        System.out.println(RecursiveBinarySearch.halfOpen(values, 1, 6, 4));
        System.out.println(RecursiveBinarySearch.inspect(values, 1, 6, 4));
        System.out.println(RecursiveBinarySearch.inspect(values, 2, 2, 0));
    }
}
