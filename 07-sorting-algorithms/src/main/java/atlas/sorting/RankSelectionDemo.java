package atlas.sorting;

import java.util.Arrays;

public final class RankSelectionDemo {
    private RankSelectionDemo() { }
    public static void main(String[] args) {
        int[] values = {7, 2, 7, 4, 1, 7, 9};
        System.out.println("Rank 3: " + RankSelection.selected(values, 3, 25));
        System.out.println("Three smallest, not sorted: " + Arrays.toString(RankSelection.smallest(values, 3, 25)));
        RankSelection.trace(values, 3).steps().forEach(System.out::println);
        System.out.println("Input unchanged: " + Arrays.toString(values));
    }
}
