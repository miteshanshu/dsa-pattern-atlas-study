package atlas.arrays;

import java.util.Arrays;

public final class ArrayRangeEditsDemo {
  private ArrayRangeEditsDemo() {}

  public static void main(String[] args) {
    int[] storage = {2, 8, 10, 77, 88, 99, 123};
    int size = ArrayRangeEdits.insertBlock(storage, 3, 1, new int[] {4, 6});
    System.out.println("after block insertion = " + Arrays.toString(Arrays.copyOf(storage, size)));
    System.out.println("capacity stays = " + storage.length);
    System.out.println("unused last slot = " + storage[6]);
    size = ArrayRangeEdits.eraseInterval(storage, size, 1, 3);
    System.out.println("after interval erasure = " + Arrays.toString(Arrays.copyOf(storage, size)));
    System.out.println("new logical size = " + size);
    int[] source = {2, 8, 10};
    System.out.println(
        "fresh block result = "
            + Arrays.toString(ArrayRangeEdits.insertedCopy(source, 1, new int[] {4, 6})));
    System.out.println("source remains = " + Arrays.toString(source));
    int[] zeros = {1, 0, 2, 3, 0, 4, 5, 0};
    ArrayMutationPractice.duplicateZerosBackward(zeros);
    System.out.println("fixed-length zero expansion = " + Arrays.toString(zeros));
    int[] repeated = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
    int unique = ArrayMutationPractice.uniqueByCompaction(repeated);
    System.out.println("unique count = " + unique);
    System.out.println(
        "stable unique prefix = " + Arrays.toString(Arrays.copyOf(repeated, unique)));
  }
}
