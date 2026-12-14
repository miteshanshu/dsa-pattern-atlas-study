package atlas.searching;

public final class BinarySearchDemo {
    private BinarySearchDemo() { }
    public static void main(String[] args) {
        int[] values = {-7, -2, 0, 4, 4, 9, 15};
        System.out.println(BinarySearch.inspect(values, 9));
        System.out.println(BinarySearch.inspect(values, 3));
        System.out.println(BinarySearch.anyIndex(values, 4));
        System.out.println(BinarySearch.guessNumber(10, guess -> Integer.compare(6, guess)));
    }
}
