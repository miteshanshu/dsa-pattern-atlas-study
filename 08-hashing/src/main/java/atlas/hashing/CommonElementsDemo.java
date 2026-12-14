package atlas.hashing;

import java.util.Arrays;
public final class CommonElementsDemo {
    private CommonElementsDemo() { }
    public static void main(String[] args) {
        int[] a = {9, 4, 7, 9, 1}, b = {9, 4, 2, 4};
        System.out.println(Arrays.toString(CommonElements.byNestedScan(a, b)));
        System.out.println(Arrays.toString(CommonElements.byHashRemoval(a, b)));
        System.out.println(Arrays.toString(CommonElements.bySortedCopies(a, b)));
    }
}
