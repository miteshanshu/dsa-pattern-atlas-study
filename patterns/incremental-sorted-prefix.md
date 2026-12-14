# Sorted Prefix Maintenance

I keep the values already consumed in sorted order, then incorporate the next value. This lets the next pass search an ordered region instead of starting from an arbitrary array. It is the first exact source mapping for [Insertion Sort](../07-sorting-algorithms/notes/03-insertion-sort.md), not a claim that those prefix positions are final.

[Repository](../README.md) · [Sorting chapter](../07-sorting-algorithms/README.md) · [Element shifting](saved-key-shifting.md) · [Worked ledger](../worked-examples/insertion-gap-ledger.md)

## Recognize the state before choosing the search

Look for one-at-a-time arrival, a small unsorted extension of an ordered region, or input with few strict inversions. Ask what the prefix contains. For insertion it contains exactly the original consumed occurrences, not the smallest values of the whole array. A future smaller value can become the new first key. Selection's prefix contains globally selected minima and has a different proof.

The precondition is an order that compares keys consistently. In the int library every comparison is relational, not subtraction. The input array is mutable, and capacity for its original values already exists. This pattern by itself provides no efficient way to insert into the middle of a fixed contiguous representation. [Shifting](saved-key-shifting.md) supplies that operation. For linked nodes, sorted output maintenance instead changes links after a predecessor search.

![Diagram: insertion reasoning](../diagrams/incremental-sorted-prefix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: 4, 2, 3, 2<br/>Consume first 4"] --> B["Consumed: 4<br/>Unread: 2, 3, 2"]
 B --> C["Insert 2<br/>Consumed: 2, 4"]
 C --> D["Insert 3<br/>Consumed: 2, 3, 4"]
 D --> E["Insert later 2 after earlier 2<br/>Consumed: 2, 2, 3, 4"]
 E --> F["No unread values<br/>Whole sequence sorted"]
 B -.-> G["Prefix positions may change<br/>These are not final minima"]
```

</details>

## Template implementation and proof

Before pass i, values [0..i) is sorted and has the consumed input multiset. Save the next key. Larger predecessors are exactly the suffix of this prefix that belongs after it. Move that suffix right in reverse index order, then place the key. The new consumed region has one additional occurrence, is ordered internally, and leaves the unconsumed suffix intact. Initialization uses a one-value prefix. Termination consumes the full array.

```java
public static void insertConsumedValues(int[] values) {
    for (int i = 1; i < values.length; i++) {
        int key = values[i];
        int hole = i;
        while (hole > 0 && values[hole - 1] > key) {
            values[hole] = values[hole - 1];
            hole--;
        }
        if (hole != i) values[hole] = key;
    }
}
```

This teaching template requires a nonnull array. The [complete compiled library](../07-sorting-algorithms/src/main/java/atlas/sorting/PrefixInsertion.java) rejects null explicitly and provides exact work counters, binary upper-bound search, tagged identity tests and bounded trace output. It does not call an external sorting routine.

For [4, 2, 3, 2], consume 4 alone. Inserting the first 2 produces [2, 4]. Inserting 3 produces [2, 3, 4]. The last 2 goes after the earlier 2 and before 3, yielding [2, 2, 3, 4]. These are growing sorted multisets. Prefix position 0 was 4 after initialization and 2 after the next pass. That change is allowed and expected.

## Costs and failure conditions

Let I count strict input inversions. A linear predecessor scan shifts once per inversion and performs at most one additional failed key comparison per pass. Time is Theta(n+I) for nonempty input, O(1) auxiliary state. Ordered and equal-only arrays are linear; distinct reverse arrays are quadratic. Under a uniform random permutation of distinct keys, expected I=n(n-1)/4. Do not use that average for a different distribution without evidence.

An array can be nearly sorted in several different senses. Count the actual inversions before claiming a runtime. One far-right small value can cause n-1 shifts in one pass yet still allow linear total work. A large reverse prefix does not. If a problem explicitly needs O(n log n) general sorting or input reaches 100000 with unrestricted disorder, this linear-search array insertion is not a complete fast solution.

Binary search is a variant for finding the insertion gap. It needs the same ordered-prefix invariant, and stable insertion uses upper bound after equals. It does not avoid the contiguous movement. A balanced ordered structure or frequency index changes the representation rather than making an array shift logarithmic. Two already sorted runs can be merged without inserting each new value separately.

## Practice, mistakes and revision

[Easy 88](../solutions/merge-sorted-array-backward-88.md) is a case where existing sorted runs justify a different schedule. [Medium 147](../solutions/insertion-sort-list-stable-147.md) preserves sorted consumed nodes without an array gap. [Hard 1649](../solutions/create-sorted-array-frequencies-1649.md) asks for strict rank counts, so its large bound suggests a frequency index. Increasing hints are in [practice](../problem-sets/insertion-sort-practice.md).

Do not confuse consumed with globally smallest, stop after one stationary key, or assume all prefix operations are logarithmic because binary search is available. In [1, 2, 0], the first insertion is stationary and the final key still must move. An incorrect early exit leaves the array unordered.

For revision, say exactly which occurrences belong to the prefix before and after a pass. Explain initialization, maintenance and termination. Then state the separate representation cost. The prefix invariant proves order and preservation; the shifting count explains performance. This page covers the named 07.03 mapping, not later merge or order-statistic source rows.
