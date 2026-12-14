# Subarrays With At Most K Odd Numbers

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Start with the answer for one array

Take `1 1 2 1 1` and allow at most two odd numbers. The count of subarrays is 12. The array has 15 subarrays. The three that fail are `1 1 2 1` and `1 2 1 1`, which have three odd numbers each, and the whole array, which has four. The other 12 pass.

The easy way to see 12 is to count by the right end. A subarray that ends at index 0 and has at most two odd numbers: one. Ending at index 1: two. Ending at index 2: three. Ending at index 3, the longest valid one starts at index 1, so three. Ending at index 4, the longest valid one starts at index 2, so three. The sum is 1 + 2 + 3 + 3 + 3 = 12.

The PDF maps this row to the technique Sliding Window Counting. The earlier rows of this chapter asked for the longest window or the shortest window. This row asks how many windows there are. That changes what the loop adds at each step, not how the window moves.

## What the task asks

I get an integer array and a number `k >= 0`. I return how many non-empty subarrays contain at most `k` odd numbers. Two subarrays with the same values at different positions count twice. Negative numbers are allowed, and an odd negative number counts as odd. The answer can be as large as `n(n+1)/2`, so the count is a `long`. A null array or a negative `k` throws.

## The one idea

If a window `[left, right]` has at most `k` odd numbers, then every window inside it that still ends at `right` also has at most `k` odd numbers. Taking away elements from the left never adds an odd number. So for every right end there is one smallest left, call it `left(right)`, and every start from `left(right)` to `right` is valid. That is `right - left + 1` subarrays, and they are all counted at once.

