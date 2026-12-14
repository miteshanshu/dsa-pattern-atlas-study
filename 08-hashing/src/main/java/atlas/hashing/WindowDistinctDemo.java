package atlas.hashing;

import java.util.Arrays;

public final class WindowDistinctDemo {
    private WindowDistinctDemo() {}
    public static void main(String[] args) {
        int[] values = {1, 2, 1, 3, 4, 2, 3};
        System.out.println(Arrays.toString(WindowDistinct.byFrequency(values, 4)));
        System.out.println(Arrays.toString(WindowDistinct.byOrderedFrequency(values, 4)));
        System.out.println(Arrays.toString(WindowDistinct.byFrequency(new int[] {7, 7, 7}, 2)));
        System.out.println(Arrays.toString(WindowDistinct.byFrequency(values, 8)));
    }
}
