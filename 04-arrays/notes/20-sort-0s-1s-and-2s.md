# Sort 0s, 1s and 2s through shrinking unknown regions

## The central idea and why it exists

If an array contains only three ordered categories, I do not need to discover a general order between arbitrary values. I need three contiguous groups. Zeros go first, ones next and twos last. The useful question is not "which element is the smallest?" but "which region can accept the value I am looking at?" That changes comparison sorting into classification.

The original source maps this row to [Dutch National Flag](../../patterns/dutch-national-flag-regions.md) and [Three Pointers](../../patterns/three-pointers-classification.md). Those are linked separately because the first names the region invariant and the second explains the boundary roles and movement. Three variables alone do not make an algorithm correct.

## Preconditions, ownership and prerequisites

Use [array traversal](01-array-traversal.md), [in-place swapping](../../patterns/in-place-swapping.md) and [linear complexity](../../02-time-and-space-complexity/notes/07-linear-complexity-o-n.md). Every input value must be 0, 1 or 2. A pivot partition of arbitrary integers produces ordered groups, not necessarily a sorted array within each outer group. Negative values and 3 are invalid colors, even though they are ordinary valid ints.

The helpers mutate the caller's array. A second reference sees the changes. Null is rejected. Empty and singleton arrays are supported library extensions. The checked entry point validates every category before changing anything, so a late invalid value leaves the entire input unchanged. The promised entry point assumes the color precondition. Breaking it can throw after earlier writes. That is not a transactional API.

## Start with repeated adjacent ordering

A simple baseline inserts each next value into the already sorted prefix by swapping it left across larger neighbors. Each strict exchange repairs one inversion. It uses constant extra words but can make quadratic work on a long run of twos followed by zeros. Already sorted values make only a linear scan. This is correct but wastes the fact that the value domain has size three. The compiled sortColorsByAdjacentInsertion method keeps this baseline testable.

## Intermediate approach, count then rewrite

Count how many zeros, ones and twos occur. Then write each category that many times. The count phase and output phase are linear, using three counters. Invalid input is detected during counting, before any write. This is often the easiest solution when array entries are just color numbers. It is two phases, so it does not satisfy a literal one-pass follow-up.

Rewriting is not a solution for objects whose payload must survive. A counter cannot recreate a record's label, timestamp or other fields. A stable fresh-output variant must retain actual item references. The [comparison](../../comparisons/counting-vs-three-region-partition.md) separates those requirements.

## Optimized region invariant

Keep low, scan and high. Before each loop test, [0,low) is zero, [low,scan) is one, [scan,high] is unknown, and (high,n) is two. Initially the known regions are empty. An empty half-open interval is allowed, so low can equal scan. The closed unknown interval is empty when scan equals high+1.

Inspect the category at scan. For zero, swap it with low and advance both boundaries. If low was strictly before scan, the displaced value was a known one. If low equalled scan, the self swap changes nothing, and both empty middle boundaries still move correctly. For one, advance only scan. For two, swap with high and decrease high. Do not advance scan. The incoming item was unknown and must be classified next.

