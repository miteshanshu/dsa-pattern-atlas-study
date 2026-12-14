# Dutch National Flag as a four-region invariant

## Name, central idea and recognition

The name describes arranging three colors in a fixed order. The algorithm keeps four regions during the work because some items are still unknown. I find that fourth region more useful than memorising three pointer names. Known regions are evidence already established, not guesses about values that have not been inspected.

Use this when there is a constant-size three-class decision and a permutation is allowed to change within-group order. A general pivot supplies the categories less, equal and greater. The pivot need not occur. An absent pivot gives an empty equal interval, not an error. Read [the source note](../04-arrays/notes/20-sort-0s-1s-and-2s.md) and [Three Pointers](three-pointers-classification.md) first for color validation and ownership contracts.

## Invariant, maintenance and termination

Our form keeps zeros/ones/unknown/twos in that order. The bounds are 0<=low<=scan<=high+1<=n. Swapping a low-category value to low grows the low region. The displaced middle-category value can immediately join the end of the middle region. A middle value grows only the middle region. A high-category value joins the high suffix, but its replacement remains unknown.

![Diagram: dutch national flag regions](diagrams/dutch-national-flag-regions.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["At every loop test"] --> B["Before low: all 0"]
 B --> C["From low to scan, excluded end<br/>all 1"]
 C --> D["From scan through high<br/>not yet classified"]
 D --> E["After high: all 2"]
 E --> F["Each branch removes exactly<br/>one unknown item"]
 F --> G["n unknown items become zero<br/>exactly n classifications"]
```

</details>

Every unknown-region item leaves it only after its category is inspected. A high swap can make the same numeric array index inspected again, but it imports a different still-unknown logical item. All swaps preserve the multiset. The integer variant high-scan+1 starts at n and drops by one in every iteration. At zero, all three known regions are adjacent and cover the array.

This exact compiled method belongs inside ThreeRegionPartition, which supplies its fixed-size Result record and private swap helper. Compile the [complete class](../04-arrays/src/main/java/atlas/arrays/ThreeRegionPartition.java), not this excerpt alone. It uses Objects.requireNonNull and Integer.compare. No subtraction can overflow the classification.

## Template implementation

```java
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
```

## Worked example and limits

Take [9,1,7,5,3,5] around pivot 5. Move 9 to the high end, importing 5. Accept 5 into the equal region. Move 1 to low, then move 7 high, importing 3. Move 3 to low, and finally accept the remaining 5. The demo returns [1,3,5,5,7,9] and equal interval [2,4). The fact that this example ends fully sorted is incidental. [3,1,5,9,7] around 5 keeps [3,1] in the left region, which is not sorted.

Exactly n classifications and at most n swap calls give linear time and constant auxiliary words. Self swaps are included. No recursive quicksort or sorting stack is hidden in this helper. Princeton's Quick 3way performs this type of partition and then recursively sorts the outer groups, which is a different complete algorithm. Its scan starts after an already accepted pivot item; our external-pivot helper starts at zero and classifies all n items.

## Variants, alternatives and failures

Color 0/1/2 can specialize the comparisons into a switch. A checked color wrapper adds a validation scan. A stable fresh-output version counts group sizes and writes original references in input order into group ranges. Counting then rewriting scalar colors discards payload identity and is not that stable record solution. A binary predicate needs only two groups; an unbounded number of unknown classes needs another strategy.

Do not move the pivot by retaining only an array index whose cell may change. Our pivot is a copied primitive value. Do not return a single "pivot index" when equal values occupy a whole interval. Empty equal regions are legal. Do not advance scan after a high swap or confuse group ordering with full sorting. [Sort Colors 75](../problem-sets/sort-colors-three-regions.md) directly practices the invariant. [Parity 905](../problem-sets/parity-region-boundary.md) is its binary relative. Return to [Arrays](../04-arrays/README.md), [comparison](../comparisons/counting-vs-three-region-partition.md) or [root](../README.md).
