# Deque Window Practice

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Three problems

These are my own ordered practice notes, not a record of attempts. The statements, examples and limits come from the official pages read for this lesson: [239](https://leetcode.com/problems/sliding-window-maximum/) (Hard), [1438](https://leetcode.com/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/) (Medium) and [1696](https://leetcode.com/problems/jump-game-vi/) (Medium). Solutions are in [239](../solutions/window-maximums-239.md), [1438](../solutions/spread-limit-1438.md) and [1696](../solutions/jump-score-1696.md). Each page has complete native code that I tested against a direct oracle, not an online verdict.

![Diagram: Deque Window Practice](../diagrams/deque-window-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["239: window maximum of input"] --> B
 B["1438: max and min deques"] --> C
 C["1696: deque over running scores"] --> D
 D["One structure: candidates in reach"]
```

</details>

[Editable diagram](../diagrams/deque-window-practice.mmd).

## Easy

No Easy problem is selected in this lesson. The direct-scan exercise in the main note is a warm-up, not a verified Easy judge problem.

## Medium

### 1438 Longest Continuous Subarray With Absolute Diff At Most Limit (Medium)

Return the longest contiguous subarray in which any two values differ by at most `limit`. Limits: values from 1 to 1000000000, `0 <= limit <= 1000000000`, `n` up to 100000.

<details>
<summary>Hint 1</summary>

Any two values differ by at most the limit exactly when `max - min <= limit`. So only the window maximum and minimum matter.
</details>

<details>
<summary>Hint 2</summary>

Grow the right edge. If the rule breaks, move the left edge forward until it holds again. This window has no fixed length.
</details>

<details>
<summary>Hint 3</summary>

Keep one deque for the maximum and one for the minimum. After the left edge moves, drop each front whose index is now before the left edge. Do the subtraction in a wider type or compare carefully, since the values can be large.
</details>

### 1696 Jump Game VI (Medium)

Start at index 0 and end at the last index. Each jump moves forward between 1 and `k` steps. The score is the sum of visited values. Return the largest score. Limits: `n` and `k` up to 100000, values between -10000 and 10000. Note that `k` can be larger than `n`.

<details>
<summary>Hint 1</summary>

Let `score[i]` be the best total for a path that ends at `i`. It equals `nums[i]` plus the best score among the `k` positions before it.
</details>

<details>
<summary>Hint 2</summary>

That is a maximum over a sliding range of earlier scores. The range slides one step per index, so the deque from 239 fits, now holding scores instead of input values.
</details>

<details>
<summary>Hint 3</summary>

The largest score is stored in the front. Expire an index when it is more than `k` positions behind. With `k` larger than the array nothing expires, and that must work without special handling.
</details>

## Hard

### 239 Sliding Window Maximum (Hard)

Return the maximum of every window of length `k`. Limits: `n` up to 100000, values between -10000 and 10000, `1 <= k <= n`.

<details>
<summary>Hint 1</summary>

Rescanning each window is O(nk). Ask what you could remember from the previous window so only one new number is compared.
</details>

<details>
<summary>Hint 2</summary>

If an older number is smaller than a newer number, the older number can never be the maximum again. Store only numbers that still can.
</details>

<details>
<summary>Hint 3</summary>

Store indices, so you can tell when the oldest one leaves. The front is the answer. Expire the front, pop smaller tails, append, then report once the first window is full.
</details>

## How to use the hints

Try each problem for a while before opening any hint. Open one hint at a time, and after each one try again before opening the next. The hints go from the idea, to the structure, to the details that cause bugs. If the third hint is not enough, read the solution page, then close it and rewrite the code from memory.

## What each problem teaches

239 is the plain form: a fixed window and its maximum. 1438 changes the window to a variable one and needs two extremes at once, so it checks whether the deque idea survives a moving left edge. 1696 hides the window inside a dynamic program, so it checks whether you can see "best of the last k" in a problem that never says window.

## After solving

State the invariant in your own words. Explain why a popped value cannot matter later. Trace the sample from each problem by hand and compare with the solution page. Then try the minimum version of 239 on paper, since that is the next row of the PDF.
