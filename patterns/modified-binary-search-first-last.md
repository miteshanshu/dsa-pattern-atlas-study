# Modified binary search keeps equality as a candidate

[Main note](../06-searching-algorithms/notes/07-first-and-last-occurrence.md) · [Repository](../README.md)

The modification is small in code but important in the proof. A match answers whether target exists. An endpoint needs a stronger answer: no better match exists on the chosen side. Save the match, then search only the side which could improve it.


![Diagram: Modified binary search keeps equality as a candidate](diagrams/modified-binary-search-first-last.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Unknown half-open interval plus saved match"] --> B["Probe a middle inside the interval"]
 B --> C["Smaller value: discard middle and left"]
 C --> D["Larger value: discard middle and right"]
 D --> E["Equal value: save middle as fallback"]
 E --> F["First needs left; last needs right"]
 F --> G["Strict shrinkage ends with no improvement"]
```

</details>

## Preconditions and recognition

Use this pattern on a nondecreasing random-access range whose contents do not change during search. Equal values are contiguous. First and last occurrence, count of an equal key and endpoints of a duplicate block are direct fits. A single arbitrary matching position is a weaker request and can return on equality instead.

## Template implementation

```java
private static int endpoint(int[] values, int low, int high, long target,
                                boolean first, List<Step> steps) {
        int saved = -1;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (values[middle] == target) saved = middle;
            if (steps != null) steps.add(new Step(first, low, high, middle, saved));
            // Equality keeps a candidate, then searches for a better endpoint.
            if (values[middle] > target || (first && values[middle] == target)) high = middle;
            else low = middle + 1;
        }
        return saved;
    }
```

The helper receives an optional diagnostic list. Passing null adds no history allocation. `saved` is always minus one or a verified equal index. The half-open interval contains every still-possible improvement. For first occurrence, equality removes middle and everything later from the improvement search, but saves middle before removing it. For last occurrence, equality removes middle and everything earlier. Strict comparisons reject a side using sortedness.

This is different from keeping middle inside the interval. Keeping a saved index separately allows strict progress even when every value equals target. Each iteration reduces high minus low, so the loop terminates. At termination there is no better candidate left. That proves first-position minimality or last-position maximality, rather than merely presence.

## Worked example and failure conditions

For `[2,2,2,9]` and target two, first search saves index two then one then zero. Last search saves two and rejects nine. Returning at the first equality could give two for both endpoints, which loses two copies. Expanding from index two works but can touch every item on an all-equal array.

The [trace](../worked-examples/first-last-equality-and-saved-candidates.md) uses a different mixed array with exact low/high/middle transitions. The [comparison](../comparisons/first-last-endpoints-boundaries-and-expansion.md) derives the equivalent half-open equal interval.

Do not apply the discard rule to unsorted input. Do not assume an arbitrary Java binarySearch hit is the first duplicate. Do not search for target+1 at a numeric limit. Do not turn an insertion position into a present endpoint without checking equality.

## Complexity and alternatives

One endpoint uses O(log(m+1)) time and constant auxiliary space. Two endpoints have the same bound. A trace stores logarithmically many steps; sortedness validation is linear. If the task only needs the size of a run, subtracting upper and lower boundaries avoids any output loop. If it needs every index, emitting k indices costs O(k) in addition to searching. If it needs sorted positions from unsorted values, counting smaller and equal values can beat sorting for a single query.

The library also provides a full linear scan and a two-boundary implementation. These are compared by independent tests, not assumed equivalent because their code looks similar. [Practice](../problem-sets/first-last-occurrence-practice.md) and [solutions](../solutions/first-last-34-and-2089.md) show both the fit and the case where another method is preferable. The already reviewed [lower-bound pattern](lower-bound-first-true-partition.md) and [upper-bound note](../06-searching-algorithms/notes/06-upper-bound.md) give the monotone-predicate view.
