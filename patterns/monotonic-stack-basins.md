# Monotonic Stack, close only the newly bounded water layer

## Central idea and recognition

A column formula asks for two maxima around every position. A stack counts a different shape: horizontal water layers closed when a right wall arrives. It retains original indices whose heights are non-increasing from bottom to top. The indices supply widths. Heights alone lose the distances needed for area.

Use this when a left-to-right scan reveals a future boundary that can settle pending earlier positions. Rainwater settles newly bounded horizontal layers. [Daily Temperatures](../problem-sets/rainwater-and-warmer-days.md) settles the first strictly warmer future day. Their push/pop idea is related, but their meanings and output calculations are different. A generic stack name is not a proof that one formula transfers.

## Preconditions and invariant

For rainwater, input heights are nonnegative integers, every bar has width one, input is preserved and total volume uses long. Null and negative heights are rejected; empty input is allowed. The implementation assumes no concurrent external mutation.

Before current index right, pending indices increase from bottom to top and their heights are non-increasing. Every fully settled layer from the processed prefix is counted exactly once. The stack retains the unresolved staircase of possible walls and bottoms. With strict `current > top` popping, equal-height indices remain, so a flat plateau may occupy many stack entries. Calling this stack strictly decreasing would be false.

## Why a pop adds exactly one new layer

When the current height is greater than the top height, pop that top as bottom. If no index remains, there is no left wall and no bounded layer to add. Otherwise the surviving top is left. Its height is at least the popped bottom's height, and the current height exceeds the bottom, so the layer depth `min(height[left],height[right])-height[bottom]` is nonnegative.

The width is the number of positions strictly between the walls, right-left-1. The popped staircase guarantees the intervening interior is at or below the layer's lower level after previously closed lower layers have been accounted for. Thus the slab above bottom's height up to the shorter new wall is now blocked on both sides. Earlier pops count lower vertical levels, or horizontally disjoint regions, not this new slab. If another lower wall is popped, the next slab starts at that wall's height. This separates layers instead of adding the whole basin repeatedly.

Every trapped unit cell eventually obtains its right boundary during the scan. The staircase pops expose its last necessary left boundary and bottom level. The corresponding newly closed slab contains the cell. Cells are neither skipped nor counted twice by the disjoint-layer argument. Equal-height pops can add zero area; retaining them in this variant preserves the non-increasing invariant and leaves the later width to the appropriate surviving wall.

## Template implementation

```java
  public static Work monotonicStack(int[] heights) {
    validate(heights);
    Deque<Integer> pending = new ArrayDeque<>();
    long volume = 0;
    long pushes = 0;
    long pops = 0;
    for (int right = 0; right < heights.length; right++) {
      while (!pending.isEmpty() && heights[right] > heights[pending.peek()]) {
        int bottom = pending.pop();
        pops++;
        if (pending.isEmpty()) break;
        int left = pending.peek();
        int depth = Math.min(heights[left], heights[right]) - heights[bottom];
        int width = right - left - 1;
        // Widen before multiplication. A long destination alone cannot protect int products.
        volume += (long) depth * width;
      }
      pending.push(right);
      pushes++;
    }
    return new Work(volume, heights.length, pushes, pops);
  }
```

This exact method belongs to [RainWater](../04-arrays/src/main/java/atlas/arrays/RainWater.java). Keep its owning class, Work record, validation helper and ArrayDeque/Deque imports. It is not a standalone Java file. The [source note](../04-arrays/notes/23-trapping-rain-water.md) includes the complete class and actual demo.

![Diagram: monotonic stack basins](diagrams/monotonic-stack-basins.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["At right index 3, current height 3<br/>Pending indices 0, 1, 2<br/>Heights 4, 2, 0"] --> B["Pop bottom index 2, height 0<br/>Left index 1 has height 2"]
 B --> C["New layer width 1, depth 2<br/>Add 2, not the full basin"]
 C --> D["Current 3 still exceeds top 2<br/>Pop bottom index 1"]
 D --> E["Left index 0 has height 4<br/>Width 2, depth 1; add 2"]
 E --> F["Push index 3<br/>Pending heights 4, 3<br/>Total so far 4"]
```

</details>

[Editable source](diagrams/monotonic-stack-basins.mmd). This is the same six-bar terrain `[4,2,0,3,2,5]`. A [complete layer walkthrough](../worked-examples/rainwater-layer-accounting.md) continues to the final nine-unit volume.

## Work bound, including the inner loop

Each original index is pushed exactly once. A pop removes that index permanently, so at most n pops occur over the whole run. A successful while iteration performs one pop and constant other work. Failed while checks happen at most once per outer iteration, apart from a bounded final check. With ArrayDeque's amortized constant endpoint operations, total time is O(n). The n outer visits also give a linear lower bound for this implementation. Validation is another linear pass.

Worst-case auxiliary space is O(n). A non-increasing or all-equal array retains all indices under strict popping. An increasing array repeatedly drains shorter pending bars and may keep very little state, but worst-case space is not constant. Work.scans reports n outer visits, Work.pushes reports n, and Work.pops reports actual removals. These counters do not include every comparison or deque allocation.

ArrayDeque endpoint push, pop and peek are the required operations. Searching or removing arbitrary stored elements would change the cost argument. A pop on empty throws, so the guard and the post-pop empty check are separate necessary checks. Indices are nonnull Integer values; the container rejects null entries.

## Equality and related variants

Using `>=` can form another valid rainwater variant if the invariant and plateau representative policy are changed and proved. It is not automatically wrong. This implementation deliberately retains equals. On `[3,1,1,3]`, the later one is popped first and adds a zero-depth layer. Popping the earlier one then uses width two and depth two, adding four. The equal left three remains because the current three is not taller.

For Daily Temperatures, however, equality cannot settle an earlier day because the requested day must be strictly warmer. Popping equal temperatures and reporting the distance would be wrong on `[5,5,6]`: the first five waits two days, not one. A changed equality predicate needs a changed output contract, not just a new stack adjective.

## Mistakes and failure conditions

Do not store heights without indices, use right-left as width, calculate a whole basin after its lower layers were counted, or access the left wall after the stack became empty. Widen before multiplying width and depth. `long area = intWidth * intDepth` can already contain a corrupted product.

A largest-rectangle-in-histogram stack computes areas of solid bars under different limiting-height rules. A water stack counts empty layers above ground. A two-dimensional rainwater problem needs escape-path reasoning, not this one-dimensional staircase. The next source row Container With Most Water has its own proof and is not completed by this guide.

## Practice and revision

Medium [Daily Temperatures, 739](../problem-sets/rainwater-and-warmer-days.md) isolates first-future-greater recognition with increasing hints and a separate complete implementation. Hard [Trapping Rain Water, 42](../problem-sets/rainwater-and-warmer-days.md) uses basin layers. Existing Easy [1299](../problem-sets/replace-elements-with-greatest-element-on-right-side.md) is a suffix-summary warm-up rather than a stack-area problem.

Describe the stack from bottom to top before presenting code. Why is a just-popped bottom not enough without a left wall? Which levels were already counted? Why do equal rainwater walls and equal temperatures need different handling? Prove total pops without multiplying n outer iterations by n possible inner iterations. Compare [columns versus layers](../comparisons/rainwater-columns-vs-layers.md), then return to [Arrays](../04-arrays/README.md) or the [repository root](../README.md). This guide supports only source row 04.23. Later Stack and Monotonic Stack source rows remain unfinished.
