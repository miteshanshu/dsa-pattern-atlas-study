# Rainwater, compare columns with horizontal layers

The output is the same total water, but the algorithms settle different facts. I choose an approach from what information the caller needs and what state I can prove sufficient. Counting two pointers is not enough to choose a loop, and seeing nested loops is not enough to call an algorithm quadratic.

## Shared model and baseline

All methods use the same fixed original profile of nonnegative unit-width bars. They preserve input, reject null and negative heights and return long volume. Empty input holds zero water. The [compiled class](../04-arrays/src/main/java/atlas/arrays/RainWater.java) includes a quadratic baseline that scans both inclusive sides at each position. Its n(n+1) scan visits make the repeated work explicit. The common validation pass is separate.

Each optimized method relies on the same physical restriction: water needs a real wall on both sides and spills over the lower limiting wall. They differ in when the necessary evidence becomes available and which geometric pieces are counted.

## Prefix/suffix arrays, retain exact answers to repeated questions

[Prefix-Suffix Maximum](../patterns/prefix-suffix-maximum.md) stores the inclusive maximum before and after every column. Each column gets an explicit level. It is easy to compare a printed profile with a diagram and to explain errors at a particular position. Three passes take Theta(n) time and two arrays take Theta(n) auxiliary space.

This is a useful first implementation and an independent cross-check. If the caller wants all water depths, an output array is already necessary. The separate waterByColumn method uses a suffix array plus a running prefix summary, retaining O(n) auxiliary space beyond the result. A total-only API does not need to pay for per-position summaries.

## Two pointers, retain only enough opposite-side evidence

[Two Pointers](../patterns/rainwater-two-pointers.md) has constant auxiliary state and Theta(n) time. It chooses the smaller maximum of the processed outside ranges. The opposite processed wall and the current bar together prove that the other true inclusive maximum cannot be the smaller one. The selected column is final even though the rest of the opposite range is unread.

Choose it for a total with tight memory requirements. It does not require sorted heights. Do not explain it with the sorted pair-sum inequality, which eliminates candidates rather than settling water. It can be correct with other branch formulations, but a current-endpoint branch and a processed-maximum branch need their own matching invariants.

## Monotonic stack, settle layers when a closing wall arrives

[Monotonic Stack](../patterns/monotonic-stack-basins.md) takes Theta(n) time and O(n) worst-case auxiliary space. A pop exposes a bottom and its surviving left wall. The current bar is the new right wall. Width times newly bounded depth gives one horizontal slab. The [complete trace](../worked-examples/rainwater-layer-accounting.md) proves those additions reach the same nine-unit total as column depths.

Choose it to understand boundary-triggered resolution and to transfer the pending-index idea to first-future-greater problems. The tradeoff is more state and a more demanding no-double-counting argument. An increasing profile can cause many pops at one index, but total pops over the whole scan remain at most n. An all-equal profile can retain n indices under strict popping, even with zero trapped water.

![Diagram: rainwater columns vs layers](diagrams/rainwater-columns-vs-layers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Unit-width 1D trapped water<br/>Keep original terrain positions"] --> B["First derive inclusive column depth<br/>Smaller of two maxima minus height"]
 B --> C["Choice for visible summaries or all depths<br/>Prefix and suffix maxima"]
 C --> D["Alternative for total with constant extra state<br/>Processed-maximum two pointers"]
 D --> E["Alternative for closing-boundary reasoning<br/>Monotonic stack layers"]
 E --> F["Linear time, different state and proof<br/>Choose from the required output"]
 F --> G["Different geometry or escape paths?<br/>Derive a new contract first"]
```

</details>

[Editable source](diagrams/rainwater-columns-vs-layers.mmd).

## Same example, different work counters

For `[4,2,0,3,2,5]`, every implementation returns nine. The baseline reports 42 scan visits, prefix arrays report 18 and the two-pointer loop reports six. The stack reports six outer visits, six pushes and five pops. Its six scans do not mean only six total operations. These are deliberately named counters, not hardware speed measurements.

The two-pointer algorithm is best on auxiliary space for a total-only result. That does not make prefix arrays incorrect or the stack useless. They expose different invariants and outputs. The code does no timing benchmark, so these operation counts do not establish which method is fastest on a particular machine.

## Failure cases that separate the patterns

On `[5,4,1,2]`, a left maximum alone overfills the one. A real smaller right wall caps it. On `[3,1,1,3]`, strict-pop stack equality retains plateaus and later adds one zero-depth layer before the positive layer. On `[5,5,6]`, a first-warmer-days stack must not resolve the first five at the equal five. The same stored indices need a different output meaning.

Sorting changes ground adjacency. Summing pairwise container areas double-counts water and solves a different problem. Two-dimensional terrain can leak around a wall, so neither one-dimensional pointer nor layer proof applies unchanged. Negative heights and varying widths require a new model rather than a quiet extension. For full nonnegative int heights, long total and long-before-product arithmetic are necessary even though the official 42 bounds fit int.

## Practice order and review

Use existing Easy [1299](../problem-sets/replace-elements-with-greatest-element-on-right-side.md) to practice strict suffix summaries, then Medium [739](../problem-sets/rainwater-and-warmer-days.md) for first strictly warmer indices and Hard [42](../problem-sets/rainwater-and-warmer-days.md) for exact volume. The shared practice guide gives increasing hints and separate original solutions. No personal solve or online acceptance is claimed.

For each method, state what a completed step settles, what state remains, and why later input cannot invalidate counted output. Explain auxiliary space separately from returned storage. Show a plateau trace and an overflow counterexample before treating a concise loop as understood.

Return to the [source note](../04-arrays/notes/23-trapping-rain-water.md), [Arrays](../04-arrays/README.md) or [repository root](../README.md). This comparison does not complete later Container With Most Water, Stack or other mapped occurrences.
