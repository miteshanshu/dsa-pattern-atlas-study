# The contract of the difference array

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## What the class promises

- `applyUpdates(n, updates)` takes a length and a batch of inclusive updates, each `[l, r, delta]`, and returns the final array. It rejects a null batch, a null update, a ragged update row, a negative length and an update outside the array with `NullPointerException` or `IllegalArgumentException`, before any mark is written.
- An empty batch is legal and returns an array of zeros; a length of zero is legal and returns an empty array.
- Every mark and every running total is kept in `long`, so a hundred thousand updates over one cell cannot overflow.
- The class writes its own marks array and retains no reference to the caller's updates; later edits to the input rows do not change a returned result.

## What the problem methods promise

- `coverages(n, ranges)` treats each inclusive range as an update of `+1` and returns the coverage count of every index, rejecting a ragged range row the same way.
- `isCovered(ranges, left, right)` answers problem 1893 inside its official universe: every value of every range and of `left` and `right` stays within `1` to `50`, and the method builds the coverage of that universe and scans the asked span for a zero.
- `canZero(nums, queries)` answers problem 3355 by comparing coverage against values, and rejects a negative value with `IllegalArgumentException`, since a negative cell can never rise to zero by decrementing.
- `maxSumAfterPermutation(nums, requests)` answers problem 1589 and returns the best total modulo `1e9 + 7` as an `int`; the multiplication of a frequency by a value is done in `long` before the reduction.

![Diagram: the contract](../diagrams/diffarray-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reject null and ragged updates"] --> B
 B["Reject updates outside the array"] --> C
 C["Updates first, one prefix walk"] --> D
 D["Marks and totals in long"] --> E
 E["Empty batch returns zeros"]
```

</details>


## What the class does not promise

No interleaving: the shape applies every update and reads the array once at the end, and a task that mixes updates and reads needs a dynamic structure with its own contract. No partial read: the marks alone are not the array, and the prefix walk is part of every answer. No timing claim: the tests check answers against direct walks, not speed.
