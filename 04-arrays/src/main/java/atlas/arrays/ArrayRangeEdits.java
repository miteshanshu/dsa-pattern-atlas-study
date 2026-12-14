package atlas.arrays;

import java.util.Arrays;
import java.util.Objects;

/** Ordered block edits distinguish active size from physical capacity. */
public final class ArrayRangeEdits {
  private ArrayRangeEdits() {}

  /** Nonaliasing block required. All validation precedes mutation. Returns the new active size. */
  public static int insertBlock(int[] storage, int size, int gap, int[] block) {
    checkSize(storage, size);
    Objects.requireNonNull(block, "block");
    if (gap < 0 || gap > size) throw new IndexOutOfBoundsException("gap");
    if (block == storage) throw new IllegalArgumentException("block aliases storage");
    if (block.length > storage.length - size)
      throw new IllegalStateException("insufficient capacity");
    if (block.length == 0) return size;
    for (int read = size - 1; read >= gap; read--) storage[read + block.length] = storage[read];
    for (int i = 0; i < block.length; i++) storage[gap + i] = block[i];
    return size + block.length;
  }

  /** Every component of values is used. Fresh output permits values and block to alias. */
  public static int[] insertedCopy(int[] values, int gap, int[] block) {
    Objects.requireNonNull(values, "values");
    Objects.requireNonNull(block, "block");
    if (gap < 0 || gap > values.length) throw new IndexOutOfBoundsException("gap");
    int[] result = new int[Math.addExact(values.length, block.length)];
    for (int i = 0; i < gap; i++) result[i] = values[i];
    for (int i = 0; i < block.length; i++) result[gap + i] = block[i];
    for (int i = gap; i < values.length; i++) result[block.length + i] = values[i];
    return result;
  }

  /** Removes [from,to) stably and explicitly clears vacated int slots, not the inactive suffix. */
  public static int eraseInterval(int[] storage, int size, int from, int to) {
    checkSize(storage, size);
    if (from < 0 || to < from || to > size) throw new IndexOutOfBoundsException("interval");
    int removed = to - from;
    if (removed == 0) return size;
    for (int read = to; read < size; read++) storage[read - removed] = storage[read];
    int newSize = size - removed;
    Arrays.fill(storage, newSize, size, 0);
    return newSize;
  }

  private static void checkSize(int[] storage, int size) {
    Objects.requireNonNull(storage, "storage");
    if (size < 0 || size > storage.length) throw new IllegalArgumentException("size");
  }
}
