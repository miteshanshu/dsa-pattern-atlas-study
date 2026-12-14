# Lower bound as an insertion contract

[Searching chapter](../06-searching-algorithms/README.md) · [Repository](../README.md)

A boundary template becomes useful only after the output policy is fixed. Search Insert Position asks for a place even when the key does not exist. The general policy here is before equals. That makes the answer the first selected index whose value is at least the target, with the exclusive end as the all-smaller sentinel.

![Diagram: Lower bound as an insertion contract](diagrams/search-insert-lower-bound.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Proven smaller prefix"] --> B["Undecided elements in low to high"]
 B --> C["Proven not-smaller suffix"]
 C --> D["Middle is a valid element, never high"]
 D --> E["False predicate advances low"]
 E --> F["True predicate lowers high"]
 F --> G["At equality of endpoints, regions meet"]
```

</details>

## Preconditions do real work

The selected sequence is nondecreasing and stable during the call. Element access and comparisons are constant time for an int array. With a callback, the predicate must be deterministic for the duration and have false-then-true order. A callback that changes its mind or has two transitions defeats the discarded-region proof. Validating all predicate values costs linear calls, so a logarithmic helper cannot also certify arbitrary monotonicity.

In `[2,4,4,8]`, target `4` produces false, true, true, true. The boundary is `1`. Target `9` produces all false and returns `4`; target `1` produces all true and returns `0`. These are ordinary cases, not exceptions bolted onto the end.

## Template implementation and the invariant

The half-open loop tracks undecided elements `[low,high)`. The answer is a gap in the closed set `[low,high]`. Proven smaller elements are to the left; proven not-smaller elements are to the right. Distinguishing the element interval from the answer's gap interval avoids a common verbal error: the answer can equal `high`, even though an element read cannot.

On `a[middle] < target`, the answer is after `middle`. Otherwise it is at or before `middle`. The search discards only indices excluded by sortedness, and the gap width decreases. When both ends meet, the proven regions join at the desired partition.

The loop in the main class is a runnable template. The whole-array core below is an exact excerpt of the separately compiled official35 class. The library uses the same updates with selected from/to endpoints:

```java
        int low = 0, high = nums.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (nums[middle] < target) low = middle + 1;
            else high = middle;
        }
        return low;
```

## From the gap to other results

`position - from` is the number of selected values smaller than the target. Presence additionally needs `position < to && values[position] == target`. A first equal index uses that presence test, not the gap alone. An upper boundary uses strictly greater values instead and inserts after existing equals. These contracts share a shape but are not interchangeable.

For an array of distinct values, the first true boundary is either the unique matching element or its missing-key gap. For duplicate records, before-equals versus after-equals can affect stable ordering. A key-only int example cannot demonstrate record identity, so do not claim its two policies are observationally identical for all data types.

## Transfer to a version API carefully

Official 278 has versions `1..n`, at least one bad version and a monotone bad predicate. Its inclusive candidate interval `[low,high]` starts with `high = n`, a known candidate, not an exclusive array sentinel. If the midpoint is bad, retain it as `high`. Otherwise use `low = middle + 1`. It never needs `n + 1`, which would overflow an int at the official maximum. This loop resembles lower bound but its endpoint premise is different. Our checked adapter checks `n` and callback nonnull, not the semantic promise that a bad version exists.

## When another approach is better

A tiny range or one-off query may suit a scan. Exact membership without order or rank might suit a set. Repeated insertion into a flat array still moves or copies many values; a different ordered structure may fit that workload, depending on whether rank, duplicate order and iteration are required. Do not sort merely because a question contains insertion. First identify whether the original order is itself part of the result.

The search uses logarithmic probes, constant iterative auxiliary storage and no input writes. A trace, recursive implementation, checked scan and copy-insert operation each have their own costs. These distinctions are part of the pattern, not optional footnotes.

For revision, write the all-false and all-true examples first. Then test one duplicate block. If the same template cannot explain all three, the boundary policy is still unclear. See the [worked trace](../worked-examples/search-insert-gap-trace.md), [comparison](../comparisons/search-insert-gap-versus-mutation.md) and [practice](../problem-sets/search-insert-practice.md).
