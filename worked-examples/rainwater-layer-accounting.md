# Rainwater layer accounting, four additions make nine

The input is `[4,2,0,3,2,5]`. Its column depths are `[0,2,4,1,2,0]`. This walkthrough reaches the same total by horizontal layers, keeping original indices and showing every stack change. The [stack guide](../patterns/monotonic-stack-basins.md) gives the invariant and exact compiled template. The [source note](../04-arrays/notes/23-trapping-rain-water.md) gives all algorithms.

## Build the pending staircase

At right=0, height four has no earlier wall. Push index zero. Pending indices are `[0]`, with heights `[4]`, total zero.

At right=1, height two is no taller than four. Nothing closes. Push one. Pending indices are `[0,1]`, heights `[4,2]`, total zero.

At right=2, height zero is no taller than two. Push two. Pending indices are `[0,1,2]`, heights `[4,2,0]`. The descending staircase is unresolved, not a declaration that water cannot exist.

## Current height three closes two layers

At right=3, height three exceeds the top zero. Pop bottom=2. Left=1 survives at height two. Width is 3-1-1=1. Depth is min(2,3)-0=2. Add two units above index two between vertical levels zero and two. Total becomes two.

The current three still exceeds the new top height two. Pop bottom=1. Left=0 survives at height four. Width is 3-0-1=2. Depth is min(4,3)-2=1. Add two units, one each above indices one and two between levels two and three. Total becomes four. This slab sits above the earlier zero-to-two slab rather than counting it again.

The current three does not exceed the remaining four. Stop popping and push index three. Pending indices are `[0,3]`, heights `[4,3]`.

## Current two waits, then five closes the rest

At right=4, height two does not exceed three. Push four. Pending indices are `[0,3,4]`, heights `[4,3,2]`. Total stays four.

At right=5, height five exceeds two. Pop bottom=4. Left=3 has height three. Width is 5-3-1=1. Depth is min(3,5)-2=1. Add one unit above index four, between levels two and three. Total becomes five.

Five still exceeds the new top three. Pop bottom=3. Left=0 has height four. Width is 5-0-1=4. Depth is min(4,5)-3=1. Add four units across indices one through four, between levels three and four. Total becomes nine. The earlier lower slabs are not added again.

Five exceeds the remaining four. Pop bottom=0. The stack is now empty, so there is no surviving left wall and no layer to add. The pop still counts as an event. Push index five. Pending is `[5]`, and the complete scan returns nine.

![Diagram: rainwater layer accounting](diagrams/rainwater-layer-accounting.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["At right 3, pop height 0<br/>Width 1 times depth 2 = 2"] --> B["Still at right 3, pop height 2<br/>Width 2 times depth 1 = 2"]
 B --> C["At right 5, pop height 2<br/>Width 1 times depth 1 = 1"]
 C --> D["Still at right 5, pop height 3<br/>Width 4 times depth 1 = 4"]
 D --> E["Pop height 4 with no left wall<br/>Add 0, then push final index"]
 E --> F["New layers: 2 + 2 + 1 + 4 = 9<br/>Columns: 0 + 2 + 4 + 1 + 2 + 0 = 9"]
```

</details>

[Editable source](diagrams/rainwater-layer-accounting.mmd).

## Reconcile cells rather than trusting the sum

Index one gets one unit from the width-two slab and one from the final width-four slab, totaling two. Index two gets two from the first slab, one from the width-two slab and one from the width-four slab, totaling four. Index three gets one from the width-four slab. Index four gets one from its width-one slab and one from the width-four slab, totaling two. Endpoint indices get zero. This reproduces the complete column profile.

There are six pushes and five pops, including the final unbounded pop. Four pops add positive volume. Counting only positive additions would understate stack work. Counting each slab as a whole unfilled rectangle from ground zero would overstate volume.

## Plateau check

For `[3,1,1,3]`, strict popping retains both one-height indices. At final three, pop the later one first. The surviving earlier one has the same height, so the new layer depth is zero. Pop that earlier one next. The surviving left wall is three, width two and depth two, so add four. The equal left wall three remains because current three is not taller. This stack is non-increasing, not strictly decreasing.

An alternative equality policy can be correct, but it changes which plateau representative survives. It must preserve widths and layer coverage. For [first warmer days](../problem-sets/rainwater-and-warmer-days.md), equality cannot resolve a day because the required future temperature is strictly greater. Do not borrow a rainwater plateau policy without checking the target meaning.

## Revision

Trace `[5,4,1,2]` and explain why only one unit is trapped. Then trace `[Integer.MAX_VALUE,0,0,Integer.MAX_VALUE]`. The latter total is 4,294,967,294 and the width-two product must be widened before multiplication. Compare [columns versus layers](../comparisons/rainwater-columns-vs-layers.md), then return to [Arrays](../04-arrays/README.md) or the [repository root](../README.md). This walkthrough does not add later source-row coverage.
