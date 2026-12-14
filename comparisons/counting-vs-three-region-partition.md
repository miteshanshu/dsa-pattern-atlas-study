# Counting, three-region partition and stable output

## Choose the output contract first

All three methods group categories in linear time, but they preserve different information. I first ask whether an item is only the category number or has a payload that must survive. Then I ask whether original within-group order matters. Complexity alone cannot settle either question.

![Diagram: counting vs three region partition](diagrams/counting-vs-three-region-partition.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Only category numbers?<br/>Count then rewrite is enough"] --> B["Actual records with payload?<br/>Move original references"]
 B --> C["Within-group order may change?<br/>In-place DNF uses fixed scratch"]
 C --> D["Within-group order must stay?<br/>Use stable fresh output"]
 D --> E["Returned references need<br/>linear output storage"]
```

</details>

## Scalar counting and rewrite

For colors [2,0,2,1,1,0], counts are two of every category. Writing two zeros, two ones and two twos is sufficient. It makes a counting scan then n writes, using three counters. Validation can happen while counting, before the first write. This meets linear time and constant extra storage, but not a literal one-pass requirement. General counting over an unbounded int domain is not constant-space just because this three-color case is.

The [compiled count method](../04-arrays/src/main/java/atlas/arrays/ThreeRegionPartition.java) and adjacent insertion baseline are tested against an independent library sort. The library is only the test oracle. Neither production method uses it. Adjacent insertion is useful as a simple correct baseline, but can spend quadratic work moving a block of zeros across a block of twos.

## Swapping actual records

DNF retains each object by moving references. It does not recreate records from counts. It uses fixed scratch words, with exactly n classifications under the promised domain. However, [2A,2B,1X] becomes [1X,2B,2A], so equal-color payload order is lost. Stable sorted numeric output does not prove stable record handling, because the distinct labels are absent from an int array.

The checked tagged entry validates every reference and color before writing. Null elements and bad categories therefore leave the caller's entire array unchanged. Labels are payload and may be null; no branch reads or compares them. These guarantees cost a validation pass in addition to classification.

## Stable fresh output

Count only enough to determine the start of each output group. Then scan the original references from left to right, appending each reference within its assigned group's output range. Because items enter each group in original encounter order, this is stable. The original array stays unchanged, the result array is fresh and immutable item references are shared. O(n) returned references are real storage, even if the fixed counters are O(1) auxiliary words beyond output.

The complete tagged class is independently compiled and tested. Its in-place method is deliberately unstable; its stableCopy method has a distinct ownership contract.

```java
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
```

## Decision, failure conditions and practice

Use count/rewrite when data is only category values and a second phase is allowed. Use DNF when actual records must move, stability is unnecessary and constant scratch storage matters. Use stable fresh output when relative order matters and linear output storage is allowed. None of these is a full general sort for arbitrary integer values around one pivot.

Do not present stableCopy as an in-place alternative. Do not claim every constant-class algorithm has one pass. Do not count self swaps as absent if the code still calls the swap helper. Do not claim a necessary prevalidation scan satisfies a literal one-pass follow-up. [Sort Colors 75](../problem-sets/sort-colors-three-regions.md) tests direct three-class grouping; [Parity 905](../problem-sets/parity-region-boundary.md) tests binary transfer. Return to [source note](../04-arrays/notes/20-sort-0s-1s-and-2s.md), [Arrays](../04-arrays/README.md) or [root](../README.md).
