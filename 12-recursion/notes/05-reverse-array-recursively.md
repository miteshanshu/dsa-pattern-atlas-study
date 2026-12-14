# Reverse Array Recursively

[Recursion](../README.md) | [Repository root](../../README.md)

## Two indices instead of one

The earlier lessons passed one number down the calls: `n`, then `n - 1`. Reversing an array needs two places at once, the left end and the right end. So the method takes two indices, `left` and `right`, as parameters. This is two-pointer recursion. One step handles both ends, and the call moves both indices inward.

For the array `[1, 2, 3, 4, 5]` the first call has `left = 0` and `right = 4`. It swaps the cells at those two positions, which gives `[5, 2, 3, 4, 1]`, and calls itself with `left = 1` and `right = 3`. That call swaps `2` and `4` and gives `[5, 4, 3, 2, 1]`. The next call has `left = 2` and `right = 2`. The two pointers are on the same cell, there is nothing to swap, and the calls stop.

The method is short:

- stop when `left >= right`
- swap the cells at `left` and `right`
- call on `left + 1` and `right - 1`

The stop test is `left >= right` and not `left == right`. For an odd length the pointers meet on the middle cell. For an even length, such as `[1, 2, 3, 4]`, they pass each other: after swapping positions 0 and 3, then 1 and 2, the next call has `left = 2` and `right = 1`. A test for equality alone would never stop there.

## Why it works

The call for the range from `left` to `right` reverses exactly that range and leaves every other cell alone. A range of one cell or none is already reversed, which is the base case. For a longer range, swapping the two ends puts each end value where it belongs, and what is left is the range between them, which is a shorter range of the same problem. The call on the inside range reverses it by the same claim. The [proof page](../explanations/reverse-array-proof.md) states this as an induction and counts the swaps: a range of `m` cells needs `m / 2` swaps, rounded down, so there are `m / 2 + 1` calls.

## What the task asks

The PDF row is Reverse Array Recursively, and it names one technique: Two-Pointer Recursion. This row adds a tested template, at [Two-Pointer Recursion](../../patterns/two-pointer-recursion.md). Three questions guide the lesson.

1. What are the two indices at the start, and how do they move?
2. When do the calls stop, for an odd length and for an even length?
3. What does each call remember while it waits? It remembers its two indices, but it needs nothing else, because the array is shared and every swap is final.

![Diagram: Reverse array recursively](../diagrams/05-reverse-array-recursively.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start: left = 0, right = n - 1"] --> B
 B["Stop when left >= right"] --> C
 C["Swap the cells at left and right"] --> D
 D["Call on left + 1 and right - 1"] --> E
 E["The range is reversed"]
```

</details>

## The same idea on a string and on a range

A string is reversed the same way after turning it into an array of characters. A reversal of only the cells from `from` to `to` is the same call with those two indices as the first call. A text that is already a palindrome stays the same under reversal, which the later palindrome lesson uses. The [worked ledger](../worked-examples/reverse-array-ledger.md) lists the swaps for lengths 4 and 5 and works the three practice problems.

## Cost

A range of `n` cells makes `n / 2` swaps and `n / 2 + 1` calls, so time is O(n). The stack is `n / 2 + 1` calls deep at its deepest, so the classes stop at `2000` cells, a depth of `1000`. A loop does the same in constant extra memory. The recursion is here to show the two-pointer shape, which the next lessons use again.

## Mistakes worth naming

- Testing `left == right` as the only stop. An even length passes over it and the calls go out of bounds.
- Swapping without a held value. Writing both cells from each other loses one of them.
- Moving only one index. The calls then swap the same cell again and again.
- Reversing the input when the caller expects a copy. The classes here copy first and say so.
- Using the recursion for a huge array. The stack is half as deep as the array is long, so a very long array needs a loop.

## Recognizing it in a problem

Look for a task that pairs the first cell with the last, the second with the second to last, and so on. Reversing, flipping a row and comparing the two ends of a string are the usual cases. If each step needs only the two end positions, and what remains is the range between them, two-pointer recursion fits. If the task needs a different step at each end, such as skipping a character, the stop test and the moves change, but the shape stays.

## Habits that keep it correct

- Name the two indices and say what range they enclose.
- Write the stop test first, with `>=`.
- Move both indices in the same call.
- Trace an odd length and an even length by hand, such as `5` and `4`.
- Check the count of swaps: `n / 2` for `n` cells.

## Questions to answer before moving on

- How many swaps does an array of 7 cells need, and how many calls are made?
- Why is the stop test `left >= right`?
- What are `left` and `right` in the call that stops for length 6?
- What is different about reversing only positions 1 to 3 of five cells?
- Why is the stack half as deep as the array is long?

## Where to go next

Read [why the range is reversed](../explanations/reverse-array-proof.md), the [contract of the classes](../explanations/reverse-array-contract.md), and the [comparison with a loop](../comparisons/reverse-array-versus-loop.md). Then follow the [worked ledger](../worked-examples/reverse-array-ledger.md) and solve the [practice set](../problem-sets/reverse-array-practice.md): 832, 1190 and 546. The guide [Two-Pointer Recursion](../../patterns/two-pointer-recursion.md) holds the tested template.
