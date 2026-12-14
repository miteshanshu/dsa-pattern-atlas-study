# Binary Subarrays With Sum

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Start with the answer for one array

Take `1 0 1 0 1` and ask for subarrays whose sum is exactly 2. There are 4. They are `1 0 1` at indices 0 to 2, `1 0 1 0` at indices 0 to 3, `0 1 0 1` at indices 1 to 4 and `1 0 1` at indices 2 to 4.

A scan that keeps one window and moves `left` when the sum is too big does not find all four directly. When the sum is exactly 2, the window `[0, 2]` is one answer, but `[0, 3]` is also an answer with the same left edge, and a loop that stops at the first match misses it. The way out is to count a different thing that the window can count. Count the subarrays whose sum is at most 2. That is 14. Count the subarrays whose sum is at most 1. That is 10. The difference is 14 - 10 = 4.

The PDF maps this row to the technique At Most Difference (non-negative / binary arrays). The earlier row, [Subarrays With At Most K Odd Numbers](17-subarrays-with-at-most-k-odd-numbers.md), counted with a budget and a window. This row spends the same budget twice and subtracts. The binary version of the same problem is already solved in this chapter as [Binary Subarrays With Sum 930](../solutions/binary-sum-930.md), which uses the form from that earlier row. This note covers the general form with any non-negative values.

## What the task asks

I get an integer array of non-negative values and a target sum. I return how many non-empty subarrays have exactly that sum. Subarrays are counted by position, so equal contents at two places count twice. The answer can reach `n(n+1)/2`, so the count is a `long`. A null array, or a negative value in the array, throws. A negative target counts nothing, because no subarray of non-negative values has a negative sum.

## The one idea

Let `atMost(b)` be the number of subarrays with sum at most `b`. A subarray with sum exactly `S` is counted in `atMost(S)` and not in `atMost(S - 1)`. A subarray with a smaller sum is counted in both. So `exactly(S) = atMost(S) - atMost(S - 1)`.

Each `atMost` call is the window from the previous row. For every right end, keep the smallest `left` for which the sum of `[left, right]` is at most the budget. Every start from `left` to `right` works, so the loop adds `right - left + 1`.

