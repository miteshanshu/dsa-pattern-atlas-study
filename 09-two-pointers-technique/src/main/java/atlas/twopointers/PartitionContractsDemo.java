package atlas.twopointers;

import java.util.Arrays;
import java.util.Random;

public final class PartitionContractsDemo {
    public static void main(String[] args) {
        int[] original = {91, 4, 1, 4, 0, 3, 4, -91};
        int[] binary = original.clone();
        System.out.println("binary=" + PartitionContracts.lessThan(binary, 1, 7, 4));
        System.out.println(Arrays.toString(binary));
        int[] fixed = original.clone();
        System.out.println("pivotFinal=" + PartitionContracts.pivotFinal(fixed, 1, 7, 1));
        System.out.println(Arrays.toString(fixed));
        int[] split = original.clone();
        System.out.println("hoare=" + PartitionContracts.hoareSplit(split, 1, 7));
        System.out.println(Arrays.toString(split));
        int[] stable = original.clone();
        System.out.println("stable=" + PartitionContracts.stableLessThan(stable, 1, 7, 4));
        System.out.println(Arrays.toString(stable));
        int[] rank = original.clone();
        System.out.println("rank3=" + PartitionContracts.selectInPlace(rank, 1, 7, 3, new Random(15)));
    }
}
