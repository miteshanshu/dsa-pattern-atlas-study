# Fused tracking versus repeated queries

I first ask what repeats. Three separate scans over the same input are not the same cost as a fresh full search for every candidate. Both can look like extra loops, but their iteration counts are different.

Read [Maximum & Minimum Element](../04-arrays/notes/03-maximum-and-minimum-element.md) and [Single-Pass Tracking](../patterns/single-pass-tracking.md). This comparison concerns read-only summaries. It does not authorize changing the input to simplify a loop.

## The choices

### Min/max and first indices

Two scans or one fused scan both take linear time and constant auxiliary space. The change is pass count, not Big O.

### Salary after two exclusions

Three scans or a fused total-and-bounds scan both take linear time and constant auxiliary space. The final exclusion rule stays the same.

### Strict interior occurrences

Repeated witness searches have quadratic worst-case time. Global boundary summaries make that worst case linear with constant auxiliary state.

### Already linear interior count

Bounds then count and bounds with multiplicities are both linear and constant-space. Extra counters and their stronger invariant avoid a second input read.

The exact methods and tests are in [ArrayExtremaTracker](../04-arrays/src/main/java/atlas/arrays/ArrayExtremaTracker.java), [SalaryTrackingPractice](../04-arrays/src/main/java/atlas/arrays/SalaryTrackingPractice.java) and [InteriorCountPractice](../04-arrays/src/main/java/atlas/arrays/InteriorCountPractice.java).

## A constant number of scans is still linear

Two min/max scans each make n-1 value comparisons. Their sum is 2(n-1). The fused source method has two independent value comparisons per later element, also 2(n-1). Both use constant auxiliary state. One implementation may have a different practical loop cost, but these counts do not measure a real machine's speed.

Salary's three scans find the minimum, maximum and total. The fused method carries all three together. Both read a linear number of elements, validate their positive course domain and leave the input unchanged. Calling the baseline quadratic would be wrong.

## Repeated candidate searches are different

For each potential strict interior occurrence, the direct method searches for both a smaller and a greater witness. Some candidates find them early, so its best case can be linear overall. An all-equal input makes every candidate search the whole array, giving quadratic worst-case work. That is a real repeated-query cost.

A two-pass method first learns the global minimum and maximum, then tests each value against them. An occurrence has both witnesses exactly when it is strictly inside those bounds. This removes the repeated witness searches, takes linear time and uses constant state.

## Why a one-pass count needs more than two values

Final bounds do not say how many positions equal those bounds. Keep their multiplicities as the prefix grows. A new extreme resets its own count. Equality increments it. The opposite bound and count stay valid unless their own comparison says otherwise.

At exit, if the bounds differ, minimum occurrences and maximum occurrences are disjoint excluded positions. Subtract both counts. If all values are equal, both counters describe the same positions. Return zero first rather than subtracting the same whole array twice.

The final bound-count method remains linear. It trades a stronger invariant and a few more scalar fields for no second traversal. The simpler two-pass method can be a sensible choice when rereading is cheap and the smaller proof is preferable.

![Diagram: fused tracking vs repeated queries](diagrams/fused-tracking-vs-repeated-queries.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["What gets repeated?"] --> B["Separate complete scans<br/>for min, max and sum"]
 B --> C["Fuse independent summaries<br/>Linear stays linear<br/>Fewer passes, same Big O"]
 C -. "Different baseline" .-> D["For each candidate, search again<br/>for smaller and greater witnesses"]
 D --> E["Carry global bounds and counts<br/>Quadratic worst case becomes linear<br/>The stronger invariant matters"]
 E -. "Different output requirement" .-> F["Need an immediate label<br/>for each earlier position?"]
 F --> G["Future values can change that label<br/>A final scalar count does not prove<br/>immediate per-position output is possible"]
 style C fill:#e5f2ed,stroke:#347568
 style E fill:#e5f2ed,stroke:#347568
```

</details>

[Editable decision comparison](diagrams/fused-tracking-vs-repeated-queries.mmd).

## The requested output can block a shortcut

A final scalar count can wait until the full input has arrived. That does not mean every position can be permanently classified at its first read. The initial five is interior in [5,1,9], but not in [5,5,5]. Its first read alone cannot distinguish those futures.

Likewise, value extrema ignore permutation, but their first original indices do not. A later ordered-pair task imposes another restriction. Do not reuse a global range subtraction as proof of a legal ordered difference.

## Similar exclusions, different meanings

In [Average Salary](../problem-sets/average-salary-excluding-the-minimum-and-maximum-salary.md), the documented duplicate-accepting course extension removes one occurrence of each extreme. In [Strict Interior Count](../problem-sets/count-elements-with-strictly-smaller-and-greater-elements.md), every occurrence equal to either extreme is excluded. On [2,2,10,10,6], salary retains three occurrences while strict interior has one. A shared min/max vocabulary does not make those contracts interchangeable.

## Choose and verify

Use the plain separate scans when they make the proof easiest. Fuse independent summaries when the final answer needs only those summaries. Add extreme counters when they really replace a required reread. Keep a second pass when it makes ownership and output handling clearer. Do not invent an asymptotic win where the baseline was already linear.

The tests compare with sorted first-index, sorted retained-salary BigDecimal and sorted boundary-run oracles. They check actual examples, duplicates, all-equal input, full-int cases, null and input preservation. No runtime benchmark or full-project completion claim follows from those tests.

[Recognition guide](../PATTERN-RECOGNITION.md) | [Pattern guide](../patterns/single-pass-tracking.md) | [Repository root](../README.md)
