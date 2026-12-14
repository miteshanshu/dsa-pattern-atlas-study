# The contract of the Imos class

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## What the class promises

- `addRange(diff, l, r, delta)` marks an inclusive range on a marks array that has one spare cell. It rejects a null array, an inverted range, a negative start and a stop mark outside the array with `NullPointerException` or `IllegalArgumentException`, before any mark is written.
- `addCyclic(diff, l, r, delta)` treats the marks array as a circle of `diff.length - 1` points and splits a wrapped range into two ordinary ranges. It rejects a point outside the circle.
- `sweep(diff)` returns the running sums, one per point, and drops the spare cell. It rejects a null array.
- `applyUpdates(n, updates)` takes a line of `n` points and a batch of inclusive updates, each `[l, r, delta]`, and returns the final values. It rejects a null batch, a null update, a ragged update row, a negative length and a range outside the line. An empty batch returns zeros.
- `countPositive`, `maxValue`, `argmaxFirst` and `coveredCount` read the answer from the values. `maxValue` and `argmaxFirst` reject an empty line. `argmaxFirst` returns the smallest index of the maximum.
- Marks and running sums are kept in `long`.

## What the problem methods promise

- `numberOfPoints(nums)` answers problem 2848: one mark pair per car on `int` marks, and the count of points whose running total is above zero.
- `minMoves(nums, limit)` answers problem 1674: two mark pairs per symmetric pair on the sum axis `2..2 * limit`, and the answer is `n` plus the lowest running sum.
- `bestRotation(nums)` answers problem 798: one cyclic range per nonzero element, and the answer is the smallest rotation with the lowest running loss. The method splits a wrapped range inline rather than calling the class.

![Diagram: the contract](../diagrams/imos-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reject null and inverted ranges"] --> B
 B["Reject stop marks off the array"] --> C
 C["Marks first, one sweep after"] --> D
 D["Marks and totals in long"] --> E
 E["Empty batch returns zeros"]
```

</details>

## What the class does not promise

No interleaving: the shape applies every update and reads once at the end. No partial read: the marks alone are not the values, and the sweep is part of every answer. No timing claim: the tests check answers against direct walks, not speed. No online verdict: the saved official records carry no Java method templates, so the method names are our own.
