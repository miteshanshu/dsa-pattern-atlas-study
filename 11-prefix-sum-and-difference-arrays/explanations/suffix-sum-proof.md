# Suffix Sum Proof

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The claim

Let `a` have `n` values. Define `suf[n] = 0` and `suf[i] = a[i] + suf[i + 1]` for `i` from `n - 1` down to 0. Then for every `i` from 0 to `n`, the cell `suf[i]` equals `a[i] + ... + a[n - 1]`, with the empty sum for `i = n`. For every `l` and `r` with `0 <= l <= r <= n - 1`, the sum `a[l] + ... + a[r]` equals `suf[l] - suf[r + 1]`.

![Diagram: Suffix Sum Proof](../diagrams/suffix-sum-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Invariant: suf[i] is the sum from i to the end"] --> B
 B["Holds at i = n as the empty sum"] --> C
 C["Adding a[i] carries it from i + 1 to i"] --> D
 D["Subtracting two cells leaves the values between"]
```

</details>

[Editable diagram](../diagrams/suffix-sum-invariant.mmd).

## The loop invariant

At the start of the round that handles index `i`, going down from `n - 1`, the cells `suf[i + 1]` to `suf[n]` are filled and each `suf[j]` is the sum of the values from `j` to the end.

1. At the start, only `suf[n] = 0` is filled, and it is the sum of no values.
2. In the round for `i`, `suf[i] = a[i] + suf[i + 1]`. By the invariant `suf[i + 1]` is the sum from `i + 1` on, so adding `a[i]` gives the sum from `i` on.
3. After the round for `i = 0`, all `n + 1` cells are filled.

The loop must run from the right. The round for `i` reads `suf[i + 1]`, so that cell has to exist already.

## The inclusive range identity

By the invariant, `suf[l]` is `a[l] + ... + a[n - 1]` and `suf[r + 1]` is `a[r + 1] + ... + a[n - 1]`. The first sum is `a[l] + ... + a[r]` followed by the second sum. Subtracting the shared tail leaves exactly the range. For `r = n - 1` the cell `suf[n]` is 0 and nothing is subtracted. The index `r + 1` is at most `n`, so the cell always exists.

## The relation to the prefix array

Let `pre` be the prefix array of the first row, where `pre[i]` is the sum of the first `i` values. The first `i` values and the values from `i` on together are the whole array, so `pre[i] + suf[i] = pre[n]`. That gives `suf[i] = pre[n] - pre[i]`. The two arrays carry the same information, and a test checks the relation for every cell of 2000 random arrays.

## The cut identity for problem 1422

Cut the string before position `c`, with `1 <= c <= n - 1` so both parts are non-empty. The left part is positions 0 to `c - 1` and the right part is positions `c` to `n - 1`. The score is the number of zeros in the left part plus the number of ones in the right part. The ones in the right part are the suffix count of the flags "this character is 1" taken at cell `c`, which is `onesFrom[c]` by the same invariant with flags in place of values. The zeros on the left are a running count from the left. So the score of cut `c` is `zerosLeft(c) + onesFrom[c]`, and the best cut is the largest of these values.

## The penalty identity for problem 2483

Close at hour `j`, with `0 <= j <= n`. The shop is open for hours 0 to `j - 1`, and each of those hours with no customer adds 1. The shop is closed for hours `j` to `n - 1`, and each of those hours with a customer adds 1. So the penalty is `noBefore(j) + yesFrom[j]`, where `noBefore(j)` counts the quiet hours before `j` and `yesFrom[j]` is the suffix count of busy hours. The class tries every `j` from 0 to `n`, keeps the first hour with a strictly smaller penalty, and so returns the earliest hour among ties.

## The split identity for problem 123

At most two trades must not overlap, so the first sale is on or before the second purchase. Let `L(i)` be the best profit of one trade, or none, using only days 0 to `i`, and let `R(i)` be the best profit of one trade, or none, using only days `i` to `n - 1`. The claim is that the best profit of at most two trades is the largest value of `L(i) + R(i)` over `i`.

- At least that large: for any `i`, a trade inside days 0 to `i` and a trade inside days `i` to `n - 1` can only touch at day `i`, where one sells and the other buys. Selling and buying on the same day equals holding, so the pair is a valid plan or a one-trade plan with the same profit.
- At most that large: take any plan of at most two trades and let `i` be the day of the first sale. The first trade lies inside days 0 to `i` and the second inside days `i` to `n - 1`, so the profit is at most `L(i) + R(i)`. With no trade or one trade the profit is at most `L(n - 1)`, which is `L(n - 1) + R(n - 1)` since `R(n - 1) = 0`.

`R` is built from the right with a running highest price: `R(i) = max(R(i + 1), highest(i..n-1) - prices[i])`. That is a suffix accumulation with the maximum as the operation. It is not a suffix sum, and the lesson does not call it one.

## Why long

A suffix is a sum of up to `n` values, and `n` times an `int` can exceed the `int` range. The class stores each cell as a `long`.

## What the proof does not say

It does not say the cells stay right after a value changes. If `a[k]` changes, every cell from `suf[k]` down to `suf[0]` is stale. It also does not make a right-to-left maximum into a sum, and it does not show that a suffix array beats a prefix array. The two hold the same information.
