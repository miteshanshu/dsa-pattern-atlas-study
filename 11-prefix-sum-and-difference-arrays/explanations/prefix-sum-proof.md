# Prefix Sum Proof

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The claim

Let `a` have `n` values. Define `pre[0] = 0` and `pre[i + 1] = pre[i] + a[i]` for `i` from 0 to `n - 1`. Then for every `i` from 0 to `n`, the cell `pre[i]` equals `a[0] + ... + a[i - 1]`, with the empty sum for `i = 0`. For every `from <= to`, the sum `a[from] + ... + a[to - 1]` equals `pre[to] - pre[from]`.

![Diagram: Prefix Sum Proof](../diagrams/prefix-sum-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Invariant: pre[i] is the sum of the first i values"] --> B
 B["Holds at i = 0 as the empty sum"] --> C
 C["Adding a[i] carries it from i to i + 1"] --> D
 D["Subtracting two cells leaves the values between"]
```

</details>

[Editable diagram](../diagrams/prefix-sum-invariant.mmd).

## The loop invariant

At the start of the round that handles index `i`, the cells `pre[0]` to `pre[i]` are filled and each `pre[j]` is the sum of the first `j` values.

1. At the start, `i = 0`. Only `pre[0] = 0` is filled, and it is the sum of no values. The invariant holds.
2. In the round for `i`, the loop sets `pre[i + 1] = pre[i] + a[i]`. By the invariant, `pre[i]` is the sum of the first `i` values, so adding `a[i]` gives the sum of the first `i + 1` values. The invariant holds for the next round.
3. After the round for `i = n - 1`, all `n + 1` cells are filled and each is the sum of its first `j` values.

The loop runs `n` times and each round does one add, so the build is O(n).

## The range identity

Take `from <= to`. By the invariant, `pre[to]` is the sum of the first `to` values and `pre[from]` is the sum of the first `from` values. The first `to` values are the first `from` values followed by `a[from]` up to `a[to - 1]`. Subtracting the sum of the shared first part leaves exactly the sum of `a[from..to-1]`. For `from = to` the two cells are the same and the difference is 0, the sum of no values. For `from = 0` the cell `pre[0]` is 0, so the rule gives the sum of the first `to` values with no special case. That is why the array has the extra cell.

## The cut identity

Let `total = pre[n]`. A cut before position `i` splits the values into `a[0..i-1]` and `a[i..n-1]`. The left sum is `pre[i] - pre[0] = pre[i]`. The right sum is `pre[n] - pre[i] = total - pre[i]`. The two sums add to `total`. So the left sum is at least the right sum exactly when `2 * pre[i] >= total`. The class compares `pre[i]` with `total - pre[i]` directly and does not double anything.

## The running-total identity

Start a walk at `s`. After `i` steps the total is `s + a[0] + ... + a[i - 1] = s + pre[i]`. The walk keeps every total at least 1 exactly when `s + pre[i] >= 1` for all `i` from 1 to `n`. Taking the smallest cell makes that one condition: `s >= 1 - min(pre[1..n])`. The class takes the minimum over `pre[0..n]`, which includes the cell 0. The cell `pre[0] = 0` adds the condition `s >= 1`. That is a real condition, because the start value itself must be at least 1 in problem 1413. So the answer is `max(1, 1 - min(pre))`, and since `pre[0] = 0`, the minimum over all cells is at most 0 and `1 - min(pre)` is already at least 1.

## Why long

Each value is an `int`, so one value is at most about 2.1 billion in size. A prefix is a sum of up to `n` values and can be as large as `n` times that. The class stores each cell as a `long`. A test fills 100000 values of 100000 and checks that the last cell is 10,000,000,000, which is more than the `int` limit of 2,147,483,647.

## What fails if the extra cell is dropped

Suppose `pre[i]` held the sum of `a[0..i]`, so the array had `n` cells and no leading zero. The sum of `a[from..to-1]` would be `pre[to - 1] - pre[from - 1]`, and for `from = 0` the cell `pre[-1]` does not exist. Every query that starts at the front would need an `if`. With the leading zero the rule has no exception, and a test over every range of 3000 random arrays confirms that.

## What the proof does not say

It does not say the array can be reused after the values change. If `a[k]` changes, every cell from `pre[k + 1]` onward is stale. The proof also says nothing about the order of the work: the cells can be built in one forward pass, and no other order is needed.
