# Maximum in Every Sliding Window

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Start with the answer for one array

Take `1 3 -1 -3 5 3 6 7` with windows of length three. The window answers are `3 3 5 5 6 7`. The first window is `1 3 -1`, so its maximum is 3. The second is `3 -1 -3`, which still has the 3. The third is `-1 -3 5`, and now 5 wins. Nothing in that list needs a sort. The question is how to avoid scanning three numbers again for every start.

The PDF maps this row to the technique Monotonic Deque. A fixed-size sum only needs add-one-remove-one, because a sum can be undone. A maximum cannot be undone. If the number leaving the window was the maximum, I need to know who was second best, and that person could be anywhere inside the window. The deque keeps just enough of those runners-up.

## What the task asks

I get an integer array and a window length `k` with `1 <= k <= n`. For every start from 0 to `n - k` I return the largest value in the half-open range `[start, start + k)`. The output has `n - k + 1` values. Values may be negative and may repeat. I do not return indices, and I do not change the input.

The contract I use is stricter than the shape of the problem: `k` outside `1..n` throws, and a null array throws. Returning an empty array for a bad `k` would hide a caller bug.

## The one idea

Keep indices, not values, in a double-ended queue. Store the indices so that their values never increase from front to back, and so that every stored index is still inside the current window. Then the front index is always the window maximum.

