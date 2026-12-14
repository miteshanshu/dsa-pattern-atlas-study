package atlas.arrays;

import java.util.Arrays;

public final class ThreeRegionDemo {
  private ThreeRegionDemo() {}

  public static void main(String[] args) {
    int[] colors = {2, 0, 2, 1, 1, 0};
    System.out.println(ThreeRegionPartition.sortColorsChecked(colors));
    System.out.println("colors " + Arrays.toString(colors));
    int[] keys = {9, 1, 7, 5, 3, 5};
    System.out.println(ThreeRegionPartition.aroundPivot(keys, 5));
    System.out.println("partition " + Arrays.toString(keys));
    TaggedColorPartition.Item[] tags = {
      new TaggedColorPartition.Item(2, "A"),
      new TaggedColorPartition.Item(2, "B"),
      new TaggedColorPartition.Item(1, "X")
    };
    System.out.println("stable " + Arrays.toString(TaggedColorPartition.stableCopy(tags)));
    TaggedColorPartition.inPlace(tags);
    System.out.println("swapped " + Arrays.toString(tags));
    System.out.println(
        "parity " + Arrays.toString(ThreeRegionPartition.evensFirst(new int[] {3, 1, 2, 4})));
  }
}