![Diagram: Binary Subarrays With Sum](../diagrams/18-binary-subarrays-with-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["atMost S: count sums up to S"] --> B
 B["atMost S minus 1: count sums up to S minus 1"] --> C
 C["Subtract: only sum exactly S is left"]
```

</details>

[Editable diagram](../diagrams/18-binary-subarrays-with-sum.mmd).

## Why the window works only for non-negative values

The window needs this fact: if `[left, right]` has sum at most `b`, then every window inside it that ends at `right` also has sum at most `b`. Taking away a value from the left lowers the sum or leaves it alone only when the value is not negative. With a negative value, removing it raises the sum, and the valid starts for one right end no longer form one run. For `1 -1 1` and target 1 the window cannot be trusted. The class `AtMostDifferenceWindow` rejects any negative value with `IllegalArgumentException`, and a test in `AtMostDifferenceWindowTest` pins that. The method `countExactlyByPrefix` counts with a map of prefix sums and does accept negative values. For `1 -1 1` and target 1 it returns 3. It is in the class as a second answer to compare with, not as the lesson.

## Zero values

Zeros are why exact counting is awkward and why the subtraction is so useful. In `1 0 1 0 1` the window `[0, 2]` and the window `[0, 3]` have the same sum. Every zero next to a matching window gives another match. The at-most form needs no special case for them: a zero never raises the sum, so it never causes a shrink, and it adds to the width.

## When the budget is zero

With target 0 the class counts `atMost(0) - atMost(-1)`. The second term is 0, because a negative budget counts nothing and `trace` returns at once. For `0 0 0 0 0` the answer is 15, every subarray. For `1 1 1` the answer is 0, because every right end shrinks the window to empty. For `0 1 0` it is 2, the two single zeros.

## Cost

Both edges only move forward in each call, so each call is O(n) time and O(1) space besides the optional trace. `countExactly` makes two calls, so it is still O(n). Checking every start and end is O(n squared), which for 100000 elements is about five billion steps. A plain `countAtMost(new int[100000], 0)` returns 5,000,050,000, which does not fit an `int`.

## Mistakes worth naming

- Stopping at the first window with the exact sum. That loses every longer window that shares the left edge, and every shorter one that shares the right edge.
- Using an `int` total. With 100000 zeros the answer is over five billion.
- Calling `atMost(S - 1)` with a negative budget and reading an empty window as a match. For `S = 0` the second term must be 0.
- Letting the window run on negative values. The loop looks right on the sample and is wrong on others.
- Resetting `left` to 0 for each right end. That makes each call quadratic.
- Moving `left` only once when the sum is too big. A large value at `right` can need several removals.

## Recognizing it in a problem

The cues are these. The question asks how many subarrays or substrings have exactly some amount of a thing. The amount only grows when an element is added: a sum of non-negative values, a count of ones, a count of odd values or a count of distinct values. When all of these hold, count with "at most" and "at most one less" and subtract.

If the question asks for exactly `k` of something that has no clean "one less" form, this does not apply directly. The practice problem Count of Substrings Containing Every Vowel and K Consonants asks for every vowel and exactly `k` consonants. The vowel condition is not a budget, so the solution uses "at least `k` consonants with every vowel" in place of "at most", and subtracts the "at least `k + 1`" count. It is the same difference with the inequality turned around.

## Traces that show the shape

Every number below comes from running the core class `AtMostDifferenceWindow`.

The main array `1 0 1 0 1`.

- With budget 2 the steps add 1, 2, 3, 4, 4. The left edge is 0, 0, 0, 0, 1. The total is 14 and the left edge moves 1 time.
- With budget 1 the steps add 1, 2, 2, 3, 2. The left edge is 0, 0, 1, 1, 3. The total is 10 and the left edge moves 3 times.
- With budget 0 the steps add 0, 1, 0, 1, 0. The total is 2, the two single zeros, and the left edge moves 5 times.
- With budget 3 the total is 15, every subarray, and the left edge never moves.
- Exactly: target 2 gives 14 - 10 = 4, target 1 gives 10 - 2 = 8, target 0 gives 2 and target 3 gives 1.

The array `2 0 3 1` with budget 3. The steps add 1, 2, 2, 1 and the total is 6. The left edge is 0, 0, 1, 3, so it moves 3 times. At index 2 the sum would be 5, so one removal of the 2 brings it to 3. At index 3 the sum would be 4, so two removals, the 0 and the 3, bring it to 1. The exact count for target 3 is 2, the subarrays `3` and `0 3`. A window sum can jump by more than 1 here, and one right end can need several removals.

The all-zero array `0 0 0 0 0` with budget 0. The steps add 1, 2, 3, 4, 5 and the total is 15.

A negative budget: the total is 0 and the trace is empty.

## The bookkeeping identity

The left edge starts at 0 and only moves forward, so the number of removals equals the final value of `left`. For the main array with budget 2 that is 1, and with budget 1 it is 3. A hand trace whose removals do not match the final `left` has dropped one.

## Habits that keep it correct

Write the loop in the same order every time: add, shrink, count. Read the width from `right - left + 1`. Test against a quadratic oracle, and also against the prefix-sum count, which is a different method. The tests in this lesson check 3000 random arrays of length 0 to 13 with values from 0 to 3 and targets from 0 to 6 against both.

## Questions to answer before moving on

1. Why is a subarray with exactly `S` counted by `atMost(S)` and not by `atMost(S - 1)`?
2. Why does one window loop fail to find every exact match?
3. What breaks when a value is negative?
4. What does `atMost(-1)` return, and why?
5. How does the vowel and consonant problem turn the same difference around?

## Where to go next

The [proof page](../explanations/at-most-difference-proof.md) turns these claims into an invariant. The [contract page](../explanations/at-most-difference-contract.md) fixes the input rules and the count type. The [comparison](../comparisons/at-most-difference-versus-prefix-sums.md) puts the difference next to a prefix-sum map and brute force. The [worked ledger](../worked-examples/at-most-difference-ledger.md) follows the main array step by step. The [practice set](../problem-sets/at-most-difference-practice.md) lists three problems, and the solutions are [Vowel Substrings](../solutions/vowel-substrings-2062.md), [Bounded Maximum](../solutions/bounded-maximum-795.md) and [Vowels and K Consonants](../solutions/vowel-consonant-3306.md). The reusable pattern is in [At Most Difference Counting](../../patterns/at-most-difference-counting.md). The class is [AtMostDifferenceWindow](../src/main/java/atlas/window/AtMostDifferenceWindow.java).
