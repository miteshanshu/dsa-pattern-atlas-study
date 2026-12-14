package atlas.sorting;

import java.util.Arrays;

public final class AlternatingOrderDemo {
    private AlternatingOrderDemo() { }
    public static void main(String[] args) {
        int[] values = {3, 5, 2, 1, 6, 4};
        System.out.println(AlternatingOrder.trace(values, false));
        AlternatingOrder.repairInPlace(values, false);
        System.out.println(Arrays.toString(values));
        int[] repeated = {1, 5, 1, 1, 6, 4};
        System.out.println(AlternatingOrder.tryStrictMedian(repeated, 716));
        System.out.println(Arrays.toString(repeated));
    }
}