![Diagram: Subarrays With At Most K Odd Numbers](../diagrams/17-subarrays-with-at-most-k-odd-numbers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Add right: odd count may rise"] --> B
 B["Odd count above k? Move left"] --> C
 C["Window now valid for this right"] --> D
 D["Add right minus left plus one"]
```

</details>

[Editable diagram](../diagrams/17-subarrays-with-at-most-k-odd-numbers.mmd).

Each new right end does these things in order.

1. Add `nums[right]`. If it is odd, the odd count goes up by one.
2. While the odd count is above `k`, remove `nums[left]`. If it is odd, the odd count goes down by one. Then `left` moves forward.
3. Add `right - left + 1` to the total.

The left edge only moves forward. It never needs to go back, because the smallest valid left for the next right end is at least as far right as the one for this right end. Adding an element can only raise the odd count, so any left that was too small before is still too small.

## Why the count is right

Every subarray has exactly one right end, so counting by right end counts every subarray exactly once. For one right end `r`, the valid starts are the starts `s <= r` with at most `k` odd numbers in `[s, r]`. As `s` grows the odd count never grows. So the valid starts form a run that reaches up to `r`, and the smallest valid start is where the loop leaves `left`. The count of that run is `r - left + 1`. The [proof page](../explanations/at-most-odd-proof.md) writes this out as an invariant.

## When the window is empty

With `k = 0` and an odd number at `right`, the loop removes everything up to and including `right`. Then `left = right + 1` and the added amount is 0. For `3 2 4` and `k = 0`, the first step adds nothing, then the steps add 1 and 2, and the total is 3. A loop that assumes the window always has one element will miscount here, so the code reads the width from `right - left + 1` and not from a counter.

## Exactly k from at most k

The number of subarrays with exactly `k` odd numbers is `atMost(k) - atMost(k - 1)`. A subarray with exactly `k` odd numbers is counted in `atMost(k)` and not in `atMost(k - 1)`. Every subarray with fewer is counted in both. For `1 1 2 1 1` and `k = 2`, `atMost(2)` is 12 and `atMost(1)` is 7, so exactly two odd numbers gives 5. For `k = 0` there is no `atMost(-1)`, and the code uses 0 for it. The next row of this chapter builds on this subtraction. The earlier [exactly k distinct note](10-exactly-k-distinct-elements.md) did the same subtraction for distinct values, and the earlier [Nice Subarrays solution](../solutions/odd-subarrays-1248.md) is the exact-k odd form.

## Cost

Both edges only move forward. `right` takes `n` steps and `left` takes at most `n` steps, so the whole scan is O(n) time with O(1) space besides the optional trace. The scan of every start and end costs O(n squared), which for 100000 elements is about five billion subarray checks.

## Mistakes worth naming

- Adding 1 to the total per valid window instead of `right - left + 1`. That counts windows, not subarrays inside them.
- Using an `int` total. With 100000 even numbers the answer is over five billion.
- Calling `atMost(k - 1)` when `k = 0`. The helper has to treat that as zero.
- Testing `nums[i] % 2 == 1`. For a negative odd number the remainder is -1. The code tests the lowest bit, which is 1 for every odd number.
- Resetting `left` to 0 for each right end. That makes the scan quadratic.
- Moving `left` only once when the odd count is above `k`. The count can need several removals before it drops, because the removed elements can be even.

## Recognizing it in a problem

The cues are these. The question asks how many subarrays or substrings satisfy a rule. The rule is monotone: if a window satisfies it, a smaller window inside it that ends at the same place also does. The data has a cost that only grows when I add an element, such as a count of odd numbers, a count of zeros, a sum of positive values or a count of distinct values. When the rule is the opposite, the window is valid once it is large enough, the same loop counts in a mirror form. The practice set uses both forms. Count Substrings That Satisfy K-Constraint uses a rule that is satisfied by either of two counts. Count Complete Subarrays in an Array and Count the Number of Good Subarrays ask for windows that are valid once they are large enough.

If the values can be negative and the rule is about a sum, stop. Removing a negative number from the left can raise a sum, so the monotone step fails and the scan above is no longer correct. The [counting note in the two-pointers chapter](../../09-two-pointers-technique/notes/19-count-subarrays-under-valid-constraints.md) names the same limit for its own rules.

## Traces that show the shape

Every number below comes from running the core class `AtMostOddWindow`.

The main array `1 1 2 1 1`.

- With `k = 2` the steps add 1, 2, 3, 3, 3. The left edge is 0, 0, 0, 1, 2. The total is 12 and the left edge moves 2 times.
- With `k = 1` the steps add 1, 1, 2, 2, 1. The total is 7 and the left edge moves 4 times.
- With `k = 0` the steps add 0, 0, 1, 0, 0. The total is 1, which is the single subarray `2`, and the left edge moves 5 times.
- With `k = 3` the total is 14, and with `k = 4` the total is 15, which is every subarray.

The all-even array `2 4 6` with `k = 0`. The steps add 1, 2, 3 and the left edge never moves. The total is 6, every subarray.

The all-odd array `1 3 5 7` with `k = 1`. Each step adds 1, so the total is 4. Each element stands alone, because two odd numbers in a row already break the rule.

A budget larger than the number of odd numbers. For `1 3 5` and `k = 5` the steps add 1, 2, 3 and the total is 6. The loop never shrinks.

Negative values: `-3 -2 4 -1` with `k = 1`. The steps add 1, 2, 3, 3. The total is 9. The bit test counts `-3` and `-1` as odd.

Empty array: the total is 0 for any `k`.

## The bookkeeping identity

The left edge starts at 0 and only moves forward, so the number of removals equals the final value of `left`. For the main array with `k = 2` that is 2, and the final window is `[2, 4]`. A hand trace that ends with a different number of removals than the final left has dropped a removal.

## Habits that keep it correct

Write the loop in the same order every time: add, shrink, count. Read the width as `right - left + 1`. Test against a quadratic oracle on tiny arrays that include negative values, zero and large `k`. The tests in this lesson check 3000 random arrays of length 0 to 13 with values from -4 to 4 and `k` from 0 to 5.

## Variants worth knowing about

The rule does not have to count odd numbers. Any quantity that only grows when elements are added fits the same loop. The first practice problem counts a rule that holds when either of two counts is small. The loop shrinks only when both counts are above the budget. The other two problems flip the sense. A window is valid once it has enough distinct values, or enough equal pairs. For those, the loop shrinks while the window is still valid, and every shrink adds the number of right ends that can still extend it. What does not carry over is a rule that is not monotone, such as a sum over values that can be negative.

## Questions to answer before moving on

1. Why does every start between `left` and `right` give a valid subarray?
2. Why does the left edge never move backward?
3. What does the loop add for an empty window?
4. How do I get the exact-k count from the at-most count?
5. Why does the bit test replace the remainder test for odd numbers?

## Where to go next

The [proof page](../explanations/at-most-odd-proof.md) turns these claims into an invariant. The [contract page](../explanations/at-most-odd-contract.md) fixes the input rules and the count type. The [comparison](../comparisons/at-most-versus-alternatives.md) puts the scan next to brute force and next to prefix counts. The [worked ledger](../worked-examples/at-most-odd-ledger.md) follows the main array step by step. The [practice set](../problem-sets/at-most-odd-practice.md) lists three problems, and the solutions are [K-Constraint Substrings](../solutions/k-constraint-3258.md), [Complete Subarrays](../solutions/complete-subarrays-2799.md) and [Good Subarrays](../solutions/good-subarrays-2537.md). The class is [AtMostOddWindow](../src/main/java/atlas/window/AtMostOddWindow.java).
