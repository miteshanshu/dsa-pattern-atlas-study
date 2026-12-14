package atlas.sorting;

import java.util.Arrays;

public final class CountingPositionsDemo {
    private CountingPositionsDemo() { }
    public static void main(String[] args) {
        int[] keys = {2, -1, 2, 0, -1};
        System.out.println("input=" + Arrays.toString(keys));
        System.out.println(CountingPositions.trace(keys, -1, 2, 4));
        String[] labels = {"A", "B", "C", "D", "E"};
        int[] order = CountingPositions.stableOrder(keys, -1, 2, 4);
        String[] result = new String[order.length];
        for (int i = 0; i < order.length; i++) result[i] = labels[order[i]];
        System.out.println("labels=" + Arrays.toString(result));
    }
}
