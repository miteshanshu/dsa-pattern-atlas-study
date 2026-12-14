# Choose between range buckets, exact counts and digit passes

[Sorting chapter](../README.md) | [Repository root](../../README.md) | [Bucket Sort](../notes/09-bucket-sort.md)

## Ask what a bucket represents

A counting-sort slot represents one exact key. A bucket-sort slice represents an ordered range containing potentially different keys. A radix pass represents one digit's value and depends on stable composition across passes. These are related distribution ideas, not interchangeable algorithms.

![Diagram: bucket-counting-radix](../diagrams/bucket-counting-radix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Independent sorting choices<br/>Choose by domain and guarantee"] ~~~ B["Counting<br/>One exact key per slot<br/>Time n plus range"]
 B ~~~ C["Bucket<br/>Ordered ranges plus local sorting<br/>Cost depends on occupancy"]
 C ~~~ D["Radix<br/>Stable passes over digits<br/>Cost includes pass count and radix"]
 D ~~~ E["Comparison sort<br/>No numeric projection required<br/>Choose stability and worst case"]
```

</details>

## Counting exact keys

Counting sort costs O(n+r) for key-range size r. Prefix sums and stable placement preserve record payloads. It is attractive when r is manageable. Sparse keys across the entire signed int domain make a direct count array inappropriate. Range buckets instead choose b independently of the full range, accepting local comparisons inside slices.

## Range buckets

Bucket sort has distribution cost O(n+b) and a local sorting cost. With insertion inside buckets, total time is O(n+b+sum m_j squared). Expected linear time requires a suitable probability model and b proportional to n. A monotone map makes bucket order meaningful. A bad distribution can make local insertion quadratic.

Our integer implementation derives endpoints from observed data and retains only the unconditional occupancy bound. The normalized [0,1) method is the direct setting for the fixed-interval uniform analysis. This distinction prevents an appealing expectation argument from quietly being attached to a different input model.

## Stable digit composition

The preceding [Radix Sort](../notes/08-radix-sort.md) makes a stable pass for each fixed-width digit. Its time includes pass count and digit radix, not an assumption of uniform full-value distribution. A later pass must preserve the order established by earlier less-significant digits. Range bucket sort normally performs one full-value distribution followed by complete local sorts instead.

## Comparison fallback

When keys are arbitrary comparable objects or the distribution is not useful, comparison sorting has fewer numeric assumptions. Stable merge sort offers O(n log n) worst-case time with merge workspace. Heap sort offers O(n log n) worst-case time without a second n-sized merge array but is not stable. The output contract, worst-case requirement and memory budget decide the choice.

## Failures that reveal the difference

Using hash remainders and concatenating them is not ordered range distribution. Omitting local sorting is not full bucket sort. Calling every frequency bucket algorithm this source row would blur the later Sort by Frequency topic. Replacing insertion by another local method changes the time and stability argument. A diagram that connects these choices as stages would also be wrong, so the choice guide lists alternatives without sequence arrows.

Try `[1000000000,0,999999999]`, many equal values, an adversarial narrow cluster and labeled equal keys. Decide which approach you would use and state the range, stability and cost conditions. Then compare with [Value Distribution](../patterns/value-distribution.md), [Per-Bucket Sorting](../patterns/per-bucket-sorting.md) and the [practice contracts](../problem-sets/bucket-contract-practice.md).
