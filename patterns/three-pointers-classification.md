# Three Pointers through boundary roles

## What the pattern means here

Three Pointers is an exact mapped technique name in the source. It is not one universal algorithm. Here low marks the end of the low-category prefix, scan marks the next unknown and high marks the beginning of the high-category suffix from the other side. There are four regions because three boundaries separate them. The boundaries are not three independently wandering searches.

Start with [the color note](../04-arrays/notes/20-sort-0s-1s-and-2s.md), [Dutch National Flag](dutch-national-flag-regions.md) and [in-place swapping](in-place-swapping.md). All values must belong to a known ordered three-class domain. Group order may change internally. Mutation is allowed. A literal promised one-pass solution should not be confused with a checked wrapper that scans for invalid input first.

## Derive movement from evidence

Before low, every value is zero. Between low and scan, every value is one. Between scan and high, values are unknown. After high, every value is two. With [1,2,0], inspecting the first one advances scan to 1. Swapping the two to high imports zero into scan. If scan also advanced, the loop would stop and leave [1,0,2], wrong. Keeping scan lets that zero swap to low and finish [0,1,2].

![Diagram: three pointers classification](diagrams/three-pointers-classification.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 1,2,0<br/>low=0 scan=0 high=2"] --> B["Accept 1<br/>scan becomes 1"]
 B --> C["Move 2 to high<br/>1,0,2; high becomes 1"]
 C --> D["Advancing scan now is wrong<br/>it would skip imported 0"]
 D --> E["Keep scan at 1<br/>classify imported 0"]
 E --> F["Swap with low<br/>0,1,2; unknown empty"]
```

</details>

The zero branch can advance scan because its incoming low item is a known one when low<scan. With low==scan, it is a self swap and there is no displaced unknown. This is why movement differs between superficially similar swaps. "I swapped, so move both pointers" is not a proof.

This method belongs to the linked [complete helper](../04-arrays/src/main/java/atlas/arrays/ThreeRegionPartition.java), with Result and swap defined there. Null is rejected through java.util.Objects. The input domain is promised, not fully prevalidated. A broken promise may throw after mutation. The official 75 adapter uses this method because the official domain already guarantees only 0/1/2.

## Template implementation

```java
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
```

## Costs and alternatives

Each iteration decreases high-scan+1 once. That proves exactly n classifications even though scan may remain numerically fixed through several high swaps. The method uses three index variables and fixed counters, so auxiliary storage stays constant. It is not necessary that every index increases. A boundary can decrease, and another can stay, provided a bounded variant strictly decreases.

A count-and-rewrite solution is linear too, with two phases. General adjacent ordering can be quadratic. Stable grouping of tagged items can use a fresh array rather than this unstable swapping loop. Binary partition can collapse one class and use a known prefix plus scan, as in [parity 905](../problem-sets/parity-region-boundary.md).

## When three pointers are the wrong clue

Three Sum also uses three indices, but one is an anchor and the other two eliminate sorted candidate pairs. It does not use this four-region classification proof. A linked-list slow/fast pair with a predecessor has three references but a different invariant. A variable-size window preserves a contiguous range property rather than permuting categories. Choose the statement of what each region means before counting variables.

Missing colors create empty regions, not special branches. All ones still require n classifications. All twos may repeatedly hold scan at zero while high shrinks. A final unknown at scan==high must be processed. Tagged 2A/2B can reverse, so no stable payload promise is valid. Try [Sort Colors 75](../problem-sets/sort-colors-three-regions.md), compare [counting and regions](../comparisons/counting-vs-three-region-partition.md), then return to [Arrays](../04-arrays/README.md) or [root](../README.md).
