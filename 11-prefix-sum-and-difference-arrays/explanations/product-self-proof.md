# Product Except Self Proof

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The claim

Let `a` have `n` values. Let `P(i)` be the product of `a[0]` to `a[i - 1]`, with `P(0) = 1`, and let `S(i)` be the product of `a[i + 1]` to `a[n - 1]`, with `S(n - 1) = 1`. The product of all values except `a[i]` is `P(i) * S(i)`.

![Diagram: Product Except Self Proof](../diagrams/product-self-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Invariant: left is the product before i"] --> B
 B["Values split into before, at, after"] --> C
 C["Except i is before times after"] --> D
 D["Fold a i into left, move to i + 1"]
```

</details>

[Editable diagram](../diagrams/product-self-invariant.mmd).

## The split of the values

For a position `i` the values fall into three groups: the ones before it, the one at it, and the ones after it. Every value is in exactly one group. The product of all values except `a[i]` multiplies the first and the third group. Multiplication does not depend on the order of its factors, and the product of two groups is the product of the group's products, so the answer is `P(i) * S(i)`. Nothing here needs the values to be positive, so negative values and zeros are fine. No division is used, so a zero is not a special case.

## The first loop invariant

In the left pass, at the start of the round for position `i`, the variable `left` equals `P(i)`.

1. Before the first round `left` is 1, which is `P(0)`, the product of no values.
2. If `left = P(i)` at the start of the round for `i`, the round stores it, then multiplies by `a[i]`, so at the start of the round for `i + 1` it holds `P(i) * a[i]`, which is `P(i + 1)`.

The store comes before the multiplication. That order is what keeps the value at `i` out of its own answer.

## The second loop invariant

In the right pass, at the start of the round for position `i`, going from `n - 1` down to 0, the variable `right` equals `S(i)`, and `answer[i]` still holds `P(i)`.

1. Before the first round `right` is 1, which is `S(n - 1)`, the product of no values.
2. If `right = S(i)` at the start of the round for `i`, the round multiplies `answer[i]` by it, giving `P(i) * S(i)`, then multiplies `right` by `a[i]`. At the start of the round for `i - 1` it holds `S(i) * a[i]`, which is `S(i - 1)`.

Again the answer takes the running value before the value at `i` joins it.

## Why the cell form agrees

With the cells `pre[k]`, the product of the first `k` values, and `suf[k]`, the product from `k` to the end, `P(i) = pre[i]` and `S(i) = suf[i + 1]`. So the two-pass form and the cell form return the same numbers. A test compares both against a loop that multiplies the other values for every position.

## Why division needs a zero rule

If no value is 0, the product of all values divided by `a[i]` is the product of the others, exactly, since each other value is a factor of the total. If exactly one value is 0, every position but that one gets 0, because the zero is among its factors, and the position of the zero gets the product of the non-zero values. If two or more values are 0, every answer is 0. The method `exceptSelfByDivision` implements these three cases, and the tests confirm it agrees with the two-pass form. The two-pass form needs none of the cases, because it never divides.

## The stream of problem 1352

Keep a list of prefix products since the last zero, starting with 1. When a value arrives that is not 0, append the last cell times the value. When a 0 arrives, clear the list back to the single cell 1. If the list has `s` cells and `k < s`, the last `k` values are all after the last zero and their product is the last cell divided by the cell `k` places before it, because the division removes exactly the first `s - 1 - k` factors. If `k >= s`, the last `k` values reach back to or past the last zero, so the product is 0. The division is exact, since the divisor is a factor of the dividend.

## The sides of problem 2012

A value is beautiful with 2 points when every value before it is smaller and every value after it is larger. "Every value before is smaller" is the same as "the largest value before is smaller", and "every value after is larger" is the same as "the smallest value after is larger". So a running maximum from the left and a stored minimum from the right decide the first case, and the neighbours decide the second.

## Why long and exact multiplication

Products grow quickly. The class stores them as `long` and uses `Math.multiplyExact`, so a product that leaves the range throws an `ArithmeticException` and cannot wrap into a wrong answer. The official problems in this lesson say their products fit, so the exception is only a guard for other inputs.

## What the proof does not say

It does not say the answer fits any fixed width. It does not say how to handle updates, because a changed value changes every other answer. It does not make the right pass work without the left pass: the answer array has to hold `P(i)` before the right pass reaches `i`.