![Diagram: Maximum in Every Sliding Window](../diagrams/15-maximum-in-every-sliding-window.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["New index i arrives"] --> B
 B["Front equals i minus k? Remove front"] --> C
 C["Back value smaller than nums i? Remove back"] --> D
 D["Append i"] --> E
 E["i at least k minus 1? Answer is nums at front"]
```

</details>

[Editable diagram](../diagrams/15-maximum-in-every-sliding-window.mmd).

Each new position does three things in this order.

1. Expire. If the front index is `i - k`, it just left the window, so remove it. Only the front can be that old, because indices are stored in increasing order.
2. Pop weaker tails. While the value at the back is smaller than `nums[i]`, remove the back. Those positions are older than `i` and smaller than it, so they can never be a maximum again. `i` stays in every window they could have appeared in, and it is bigger.
3. Append `i`. Once `i >= k - 1`, the window is full, and `nums[front]` is the answer for the window that ends at `i`.

## Why popping is safe

Say position `a` is before position `b` and `nums[a] < nums[b]`. Every window that contains `a` and also reaches `b` has `b` in it with a bigger value, so `a` is never that window's maximum. Every window that contains `a` but not `b` ends before `b`, and those windows were already answered. So `a` has no future. That is the whole proof. The stored values are a staircase of candidates that can still win later.

## Why only the front expires

Indices are appended in increasing order, so the front is the oldest stored one. If the oldest stored index is still inside the window, every other stored index is inside too. If it is not, it is exactly `i - k`, because I checked at every step and one index leaves at a time. One check per step is enough.

## Ties

I pop only strictly smaller values. Equal values stay. The deque is then non-increasing, not strictly decreasing, and the front is the earliest maximum in the window. If I used `<=` the front would be the latest one. Both give the same answer values. They differ when the trace shows which index won, so the repository fixes one rule and tests it.

## Cost

Every index enters once and leaves at most once, either popped from the back or expired from the front. That gives O(n) total work even though one step can pop many entries. The deque holds at most `k` indices, so live space is O(k), plus the output. My core class stores the deque in a ring of size `k` so it does not allocate more than that.

The brute force scan is O(nk). With `n = 100000` and `k = 50000` that is about two and a half billion comparisons, which is why the deque matters here and not for a toy array.

## Mistakes worth naming

- Storing values instead of indices. Then I cannot tell when the front expired.
- Checking expiry with `i - k + 1`. The index that leaves when the window ends at `i` is `i - k`.
- Reporting an answer before the first full window. The first answer is at `i = k - 1`.
- Popping with `<=` and then reasoning as if the front were the first maximum.
- Rebuilding the deque for each window. That throws away the reason it works.

## Recognizing it in a problem

Three cues usually show up together. The window has a fixed length, or its left edge only moves forward. The question asks for the largest or smallest value inside the current window, not a sum or a count. And the answer is needed at every step, so a single overall maximum would not do. Phrases such as "the best of the last k" or "within k positions" are the same cue in disguise. Jump Game VI says it that way: the best earlier score within the previous `k` positions.

If the window can jump backward, or the question is about the median or the third largest, stop. The deque only knows the extreme. Other structures fit those questions.

## Traces that show the shape

The ledger on the next pages walks the main sample. These shorter runs show where the deque gets big, where it stays tiny and what ties look like. Every number below comes from running the core class, not from my head.

Falling values: `5 4 3 2 1`, `k = 3`. Nothing is ever popped, because no new value beats the tail. The deque is `0 1 2`, then `1 2 3`, then `2 3 4`. It holds `k` indices at every full window, which is the largest it can get. The answers are `5 4 3`, with two expiries and zero pops.

Rising values: `1 2 3 4 5`, `k = 3`. Every new value beats everything stored, so the deque is just the newest index after each arrival. The answers are `3 4 5`, with four pops and zero expiries. The front never gets old, because it is always the latest index.

Equal values: `2 2 1 2 2`, `k = 2`. The answers are `2 2 2 2`. The deque is `0 1`, then `1 2`, then `3`, then `3 4`. The winner indices are 0, 1, 3 and 3. Equal values are kept, so index 3 stays in front when index 4 arrives with the same value. The single pop happens when index 3 arrives and removes the 1 behind it.

Negative values: `-3 -5 -1 -1 -7`, `k = 2`. The answers are `-3 -1 -1 -1`. Nothing about the algorithm cares about the sign. A common slip is starting a running maximum at 0, and that would answer 0 for every window here. The deque never needs a starting value.

The two extremes of `k`. With `k = 1` each window is one element, the deque holds one index at a time, and each arrival expires the previous one. For `4 1 3` the answers are `4 1 3` with two expiries. With `k = n` there is one window. For `4 1 3` and `k = 3` the answer is `4`, the deque ends as `0 2`, and one pop removed the 1.

## The bookkeeping identity

Every index is appended exactly once, and it leaves in one of three ways: popped, expired, or still sitting in the deque at the end. So `appends = pops + expiries + final deque size`, and `appends` is `n`. Check it on the traces. The main sample has 8 = 6 + 1 + 1. Falling values have 5 = 0 + 2 + 3. Rising values have 5 = 4 + 0 + 1. When a hand trace breaks this identity, I have dropped or double counted an index.

## Habits that keep it correct

Write the step in the same order every time: expire, pop, append, answer. A fixed order makes hand traces comparable with the program output. The expiry check uses the front index, so an old front cannot be mistaken for the maximum. Keep `k` and the output length `n - k + 1` visible while you code; most off by one bugs here are the answer slot or the first full window.

I also test with a brute force on tiny arrays that contain many equal values and negative numbers. Random arrays with large distinct values hide tie bugs and sign bugs, and the tests in this lesson use small value ranges on purpose.

## Variants worth knowing about

The minimum of every window is the mirror image: flip the pop comparison. That is the next row in the PDF, so I keep it for its own lesson. Returning the index of the winner instead of the value uses the same deque. The structure also works on a stream, because each step needs only the new value and the stored indices, never the future. What does not carry over is a window with removals from the middle, or a rule that needs more than the extreme.

## Questions to answer before moving on

1. Why does the deque store indices and not values?
2. Which end expires, and why only that end?
3. Why can a popped value never matter later?
4. What is the largest the deque can get, and for which kind of input?
5. How do equal values change the winner index but not the answer?

## Where to go next

The [proof page](../explanations/deque-window-proof.md) turns these claims into an invariant and checks them on a trace. The [contract page](../explanations/deque-window-contract.md) fixes ties, bounds and output ownership. The [comparison](../comparisons/deque-versus-alternatives.md) puts the deque next to brute force, a heap with lazy deletion and a sparse table. The [worked ledger](../worked-examples/deque-window-ledger.md) follows the sample array step by step. Practice and solutions come after those. The [pattern page](../../patterns/monotonic-deque-window.md) holds a reusable copy of the code. The root pattern [monotonic stack basins](../../patterns/monotonic-stack-basins.md) is a different structure with a related pop rule.