![Diagram: 20 sort 0s 1s and 2s](../diagrams/20-sort-0s-1s-and-2s.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2,0,1<br/>low=0 scan=0 high=2"] --> B["Inspect 2, swap with high<br/>1,0,2; high=1<br/>scan stays 0"]
 B --> C["Inspect imported 1<br/>scan=1"]
 C --> D["Inspect 0, swap with low<br/>0,1,2<br/>low=1 scan=2"]
 D --> E["scan exceeds high<br/>unknown region empty"]
```

</details>

## Detailed dry run and proof

For [2,0,1], low=scan=0 and high=2. The first two moves to index 2, leaving [1,0,2], high=1 and scan=0. Inspect that imported one and advance scan to 1. The zero now swaps with low, giving [0,1,2], low=1 and scan=2. Since scan>high, there is no unknown value left. The equal region is [1,2), containing the single one.

Every branch preserves all known regions and the input multiset. Each branch reduces high-scan+1 by exactly one. Starting at n and never going below zero, this quantity proves termination after exactly n classifications. At termination the invariant covers the whole array. This proves grouping, preservation and termination separately, rather than relying on a few sample outputs.

## Runnable Java implementation

The complete class includes baseline, count/rewrite, checked and promised color entry points, full signed-int pivot partition, parity transfer and counted result boundaries. Swap calls include self swaps. Classifications exclude the separate checked validation pass.

```java
package atlas.arrays;

import java.util.Objects;

/** Three-class ordering, not a general sort of the outer regions. */
public final class ThreeRegionPartition {
  private ThreeRegionPartition() {}

  /** Equal keys occupy [equalStart,equalEnd); classification count excludes validation. */
  public record Result(int equalStart, int equalEnd, int classifications, int swapCalls) {}

  /** Checks all categories before any write. Two linear scans, constant auxiliary words. */
  public static Result sortColorsChecked(int[] values) {
    validateColors(values);
    return sortColorsPromised(values);
  }

  /**
   * Requires only 0,1,2. One classification loop, exactly n classifications. Null is rejected. A
   * violated domain may throw after earlier writes. Swap calls include self swaps. No stability
   * promise for associated records.
   */
  public static Result sortColorsPromised(int[] values) {
    Objects.requireNonNull(values, "values");
    int low = 0, scan = 0, high = values.length - 1;
    int inspections = 0, swaps = 0;
    while (scan <= high) {
      int color = values[scan];
      inspections++;
      switch (color) {
        case 0 -> {
          swap(values, low++, scan++);
          swaps++;
        }
        case 1 -> scan++;
        case 2 -> {
          // The incoming high item is unknown, so scan must stay here.
          swap(values, scan, high--);
          swaps++;
        }
        default -> throw new IllegalArgumentException("requires categories 0,1,2");
      }
    }
    return new Result(low, high + 1, inspections, swaps);
  }

  /** Linear count then rewrite. Invalid input leaves the whole array unchanged. */
  public static void sortColorsByCounts(int[] values) {
    Objects.requireNonNull(values, "values");
    int[] counts = new int[3];
    for (int value : values) {
      if (value < 0 || value > 2) throw new IllegalArgumentException("requires categories 0,1,2");
      counts[value]++;
    }
    int out = 0;
    for (int color = 0; color < 3; color++) {
      for (int remaining = counts[color]; remaining > 0; remaining--) values[out++] = color;
    }
  }

  /** Adjacent insertion baseline: O(n squared) worst, O(n) best, O(1) extra. */
  public static void sortColorsByAdjacentInsertion(int[] values) {
    validateColors(values);
    for (int next = 1; next < values.length; next++) {
      int position = next;
      while (position > 0 && values[position] < values[position - 1]) {
        swap(values, position, position - 1);
        position--;
      }
    }
  }

  /**
   * Full signed-int pivot partition. Mutates the same array; pivot need not occur. Exactly n
   * classifications; O(n) time/O(1) extra. Outer regions are not sorted.
   */
  public static Result aroundPivot(int[] values, int pivot) {
    Objects.requireNonNull(values, "values");
    int low = 0, scan = 0, high = values.length - 1, inspections = 0, swaps = 0;
    while (scan <= high) {
      int order = Integer.compare(values[scan], pivot);
      inspections++;
      if (order < 0) {
        swap(values, low++, scan++);
        swaps++;
      } else if (order > 0) {
        swap(values, scan, high--);
        swaps++;
      } else scan++;
    }
    return new Result(low, high + 1, inspections, swaps);
  }

  /** One forward binary partition. Same returned reference, no within-group order guarantee. */
  public static int[] evensFirst(int[] values) {
    Objects.requireNonNull(values, "values");
    int firstOdd = 0;
    for (int scan = 0; scan < values.length; scan++) {
      // Works for negative odd numbers too; remainder == 1 would not.
      if ((values[scan] & 1) == 0) swap(values, firstOdd++, scan);
    }
    return values;
  }

  private static void validateColors(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int value : values) {
      if (value < 0 || value > 2) throw new IllegalArgumentException("requires categories 0,1,2");
    }
  }

  private static void swap(int[] values, int a, int b) {
    int saved = values[a];
    values[a] = values[b];
    values[b] = saved;
  }
}
```

## Complexity, pass count and stability

The promised color loop has exactly n iterations, at most n swap calls and constant auxiliary words including its fixed-size result record. The count of swap calls equals the number of zero and two values, even when a call exchanges a cell with itself. Reading a cached category once per loop is not the same as making only one primitive equality comparison. A switch is classification, not a claim about machine instruction counts.

The checked workflow first reads n values for validation, then performs n classifications. It is O(n) time and O(1) extra, but two scans. Already grouped and all-one arrays still need n classifications. No worst-to-best adaptivity claim follows from zero swaps. The adjacent baseline has O(n squared) worst-case work; counting and DNF are linear for this fixed domain.

DNF is not stable for tagged records. Starting with [2A,2B,1X], successive high swaps produce [1X,2B,2A]. The two equal-color records reversed. Equal numeric output hides this problem. The separate tagged helper offers a stable fresh array with O(n) returned references, retaining the original immutable item objects and leaving the input unchanged. Fixed counters are auxiliary words; the returned array is linear output storage.

## Pattern recognition and failure conditions

Three known categories, arbitrary input order, in-place grouping and no stable payload order are strong DNF clues. If the task asks only for binary grouping, two boundaries can be simpler, as in [parity](../../problem-sets/parity-region-boundary.md). If it asks for a window sum, three pointers do not justify partitioning. If the colors are arbitrary unknown integers, first discovering their order is a different problem. If a general pivot is used, values below it remain unsorted among themselves.

## Edge cases and mistakes

Handle missing categories, all one category, self swaps, empty input and singleton input. Use scan<=high, not scan<high, or the last unknown may be skipped. Reset no boundary in the loop. Never advance scan after a high swap. Do not silently treat every nonzero/nonone input as two in a checked API. Compare full signed ints with Integer.compare, not subtraction. A stable array copy is not an in-place algorithm merely because the original item objects are shared.

## Practice by difficulty

Easy [Sort Array By Parity 905](../../problem-sets/parity-region-boundary.md) transfers the known-prefix idea to binary classes. Medium [Sort Colors 75](../../problem-sets/sort-colors-three-regions.md) directly uses the four-region invariant and promised-domain one-pass adapter. Both have increasing hints, independent explanations and compiled ordinary-instance adapters. No Hard problem is invented to fill a category. These transfers do not complete later source rows automatically.

## Revision and interview questions

Why does low advance with scan after a zero? Because the displaced low value is a known one, except at a harmless self swap. Why does scan stay after a two? Because its replacement came from the unknown region. What proves O(n) despite revisiting a position? The unknown count falls once per classification, and the logical item changes after a high swap. Can a pivot partition sort arbitrary values? No, only their relation to the pivot is ordered. Can the checked method be called one pass? No, its validation is a separate scan.

Return to [Arrays](../README.md), the [pattern comparison](../../comparisons/counting-vs-three-region-partition.md), [recognition guide](../../PATTERN-RECOGNITION.md) or [repository root](../../README.md). Exact practice and technical sources are recorded in the current source ledger. No online submission or personal solved-problem claim is made.
