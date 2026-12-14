package atlas.twopointers;

import java.util.Arrays;

public final class ZeroRestorationDemo {
    public static void main(String[] args) {
        int[] source = {0, 7, 7, 7, 7};
        int[] plain = source.clone(), swapped = source.clone(), guarded = source.clone();
        System.out.println("Input: " + Arrays.toString(source));
        System.out.println("Copy then fill: " + ZeroRestoration.copyThenFill(plain));
        System.out.println("Zero-gap swaps: " + ZeroRestoration.zeroGapSwaps(swapped));
        System.out.println("Changed slots: " + ZeroRestoration.changedSlotsOnly(guarded));
        System.out.println("Same final values: " + Arrays.toString(guarded));
        System.out.println("Second call: " + ZeroRestoration.changedSlotsOnly(guarded));
    }
}
