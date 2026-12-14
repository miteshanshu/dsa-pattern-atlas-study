# Range Sum Proof

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The claim

Let `a` have `n` values and let `pre[0] = 0` and `pre[i + 1] = pre[i] + a[i]`. For every `l` and `r` with `0 <= l <= r <= n - 1`, the sum `a[l] + ... + a[r]` equals `pre[r + 1] - pre[l]`. If `f` is any yes or no flag per position and `count` is the prefix array of the flags written as 0 and 1, then the number of true flags in `l..r` equals `count[r + 1] - count[l]`.

![Diagram: Range Sum Proof](../diagrams/range-sum-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Invariant: pre[i] is the sum of the first i values"] --> B
 B["pre[r + 1] holds a[0] up to a[r]"] --> C
 C["pre[l] holds a[0] up to a[l - 1]"] --> D
 D["The difference leaves a[l] up to a[r]"]
```

</details>

[Editable diagram](../diagrams/range-sum-invariant.mmd).

## The loop invariant

At the start of the round that handles index `i`, the cells `pre[0]` to `pre[i]` are filled and each `pre[j]` is the sum of the first `j` values.

1. At the start, only `pre[0] = 0` is filled, and it is the sum of no values.
2. In the round for `i`, `pre[i + 1] = pre[i] + a[i]`. By the invariant `pre[i]` is the sum of the first `i` values, so the new cell is the sum of the first `i + 1` values.
3. After the round for `i = n - 1`, all `n + 1` cells are filled.

## The inclusive range identity

By the invariant, `pre[r + 1]` is `a[0] + ... + a[r]` and `pre[l]` is `a[0] + ... + a[l - 1]`. The first sum is the second sum followed by `a[l] + ... + a[r]`. Subtracting the shared front part leaves exactly the range. For `l = 0` the cell `pre[0]` is 0 and nothing is subtracted. For `l = r` the answer is the single value `a[l]`. The index `r + 1` is at most `n`, which is the last cell, so the cell always exists.

## The count identity

Write `x[i]` for 1 when the flag at `i` is true and 0 when it is false. The number of true flags in `l..r` is the sum `x[l] + ... + x[r]`, because each true flag adds one and each false flag adds nothing. That is the range sum of the array `x`, so the range identity gives `count[r + 1] - count[l]`.

## The pair identity for problem 3152

Let `clash[i]` be true for `i >= 1` when `nums[i]` and `nums[i - 1]` have the same parity, and let `clash[0]` be false. The range `nums[from..to]` is special when every adjacent pair inside it differs in parity. Its adjacent pairs are `(i - 1, i)` for `i` from `from + 1` to `to`. So the range is special exactly when `clash[i]` is false for all `i` in `from + 1..to`. By the count identity the number of true flags there is `count[to + 1] - count[from + 1]`, and the range is special exactly when that number is 0. When `from = to` the range of flags is empty, `from + 1 = to + 1`, and the number is 0, so a single element is special.

The flag at position 0 is never read by any query, since `from + 1 >= 1`. It exists only so the flag array has the same length as the input.

## The odd-length counting identity

For problem 1588 the class `sumOddLengthLinear` adds `arr[i]` times `((i + 1) * (n - i) + 1) / 2`, with integer division. Here is why that is the number of odd-length subarrays holding position `i`.

A subarray `[s, e]` holds `i` when `s <= i <= e`. There are `L = i + 1` choices for `s` and `R = n - i` choices for `e`. Write `s = i - x` and `e = i + y`, with `x` from 0 to `L - 1` and `y` from 0 to `R - 1`. The length is `x + y + 1`, which is odd exactly when `x + y` is even, that is, when `x` and `y` have the same parity.

Among `x` from 0 to `L - 1` there are `ceil(L / 2)` even values and `floor(L / 2)` odd values, and likewise for `y`. So the number of pairs with the same parity is `ceil(L/2) * ceil(R/2) + floor(L/2) * floor(R/2)`.

- If `L` is even, both parts of `L` are `L / 2`, and the sum is `(L / 2) * (ceil(R/2) + floor(R/2)) = L * R / 2`. Since `L * R` is even, that equals `floor((L * R + 1) / 2)`.
- The case of `R` even is the same by symmetry.
- If both are odd, write `L = 2a + 1` and `R = 2b + 1`. The count is `(a + 1)(b + 1) + a b = 2ab + a + b + 1`. Also `(L * R + 1) / 2 = (4ab + 2a + 2b + 2) / 2 = 2ab + a + b + 1`. They are equal.

For the array `1 4 2 5 3` the counts are 3, 4, 5, 4 and 3, so the total is `1*3 + 4*4 + 2*5 + 5*4 + 3*3 = 3 + 16 + 10 + 20 + 9 = 58`.

## Why long

A prefix is a sum of up to `n` values, and `n` times an `int` can exceed the `int` range. The class stores each cell as a `long`. A test fills 100000 values of 100000 and checks that the full range is 10,000,000,000.

## What the proof does not say

It does not say the cells stay right after the values change. If `a[k]` changes, every cell from `pre[k + 1]` on is stale. It also does not say that a query list must be known in advance. Each query only reads two cells, so queries can arrive one at a time.
