# Pick or not pick, and a loop over masks

[Recursion](../README.md) | [Repository root](../../README.md)

## Two ways to list every subsequence

- Recursion: one call per item, with two calls that keep and leave the item.
- A loop over masks: a number from 0 to `2^n - 1` has `n` bits, and each bit says whether one item is kept.

Both list the same `2^n` subsequences. The tests compare the recursive `all` with a mask loop for every size from 0 to 12, with the lists in the same order, and compare `pickExactly` with the mask loop for every size to 9 and every `k` from 0 to the size plus one. The mask loop in the tests counts down from the mask with every bit set, and the first item is on the highest bit, so it lists the subsequences in the order of the calls.

## Where each wins

The mask loop is short, uses no stack and has no depth limit, and it is the choice for a plain list of all subsets. The recursion wins when a call has something to carry or to cut. It carries a running OR or a count of letters, and it stops a call when the path cannot lead to a valid answer. In 1255 a word that the letters cannot spell cuts the whole branch below it. A mask loop would build every mask and test it at the end, or recompute the letters for each mask.

## The cost

- Both lists have `2^n` subsequences, so 65536 for 16 items.
- The recursion makes `2^(n + 1) - 1` calls, so 131071 for 16 items.
- The mask loop makes `2^n` passes and each pass walks `n` bits, so up to 1048576 steps for 16 items.
- The recursion depth is at most `n + 1`, which is 17.

A mask loop on a `long` stops at 63 items and a loop on an `int` at 31, and both are far beyond the number of items any enumeration can finish.

![Diagram: the two methods](../diagrams/generate-subsequences-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Recursion: two calls per item"] --> B
 B["Mask loop: one bit per item"] --> C
 C["Same 2^n subsequences"] --> D
 D["Recursion can carry state and cut"] --> E
 E["Mask loop is short and flat"]
```

</details>

## Measured against the tests

The call counts are checked against the recurrence that a call count for `n` items is 1 plus twice the count for `n - 1` items, for every size from 0 to 16. The three practice classes are compared with different methods: a loop over the 12 hours and 60 minutes for 401, and a loop over masks for 2044 and 1255. A mask loop is a different method from the recursion, though both enumerate subsets, so the oracle shares the idea of the solution and not its code.
