# Sliding Median Proof

[Sliding Window](../README.md) | [Repository root](../../README.md)

## The invariants

Let `L` be the multiset of live values in the lower half and `U` the multiset of live values in the upper half. A value is live when it is in the window. After each step the following hold.

1. Every value in `L` is at most every value in `U`.
2. `|L| = |U|` or `|L| = |U| + 1`.
3. The top of each heap, or the end key of each ordered map, is a live value.

Claim: when the window holds `k` values, the largest value of `L` is the middle value for an odd `k`, and the largest of `L` with the smallest of `U` are the two middle values for an even `k`.

![Diagram: Sliding Median Proof](../diagrams/sliding-median-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["L is at most U, sizes differ by 0 or 1"] --> B
 B["Add: join the half the value fits"] --> C
 C["Remove: find the half by the top of L"] --> D
 D["One crossing restores the sizes"] --> E
 E["Median is read at the edge"]
```

</details>

[Editable diagram](../diagrams/sliding-median-invariant.mmd).

## Why the edge gives the median

By the first invariant, sorting `L` and then `U` gives the sorted window. By the second, `L` holds the first `ceil(k/2)` values. For an odd `k` the middle value has rank `(k + 1) / 2`, which is the last value of `L`. For an even `k` the two middle values have ranks `k / 2` and `k / 2 + 1`. Here `|L| = |U| = k / 2`, so they are the last value of `L` and the first value of `U`.

## Add keeps the order

A new value `v` goes to `L` if `v` is at most the top of `L`, or if `L` is empty, and to `U` otherwise. In the first case `v` is at most the top of `L`, which is at most everything in `U`. In the second case `v` is above the top of `L`, so it is above everything in `L`. The first invariant holds either way. The sizes change by one on one side, so the difference is now between -1 and 2.

## Remove finds the right half

A leaving value `v` is live, so it is in `L` or in `U`. If `v` is below the top of `L`, it cannot be in `U`, because everything there is at least the top of `L`. If `v` equals the top of `L`, a copy is in `L`. If `v` is above the top of `L`, it is not in `L`, so it is in `U`. Copies of one value may sit in both halves, and they are interchangeable, because the invariants speak of values and counts only. The sizes change by one on one side.

## One crossing restores the sizes

Before the step the difference `|L| - |U|` was 0 or 1. After an add or a remove it is between -1 and 2. If it is 2, the top of `L` moves to `U`. It is at most everything in `U`, so the first invariant holds, and the difference is 0. If it is -1, the smallest of `U` moves to `L`. It is at least everything in `L`, and the difference is 0. Otherwise nothing moves. In every case the difference is 0 or 1 again. The code balances after each add and after each remove, so the difference is always inside the range when it is checked.

## Lazy deletion keeps the tops live

In the heap class a removal does not touch the heap. It adds one to the owed count of that value, and it lowers the live size of the half that holds the value. The heap now holds the live values plus the owed ones. After the removal, and after every move, the code discards the top while its value is owed. Each discard lowers the owed count by one and removes one entry. So the top is live when the step ends, which is the third invariant. The number of entries in the heaps is the number of live values plus the sum of the owed counts.

## Why the ordered sets need no table

The ordered-set class removes the value from its half at once, by key. Every entry is live, so the third invariant holds without any extra work.

## Counting work

Each step makes at most one add, one remove and two moves, and each is a heap operation or a map operation. A discard removes an entry that was added once, so all discards together are at most `n`. The ordered-set run costs O(n log k), because each map holds at most `k` live values. The heap run costs O(n log n) in the worst case, because the heaps can hold stale entries.

## What fails if an invariant is dropped

If the first invariant is dropped, the edge is not the middle. Take `5 1 9` and put `5` and `9` in `L` and `1` in `U`. The top of `L` is 9, and the true median is 5. If the third invariant is dropped, a stale top can be read as a median. If the second is dropped, the median is read at the wrong rank, and for an even `k` it is the mean of the wrong pair.

## Two checks that catch most mistakes

After every step, the live sizes differ by 0 or 1 and the top of `L` is at most the top of `U`. And the median equals the median of a sorted copy of the window, which the tests check on 3000 random arrays for both classes.
