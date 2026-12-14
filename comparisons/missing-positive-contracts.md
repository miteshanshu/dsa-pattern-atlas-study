# Missing values need an origin and an input contract

[Searching](../06-searching-algorithms/README.md) | [Repository](../README.md)

![Diagram: Missing values need an origin and an input contract](diagrams/missing-positive-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["What is missing from which universe?"] --> B["Positives starting at 1
Strict increasing subset
Use value minus i minus 1"]
 A --> C["Starting at first stored value
Different origin and formula"]
 A --> D["Unsorted values 0 through n
One missing value
Do not reuse sorted-index count"]
```

</details>

## First settle the universe

The [missing-positive lesson](../06-searching-algorithms/notes/15-find-kth-missing-positive.md) counts absent positive integers starting at 1. At index i there are i+1 known positives at or below a[i], so the missing count is a[i]-(i+1). This formula is about distinct positive values, not arbitrary sorted occurrences.

A shifted-origin variant counts from the first stored value rather than from 1. A mirror of 1060 describes count a[i]-a[0]-i. These are different questions: for [4,7,9,10], the first missing positive is 1, but the first missing integer after the stored origin 4 is 5. Official 1060 metadata confirms a paid Medium problem; its native body and Java snippet were unavailable. The mirror comparison is labeled, not presented as an officially verified judge contract. No purchase or implementation is required for this source row.

## Do not confuse it with one missing value in 0 through n

[Official 268 Missing Number](https://leetcode.com/problems/missing-number/) is free Easy. Its array can be unsorted, contains distinct numbers from 0 through n, and omits exactly one. It is not the same positive missing-rank query. Applying a[i]-i-1 directly to [3,0,1] has no monotone positive-count meaning. That problem permits a separate linear XOR or arithmetic argument under its own contract. This checkpoint does not add an unrelated solution just to expand practice counts.

## Enumeration, gaps and binary threshold

Candidate enumeration checks each positive value up to the answer and uses a monotonically advancing membership cursor. Its time depends on the answer, potentially O(n+k) because the kth missing value is at most n+k. Repeating a binary membership search for every candidate adds needless work. A stale membership flag or an equality branch that never changes the interval can even fail to terminate.

Gap skipping touches each stored value once and subtracts entire empty intervals. It is O(n) time, constant query state, and handles huge gaps without walking each missing value. Binary threshold uses the nondecreasing derived count and O(log(n+1)) probes. It is useful when order is already trusted or one validated snapshot supports many queries. A one-off full check still costs O(n).

## Plateaus, sign errors and exact loop conventions

For [2,3,4], counts are 1,1,1. They are not strictly increasing, but the predicate count>=k remains monotone. For [1,100], counts 0,98 jump over many possible k, so exact count equality is the wrong target. A secondary prose formula adds 1 where its own code subtracts 1; derive the count from the universe instead of copying that typo.

The actual implementation uses [low, high) and stops at low==high. An inclusive interval still needs to examine its last remaining index when low==high. Its middle sequence can differ from the [three-probe ledger](../worked-examples/kth-missing-five-probes.md). Use one invariant throughout. For n>0 the safe probe bound is floor(log2(n))+1, not an unrounded log2(n).

## Ownership and arithmetic decide the API

The trusted array query borrows stable input and does not prove ordering. The snapshot owns a cloned validated array with linear preparation and storage. Long results avoid overflow when generic k+n exceeds int. Official 1539's narrower limits keep its int result safe. See [pattern](../patterns/searching-missing-count-boundary.md), [verified practice](../problem-sets/kth-missing-positive.md) and [original solution](../solutions/kth-missing-positive-1539.md). No benchmark claim is made between these approaches.
