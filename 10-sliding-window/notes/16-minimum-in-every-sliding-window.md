# Minimum in Every Sliding Window

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Start with the answer for one array

Take `1 3 -1 -3 5 3 6 7` with windows of length three. The window answers are `-1 -3 -3 -3 3 3`. The first window is `1 3 -1`, so its minimum is -1. The second is `3 -1 -3`, and now -3 is the smallest. The third and fourth windows still contain that -3, so it stays. Only when index 3 leaves does the answer move up to 3.

The PDF maps this row to the technique Monotonic Deque. The previous row kept the largest value of each window. This row asks for the smallest, so the question is what changes. The honest answer is one comparison. I still write the whole lesson, because the mirror image is where people lose a sign, and because the practice problems here use the same deque in less obvious ways.

## What the task asks

I get an integer array and a window length `k` with `1 <= k <= n`. For every start from 0 to `n - k` I return the smallest value in the half-open range `[start, start + k)`. The output has `n - k + 1` values. Values may be negative and may repeat. I do not return indices, and I do not change the input. As in the maximum lesson, a null array or a `k` outside `1..n` throws.

## The one idea

Keep indices in a double-ended queue. Store them so that their values never decrease from front to back, and so that every stored index is still inside the current window. Then the front index is always the window minimum.

![Diagram: Minimum in Every Sliding Window](../diagrams/16-minimum-in-every-sliding-window.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["New index i arrives"] --> B
 B["Front equals i minus k? Remove front"] --> C
 C["Back value larger than nums i? Remove back"] --> D
 D["Append i"] --> E
 E["i at least k minus 1? Answer is nums at front"]
```

</details>

[Editable diagram](../diagrams/16-minimum-in-every-sliding-window.mmd).

Each new position does three things in this order.

1. Expire. If the front index is `i - k`, it just left the window, so remove it.
2. Pop heavier tails. While the value at the back is larger than `nums[i]`, remove the back. Those positions are older than `i` and bigger than it, so they can never be a minimum again.
3. Append `i`. Once `i >= k - 1` the window is full, and `nums[front]` is the answer for the window that ends at `i`.

The only difference from the maximum row is the comparison in step 2. The maximum code pops while the back is smaller. The minimum code pops while the back is larger. Everything else, including the order of the steps and the expiry test `i - k`, is identical.

## Why popping is safe

Say position `a` is before position `b` and `nums[a] > nums[b]`. Every window that contains `a` and also reaches `b` has `b` in it with a smaller value, so `a` is not that window's minimum. Every window that contains `a` but not `b` ends before `b`, and those windows were already answered. So `a` has no future.

## Why only the front expires

Indices are appended in increasing order, so the front is the oldest stored one. If the oldest stored index is still inside the window, every other stored index is inside too. If it is not, it is exactly `i - k`, because the check runs at every step and one index leaves at a time.

## Ties

I pop only strictly larger values. Equal values stay. The deque is then non-decreasing, and the front is the earliest minimum in the window. Answer values do not depend on this choice. The winner index does, and the repository fixes one rule and tests it.

## Cost

Every index enters once and leaves at most once, either popped from the back or expired from the front, so the total work is O(n) even though one step can pop many entries. The deque holds at most `k` indices, so live space is O(k) plus the output. The core class stores the deque in a ring of size `k`.

A scan of every window costs O(nk). With `n = 100000` and `k = 50000` that is about two and a half billion comparisons.

## Mistakes worth naming

- Copying the maximum code and leaving the pop comparison unchanged. The answers then come out as maxima and a hand check against a small array shows it at once.
- Starting a running minimum at 0 or at a small constant. Values can be positive and larger than that start.
- Storing values instead of indices. Then I cannot tell when the front expired.
- Checking expiry with `i - k + 1`. The index that leaves when the window ends at `i` is `i - k`.
- Reporting an answer before the first full window. The first answer is at `i = k - 1`.
- Rebuilding the deque for each window.

## Recognizing it in a problem

The cues are the same as for the maximum. The window has a fixed length, or its left edge only moves forward. The question asks for an extreme value inside the current window, not a sum or a count. The answer is needed at every step. Many problems hide the extreme inside a rule. Continuous Subarrays asks whether the largest and the smallest differ by at most two, which needs a maximum deque and a minimum deque together. Maximum Number of Robots Within Budget needs the largest charge cost in a window next to a running sum. Max Value of Equation needs the best earlier value of `y - x` inside a distance limit. None of the three asks for a minimum in plain words, and that is deliberate: the technique shows up as a mirror, a pair, or a transformed key.

If the window can jump backward, or the question is about the median or the third smallest, stop. The deque only knows the extreme. A median needs a different structure, and the PDF gives it its own row.

## Traces that show the shape

Every number below comes from running the core class `MonotonicWindowMin`.

The main array `1 3 -1 -3 5 3 6 7` with `k = 3`. The answers are `-1 -3 -3 -3 3 3`. The deque after each full window holds indices `2`, then `3`, then `3 4`, then `3 5`, then `5 6`, then `5 6 7`. There are 4 pops and 1 expiry. Index 3 is the front for three windows in a row and expires when the window ends at 6.

Falling values: `5 4 3 2 1`, `k = 3`. Every new value is smaller than everything stored, so each arrival empties the deque down to itself. The answers are `3 2 1`, with 4 pops and no expiry. The front is always the newest index.

Rising values: `1 2 3 4 5`, `k = 3`. Nothing is popped, because no new value is smaller than the tail. The deque is `0 1 2`, then `1 2 3`, then `2 3 4`. It holds `k` indices at every full window, which is the largest it can get. The answers are `1 2 3`, with 2 expiries and zero pops.

Equal values: `2 2 1 2 2`, `k = 2`. The answers are `2 1 1 2`. The deque is `0 1`, then `2`, then `2 3`, then `3 4`. The winner indices are 0, 2, 2 and 3. The single pop happens when index 2 arrives with the value 1 and removes both stored 2s, one by a pop and one by expiry, which is why the second step shows one pop and one expiry. After that, index 3 and index 4 both stay because equal values are kept.

Negative values: `-3 -5 -1 -1 -7`, `k = 2`. The answers are `-5 -5 -1 -7`. The sign does not matter to the algorithm.

The two extremes of `k`. With `k = 1` each window is one element and each arrival expires the previous one. For `4 1 3` the answers are `4 1 3` with two expiries and no pops. With `k = n` there is one window. For `4 1 3` and `k = 3` the answer is `[1]`, the deque ends as `1 2`, and one pop removed the 4.

## The bookkeeping identity

Every index is appended exactly once, and it leaves by a pop, by expiry, or stays in the deque at the end. So `n = pops + expiries + final deque size`. The main array gives 8 = 4 + 1 + 3. Falling values give 5 = 4 + 0 + 1. Rising values give 5 = 0 + 2 + 3. When a hand trace breaks this identity, I dropped or double counted an index.

## Habits that keep it correct

Write the step in the same order every time: expire, pop, append, answer. Keep `k` and the output length `n - k + 1` visible while coding. Test against a brute force on tiny arrays with many equal values and negative numbers. The tests in this lesson do that exhaustively for every array of length up to 7 over the values -1 to 2, and then on 3000 random arrays.

## Variants worth knowing about

The window does not have to be fixed. When the left edge moves forward only when a rule breaks, the same two deques answer questions about the longest or counted subarrays. The practice set uses that form for Continuous Subarrays and for Maximum Number of Robots Within Budget. A third form turns a pair rule into a single key. In Max Value of Equation, the pair value is `(y_i - x_i) + (y_j + x_j)`, so the deque keeps the best `y - x` among earlier points that are still within distance `k`. What does not carry over is a window with removals from the middle, or a rule that needs more than the extreme.

## Questions to answer before moving on

1. Which single comparison changes between the maximum and the minimum code?
2. Why does the deque store indices and not values?
3. Why can a popped value never matter later?
4. What input makes the deque as large as `k`, and what input keeps it at one entry?
5. How does the pair rule in Max Value of Equation become a window minimum or maximum question?

## Where to go next

The [proof page](../explanations/min-window-proof.md) turns these claims into an invariant. The [contract page](../explanations/min-window-contract.md) fixes ties, bounds and output ownership. The [comparison](../comparisons/min-deque-versus-alternatives.md) puts the deque next to brute force and a heap with lazy deletion. The [worked ledger](../worked-examples/min-window-ledger.md) follows the sample array step by step. The [practice set](../problem-sets/min-window-practice.md) lists the three problems, and the solutions are [Continuous Subarrays](../solutions/continuous-subarrays-2762.md), [Robots Within Budget](../solutions/robot-budget-2398.md) and [Max Value of Equation](../solutions/point-equation-1499.md). The [pattern page](../../patterns/monotonic-deque-window.md) holds the reusable tested maximum form. The minimum form is the class [MonotonicWindowMin](../src/main/java/atlas/window/MonotonicWindowMin.java), and the two differ in one comparison.
