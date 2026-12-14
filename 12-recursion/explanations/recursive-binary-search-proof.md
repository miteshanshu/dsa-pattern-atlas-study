# Why halving is correct and why it stops

[Recursion](../README.md) | [Repository root](../../README.md)

## The invariant for indexOf

At every call, the target, if it is in the array at all, is at a position from `low` to `high`. The first call has the range 0 to `n - 1`, which holds every position, so the claim is true. Suppose it is true for a call whose middle holds a value smaller than the target. The array is sorted, so every position from `low` to `mid` holds a value that is at most the middle value, and so is smaller than the target. The target cannot be there, so it is in `mid + 1` to `high`, which is the next range. The case of a middle value larger than the target is the same on the other side. When the middle holds the target, the call returns it. When the range is empty, the claim says that the target is not in the array, and the call returns -1.

## The invariant for firstTrue

For `firstTrue` the claim is different. Every number below `low` has a false test, and every number above `high` has a true test. At the first call the claim is empty, since nothing is outside the range. When the test is true at the middle, the numbers from `mid` up are true by the order of the test, so the range can end at `mid - 1`, and the claim holds for the new `high`. When it is false at the middle, the numbers up to `mid` are false by the same order, so the range can start at `mid + 1`. In the empty range, `low` is `high + 1`, so every number below `low` is false and every number from `low` on is true, which makes `low` the first true number. That is the return value, and it is `high + 1` when no number is true.

## Why it stops and how many calls it makes

Look at the number of positions in the range, `s`. The middle is at `low + (high - low) / 2`. The positions to its left number `floor((s - 1) / 2)` and the positions to its right number `s - 1 - floor((s - 1) / 2)`, which is `floor(s / 2)`. So the next range has at most `floor(s / 2)` positions. A range of one position goes to a range of none. The size goes `s`, `floor(s / 2)`, and so on to 0, which takes as many steps as `s` has binary digits, that is `floor(log2 s) + 1`. The call on the empty range is one more, so the most calls are `floor(log2 s) + 2`. For `s` equal to 7 that is 4, for 1000 it is 11, and for a billion it is 31. The module tests count the calls for every size from 0 to 300 and every target, and the largest count equals the bound for every size.

## The proof for the practice problems

Problem 441: the coins needed for `k` complete rows are `k(k + 1) / 2`, and they grow when `k` grows, so the test "k rows fit in `n` coins" is true up to the answer and false after it. The range 1 to 65535 holds the answer for every `n` from 1 to `2^31 - 1`, because 65535 rows need 2147450880 coins, which fits, and 65536 rows need 2147516416, which does not.

Problem 540: before the single element, each pair starts at an even index, and after it each pair starts at an odd index. A call looks at an even index `m`. If the item there equals the next one, a pair starts at an even index, so the single element is after the pair, from `m + 2` on. If not, the item at `m` is the single element or the single element is before it, so the range is `low` to `m`. The range always starts and ends at an even index and holds an odd number of items.

Problem 793: the zeros at the end of `x` factorial never fall when `x` grows, and they rise only at multiples of 5. So for a given `k`, the numbers `x` with exactly `k` zeros are a block of exactly 5 numbers, or there are none. The class finds the first `x` with at least `k` zeros. If that `x` has exactly `k` zeros the answer is 5, and otherwise 0.

![Diagram: the invariant](../diagrams/recursive-binary-search-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The answer is in low to high"] --> B
 B["Look at the middle"] --> C
 C["Rule out one whole side"] --> D
 D["Call on the other half"] --> E
 E["Empty range: no answer there"]
```

</details>

## What halving does not prove

It does not prove that the data is ordered. The contract puts that on the caller. It also says nothing about duplicates: with equal values, `indexOf` returns some matching position and not a chosen one.
