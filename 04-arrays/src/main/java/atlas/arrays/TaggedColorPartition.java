package atlas.arrays;

import java.util.Objects;

/** Payload identity makes stable order observable. */
public final class TaggedColorPartition {
  private TaggedColorPartition() {}

  public record Item(int color, String label) {}

  /** Validates every reference/category before writes; O(n) time/O(1) extra. Not stable. */
  public static void inPlace(Item[] items) {
    validate(items);
    int low = 0, scan = 0, high = items.length - 1;
    while (scan <= high) {
      int color = items[scan].color();
      if (color == 0) swap(items, low++, scan++);
      else if (color == 2) swap(items, scan, high--);
      else scan++;
    }
  }

  /** Stable fresh array retaining the same immutable item references. O(n) time/O(n) output. */
  public static Item[] stableCopy(Item[] items) {
    validate(items);
    int zeros = 0, ones = 0;
    for (Item item : items) {
      if (item.color() == 0) zeros++;
      else if (item.color() == 1) ones++;
    }
    int nextZero = 0, nextOne = zeros, nextTwo = zeros + ones;
    Item[] result = new Item[items.length];
    for (Item item : items) {
      if (item.color() == 0) result[nextZero++] = item;
      else if (item.color() == 1) result[nextOne++] = item;
      else result[nextTwo++] = item;
    }
    return result;
  }

  private static void validate(Item[] items) {
    Objects.requireNonNull(items, "items");
    for (Item item : items) {
      Objects.requireNonNull(item, "item");
      if (item.color() < 0 || item.color() > 2) throw new IllegalArgumentException("color");
    }
  }

  private static void swap(Item[] items, int a, int b) {
    Item saved = items[a];
    items[a] = items[b];
    items[b] = saved;
  }
}
