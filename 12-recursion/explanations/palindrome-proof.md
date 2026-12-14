# Why the ends can be compared and the middle left to a call

[Recursion](../README.md) | [Repository root](../../README.md)

## Correctness by induction

The claim is that the call for the positions from `left` to `right` returns true exactly when those items read the same from both ends. Take a range of at most one item, which means `left >= right`. It is its own mirror, so true is right, and the call returns true.

Take a longer range and assume the claim for every shorter range. If the items at `left` and `right` differ, the range is not a palindrome, because a palindrome has equal items at mirror positions. The call returns false, which is right. If they are equal, the range is a palindrome exactly when the items from `left + 1` to `right - 1` are one, because every other pair of mirror positions lies inside that shorter range. By the claim the call on it returns the right answer, and the call returns that answer. Each call has a shorter range than its caller, so every chain reaches a stop.

## Counting the comparisons and the calls

A range of `m` items has `m / 2` pairs of mirror positions, rounded down, and the middle item of an odd range has no pair. A palindrome makes one comparison per pair, so `m / 2` comparisons, and one more call that stops. That is `m / 2 + 1` calls. A text with a mismatch at pair number `k`, counting from 1, makes `k` comparisons and `k` calls, because the failing call returns without calling again.

## Odd and even lengths

For `m = 5` the pairs are `(0, 4)` and `(1, 3)`. The middle position 2 is paired with itself, so it needs no test, and the call on `(2, 2)` stops because `left >= right`. For `m = 4` the pairs are `(0, 3)` and `(1, 2)`. The next call has `left = 2` and `right = 1`, the pointers have passed each other, and `left > right` stops it. A test for equality alone would miss that second case.

## Why only half is read

Because the pair `(i, n - 1 - i)` is compared for `i` below `n / 2`, the second half is never read on its own. Problem 1328 uses this: for a palindrome, the first half decides the answer. A change in the first half has a matching item in the second half, so only a change to the middle item of an odd length keeps the palindrome. The practice page says where that matters.

## The three practice problems

Problem 1332 needs the test itself, because one removal is enough exactly when the whole string is a palindrome. Problem 1328 reads the first half of a palindrome and changes one item. Problem 564 builds a palindrome from a half by writing each left item onto its mirror on the right. The practice page says how well each of them fits.

![Diagram: the invariant](../diagrams/palindrome-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A range of 0 or 1 items is a palindrome"] --> B
 B["If the two ends differ, the answer is false"] --> C
 C["If they agree, ask about the middle"] --> D
 D["The middle is a shorter range"] --> E
 E["So the call answers the whole range"]
```

</details>

