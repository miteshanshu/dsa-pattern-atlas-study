# Subtract nested counts, not answers of another kind

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Set partition first

Let U contain all nonempty positional subarrays of one fixed input. Let A(t) contain ranges whose distinct count is at most t. For integer K, A(K-1) is a subset of A(K). Their set difference contains exactly the ranges with distinct count K. Taking cardinalities gives exact(K) = countAtMost(K) - countAtMost(K-1). Both calls must use the same input and counting convention.

This algebra needs an integer-valued statistic and nested cumulative sets. It does not need a sliding window. An efficient window is a separate tool for computing each cumulative count. For a real-valued statistic, subtracting thresholds K and K-1 usually leaves an interval of values, not equality.

## Compute each cumulative count

Add the new token to a positive-frequency map. While support exceeds the limit, expire one left occurrence and erase a key at zero. The earliest repaired left gives all valid suffixes ending here: starts left through right. Add right-left+1 to a long. No earlier discarded start can recover merely by extending right, because extension cannot remove its excess distinct values.

For [1, 2, 1, 2, 3], A(2) has 12 ranges and A(1) has five. Their difference is seven. The [ledger](../worked-examples/exact-distinct-ledger.md) confirms both values with actual code.

## Exact implementation route

The public twoPass method and private atMost method are in the [complete tested class](../src/main/java/atlas/window/ExactDistinctWindow.java), embedded in the [main note](../notes/10-exactly-k-distinct-elements.md). K 0 returns zero before K-1 is used. Public negative targets are rejected. The helper never receives a negative limit from twoPass.

## Complexity and alternatives

Two expected-linear scans remain expected O(n). Only one map is needed in each helper invocation. A mathematical key bound is min(n, K+1), counting the transient insertion before repair. Do not allocate an array of K+1 just because that bound exists: K can be Integer.MAX_VALUE and token values are unrestricted ints. The [frontier form](exact-distinct-frontiers.md) fuses contributions with two maps.

## Failure conditions and revision

Subtracting longestAtMost(K-1) from longestAtMost(K) has no set-cardinality meaning. For [1, 2, 1] and K 2 it gives 3-1=2, while the longest exact-K range has length three. Likewise, subtracting witnesses cannot create an exact witness. Signed-sum examples need a valid cumulative counting algorithm, often prefix frequencies, rather than copying this repair loop. Practice transfers are in the [problem set](../problem-sets/exact-distinct-practice.md).

## Visual explanation

![Diagram: Subtract nested counts, not answers of another kind](../diagrams/exact-distinct-subtraction.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Universe: nonempty positional subarrays"] --> B["A K: at most K distinct"]
 B --> C["A K-1: nested subset"]
 B --> D["A K without A K-1"]
 C --> E["Subtract its cardinality"]
 E --> D
 D --> F["Exact count, not length subtraction"]
```

</details>
