# A swap preserves occurrences, not equal-key order

[Sorting Algorithms](../07-sorting-algorithms/README.md) | [Repository](../README.md)

![Diagram: A swap preserves occurrences, not equal-key order](diagrams/distant-swap-placement.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start: 2A 2B 1C"] --> B["Distant swap indices 0 and 2"]
 B --> C["1C 2B 2A
A crossed B: unstable"]
 C --> D["Restart: 2A 2B 1C
Try stable movement instead"]
 D --> E["Save C
Shift B, then A right"]
 E --> F["Insert C
1C 2A 2B"]
 F --> G["Three writes, zero pair swaps
Tie order preserved"]
```

</details>

[Editable diagram](diagrams/distant-swap-placement.mmd) | [SVG](diagrams/distant-swap-placement.svg)

A correct destination does not tell me how to move a value there. Selection sort makes a distant exchange between the next output position and the minimum's old position. That preserves the multiset with two array writes, but can reorder unrelated equal keys.

## Template implementation and preconditions

Use a swap when both endpoints are valid, the original array may change, and the displaced value can remain in the unfixed region. Hold one endpoint in a temporary variable before overwriting it. If i equals minimum, skip the exchange. Neither endpoint needs an arithmetic key calculation.

```java
    public static void exchangeIfDifferent(int[] values, int i, int minimum) {
        if (minimum != i) {
            int old = values[i];
            values[i] = values[minimum];
            values[minimum] = old;
        }
    }
```

This exact complete library method assumes a nonnull array and in-range indices. It performs two array-slot writes per real swap. The local old assignment is not an array write. A swap with self could perform writes without changing the array, which is why this library guards it.

## Correctness is separate from stability

The two original endpoint values each survive exactly once. Every other position stays unchanged. Thus the multiset is preserved, and if the candidate is the suffix minimum, moving it into i extends the final prefix. The old value from i stays in the suffix and can be handled later.

For [2A,2B,1C], move C into 0 and A into 2. The result [1C,2B,2A] is sorted by key, but B now precedes A. Strict `<` in the candidate scan does not prevent this crossing. Tracking only integer values would miss it, so the tagged-object tests check references.

## Stable variant and dry run

Save the first suffix minimum. Shift each intervening value one slot right from the minimum index back toward i. Insert the saved minimum at i. For [2A,2B,1C], save C, write B into index 2, write A into index 1, then write C into index 0. The result is [1C,2A,2B].

The moved minimum crosses no equal minimum because the scan selected the first occurrence. The intervening range keeps its own order under a one-slot shift. Repeating therefore preserves equal-key order. stableItems in the [complete library](../07-sorting-algorithms/src/main/java/atlas/sorting/MinimumSelection.java) implements this rule and validates all objects before mutation.

For displacement d, shifting takes d array writes plus one insertion. Across all passes, the shift count equals the original strict inversions: each shifted key is strictly greater than the selected first minimum, and each removed inversion is charged once. Total writes also include one insertion for every nonzero displacement. A reverse-distinct array has quadratic shifting work. The swapping version has only linear many writes but is unstable. Both still make quadratic comparisons.

## Conditions where the pattern fails

An index-placement task may provide a direct target such as value v belonging at v-1. That is not permission to index there without checking the value range. [First Missing Positive](../solutions/first-missing-positive-placement-41.md) checks 1<=v<=n and avoids equal-target swaps, so duplicates cannot cause an infinite loop. Selection sorting never uses values as indices, so it accepts every signed int without that range check.

If original order or input ownership must be preserved, work on a copy or choose a nonmutating approach. If adjacent moves are the only permitted operation, a distant exchange is not one legal unit. Bubble's inversion count applies to adjacent swaps, not this exchange schedule. If writes must be globally minimal, do not confuse a linear bound with optimality: [2,3,1] takes two selection swaps, four array writes, while rotating the cycle can place all three values with three array writes. This is a counterexample to write optimality, not a new cycle-sort implementation.

## Practice and revision

[1051](../solutions/height-checker-selection-1051.md) preserves the original by sorting a clone. [215](../solutions/kth-largest-bounded-215.md) does not need to reorder at all under its bounded-key solution. [41](../solutions/first-missing-positive-placement-41.md) uses safe direct placement instead of scanning for a minimum. Compare [adjacent exchange repair](adjacent-exchange-repair.md), [minimum scans](minimum-selection-scan.md) and the [scan/write guide](../comparisons/selection-scans-swaps-and-stability.md).

Before using the template, name both endpoints, prove they are valid, state what can be displaced and count array writes separately from local assignments. Then decide whether equal-key identity matters. A sorted output alone cannot prove stability.
