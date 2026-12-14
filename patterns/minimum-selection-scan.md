# Prove the candidate before fixing the prefix

[Sorting Algorithms](../07-sorting-algorithms/README.md) | [Repository](../README.md)

![Diagram: Prove the candidate before fixing the prefix](diagrams/minimum-selection-scan.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Prefix fixed
Suffix starts at i"] --> B["minimum = i
Candidate belongs to suffix"]
 B --> C["Inspect next suffix value"]
 C --> D{"Smaller than current candidate?"}
 D -->|Yes| E["Remember its index"]
 D -->|No| F["Keep candidate"]
 E --> G{"Suffix exhausted?"}
 F --> G
 G -->|No| C
 G -->|Yes| H["Candidate is suffix minimum
Only now fix position i"]
```

</details>

[Editable diagram](diagrams/minimum-selection-scan.mmd) | [SVG](diagrams/minimum-selection-scan.svg)

The useful recognition clue is not the word sorted. It is that I can prove the next answer position by choosing the smallest remaining value. One full suffix scan gives that proof. Repeating it constructs a final prefix.

## Conditions and counterexamples

The keys need a consistent total order. The candidate must refer to an element in the unfixed range. If I fix the next value by swapping, input mutation must be allowed. If I need original indices later, retain them explicitly or use a copy. If I only need a minimum once, one scan is linear; repeating it for every position is quadratic.

A kth-largest query can scan for a maximum k times, but worst-case k=n gives quadratic time. Naming it selection does not make it Quickselect. A task with a linear target or 100000 values may need a different method. A list's sorted prefix is also not enough for binary search until the searched range itself is ordered as required.

## Template implementation and its invariant

```java
    public static void sortWithoutCounters(int[] values) {
        for (int i = 0; i < values.length - 1; i++) {
            int minimum = i;
            for (int j = i + 1; j < values.length; j++) {
                if (values[j] < values[minimum]) minimum = j;
            }
            exchangeIfDifferent(values, i, minimum);
        }
    }

    /** Both indices must be in range; equal indices need no array writes. */
    public static void exchangeIfDifferent(int[] values, int i, int minimum) {
        if (minimum != i) {
            int old = values[i];
            values[i] = values[minimum];
            values[minimum] = old;
        }
    }
```

These two exact library methods keep the minimum scan and guarded exchange separate, without counters. They are compiled and tested independently as well. It assumes a nonnull int array. Before j, minimum names a minimum of [i,j). Initially that range contains only i. Each comparison extends it by one value. The strict update keeps the first tied minimum. At scan end, the whole suffix has been considered.

Before i, the prefix is sorted and no prefix value exceeds a suffix value. One candidate placement extends that prefix. Both loop bounds decrease the unfixed work, so termination follows without a sortedness scan.

## Dry run and what I actually learn

For [5,1,4,1], pass 0 starts at index 0. Seeing 1 at index 1 changes the candidate. Seeing 4 does not. Seeing the second 1 does not because the comparison is strict. minimum=1, not 3. Exchanging gives [1,5,4,1]. Pass 1 selects index 3 and gives [1,1,4,5]. Pass 2 keeps index 2. Six comparisons, two swaps.

The prefix is final by value after every pass, but equal-key identities need not be stable. The displaced 5 can cross other equal 5s even when the selected minimum was the earliest one. [Distant placement](distant-swap-placement.md) handles that separate issue.

## Costs, variants and common mistakes

A complete suffix scan at each i gives n(n-1)/2 comparisons on every value order. Ordinary swapping needs constant extra state and at most n-1 real swaps. Keeping the selected index rather than moving every new record minimum reduces writes, not scan count. A separate minimum scan on every pass does not become linear merely because the array is nearly sorted.

Selecting a maximum and growing the prefix in descending order is symmetric. Selecting a maximum to the right grows an ascending suffix. Stable first-minimum removal uses shifts instead of the template's final exchange. Finding min and max together needs care if the first swap moves the saved maximum; this row does not implement or claim that extension.

Never initialise minimum to 0 for every suffix, compare using subtraction that can overflow, or stop after a pass with no candidate exchange. For [1,3,2], the first pass changes nothing but the task is unfinished.

## Practice, alternatives and revision

[1051 Height Checker](../solutions/height-checker-selection-1051.md) is a small complete selection exercise on a clone. [215](../solutions/kth-largest-bounded-215.md) shows why a rank query is not automatically a reason to sort fully. [41](../solutions/first-missing-positive-placement-41.md) shows a legal direct destination that removes repeated minimum scans. See [practice hints](../problem-sets/selection-sort-practice.md).

When scans are too expensive, consider a heap, partitioning, a bounded-frequency table, or a suitable efficient sorting algorithm, depending on the contract. These are alternatives, not newly completed source rows. Check the [main implementation](../07-sorting-algorithms/notes/02-selection-sort.md) and [pass ledger](../worked-examples/selection-prefix-ledger.md), then explain why minimum selection and in-place movement deserve different proofs.
