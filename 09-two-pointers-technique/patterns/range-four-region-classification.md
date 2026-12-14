# A shrinking unknown range with four certified regions

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## Recognition and preconditions

Use this pattern when one item can be classified into three ordered groups in constant time, arbitrary within-group order is allowed and mutation is permitted. It is not enough that a task contains three pointers. [Whole-color sorting](../notes/14-dutch-national-flag.md) is a special case. A copied pivot creates less/equal/greater groups on arbitrary ints, but it does not sort arbitrary values within each group.

The [complete standalone template](../native/dutch-flag-template/ThreeWayRange.java) accepts a trusted half-open [from,to). The [checked implementation](../src/main/java/atlas/twopointers/ThreeClassRanges.java) rejects null or invalid bounds first. Returned equalStart/equalEnd are absolute indices into the same array. They are not offsets from from. No allocation proportional to the range is needed for the partition itself.

## Invariant and maintenance

The four facts are [from,low)<pivot, [low,mid)==pivot, [mid,high] unknown and [high+1,to)>pivot. Outside [from,to) is untouched. The array remains a permutation of its original occurrences. Those facts hold initially because known regions are empty.

A less item belongs at low. If low<mid, the former low item was equal and can occupy the just-classified mid cell. Growing both boundaries keeps it in the equal region. If low==mid there is no displaced distinct item. An equal item simply grows the equal interval. A greater item belongs at high. Shrinking high certifies that cell, while mid must classify whatever was imported. No other cells cross certified regions without the relevant justification.

The same physical value can equal another value without being the same logical occurrence. Swaps preserve both occurrences, even when they are indistinguishable scalar ints. The tagged version makes this conservation visible. The potential high-mid+1 drops by exactly one each iteration. It cannot go below zero while the loop is active. At zero, mid=high+1 and no unknown gap remains, establishing the postcondition.

## Template implementation

```java
public final class ThreeWayRange {
    private ThreeWayRange() {}
    /** Trusted non-null input and valid [from,to). Returns the half-open equal interval. */
    public static int[] partition(int[] values, int from, int to, int pivot) {
        int low = from, mid = from, high = to - 1;
        while (mid <= high) {
            int order = Integer.compare(values[mid], pivot);
            if (order < 0) {
                int saved = values[low]; values[low++] = values[mid]; values[mid++] = saved;
            } else if (order > 0) {
                int saved = values[mid]; values[mid] = values[high]; values[high--] = saved;
            } else mid++;
        }
        return new int[] {low, high + 1};
    }
}
```

## Trace and exact cost

Call ThreeClassRanges.partition(values,from,to,pivot). In the [compiled ledger](../worked-examples/flag-unknown-ledger.md), from 1/to 7 contains six colors, so exactly six classifications occur. A high-swap reuses mid but still consumes one unknown item. Self swaps count as calls in this teaching implementation. If a caller skips self swaps, its counter formula changes, not its asymptotic bound.

For k selected items the kernel uses k Integer.compare calls and at most k swap calls. Auxiliary space is constant. Validation, output copying and stable scattering must be accounted for separately. The current library uses long counters; bounds are still int indices consistent with Java arrays. No comparator callback can mutate the pivot or array during classification.

## Variants and failure boundaries

A right-scanning mirror is possible if all regions and proofs are mirrored. Adding a right-end prescan to avoid high-high swaps needs its own bounds and comparison accounting. It is not automatically faster. Three-way quicksort adds recursion on the outer groups and separate total-cost analysis. Binary classification needs fewer regions. More than three classes do not follow by merely renaming pointers.

If stable record order is required, use a [fresh stable scatter](../worked-examples/flag-tagged-stability.md) or another stable algorithm, not this swap proof. If the output asks for a unique home per value, use [destination placement](../../solutions/first-missing-positive-placement-41.md), whose potential counts newly fixed homes. Both loops may recheck an index, but their reasons for progress differ.

Revision questions follow the preconditions. May equalStart==equalEnd? Yes, pivot may be absent. Are outer groups sorted? No. Why can the checked color wrapper call general pivot 1 partition? Its completed validation proves that less/equal/greater mean 0/1/2. Does that remain literal one pass overall? No, it adds the validation pass. [Practice](../problem-sets/flag-boundary-practice.md).

![Diagram: range four region classification](../diagrams/range-four-region-classification.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Selected range [from,to)"] --> B["Known less [from,low)"]
 B --> C["Known equal [low,mid)"]
 C --> D["Unknown [mid,high]"]
 D --> E["Known greater [high+1,to)"]
 E --> F["Prefix before from and suffix from to<br/>are never written"]
 F --> G["Potential = high-mid+1<br/>one less every classification"]
```

</details>

[Editable diagram](../diagrams/range-four-region-classification.mmd) | [SVG](../diagrams/range-four-region-classification.svg)
