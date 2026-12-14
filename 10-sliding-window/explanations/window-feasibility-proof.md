# Window Feasibility Proof

[Sliding Window](../README.md) | [Repository root](../../README.md)

## The claim

Let `fit(L)` be true when some window of exactly `L` consecutive costs adds up to at most the budget `B`. The costs are never negative. Define `fit(0)` as true. Then `fit` is monotone: if `fit(L)` is true, then `fit(L - 1)` is true for every `L` from 1 up. The search returns the largest `L` in `[0, n]` with `fit(L)` true.

![Diagram: Window Feasibility Proof](../diagrams/window-feasibility-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["fit is yes up to an edge, no after it"] --> B
 B["Invariant: lo fits, answer is at most hi"] --> C
 C["Yes: lo becomes mid. No: hi becomes mid minus 1"] --> D
 D["The gap shrinks until lo equals hi"]
```

</details>

[Editable diagram](../diagrams/window-feasibility-invariant.mmd).

## Why the answer is monotone

Take a window of length `L` that costs at most `B`. Drop its last element. What remains is a window of length `L - 1`. Its cost is the old cost minus one cost that is at least zero, so it is at most `B`. So `fit(L - 1)` is true. By repeating this, `fit` is true for every length from 0 to `L`.

It follows that the set of lengths with `fit` true is `0, 1, ..., e` for one edge `e`, and the answer is `e`.

## The loop invariant

The loop keeps two numbers `lo` and `hi`.

1. `fit(lo)` is true. At the start `lo = 0`, which is true by definition.
2. `e <= hi`. At the start `hi = n`, and no window is longer than the array.

While `lo < hi` the loop asks about `mid = lo + (hi - lo + 1) / 2`. Because `lo < hi`, we have `lo < mid <= hi`, so `mid` is a new length inside the range. If `fit(mid)` is true, then `lo = mid` keeps the first part, since `fit(mid)` is true. It keeps the second part too, since `hi` does not change. If `fit(mid)` is false, then by monotonicity `e < mid`, so `e <= mid - 1`, and `hi = mid - 1` keeps the second part. The first part does not change.

## Why the loop ends

In the yes case the new gap is `hi - mid`, which is smaller than `hi - lo` because `mid > lo`. In the no case the new gap is `mid - 1 - lo`, which is smaller than `hi - lo` because `mid <= hi`. So the gap shrinks every round, and it cannot go below zero, because `mid - 1 >= lo`. The loop stops when `lo = hi`. Then `fit(lo)` is true and `e <= hi = lo`. Also `e >= lo`, because `lo` fits. So `e = lo`, which is the answer.

## Why the middle rounds up

If the middle were `lo + (hi - lo) / 2`, then for `hi = lo + 1` it would equal `lo`. A yes answer would set `lo = mid = lo` and the loop would run forever. With the upper middle, `mid > lo` always, as shown above. The form `lo + (hi - lo + 1) / 2` also never forms the sum `lo + hi`, so it cannot overflow.

## How many questions

The gap `g = hi - lo` starts at `n`. The upper middle gives a new gap of at most `floor(g / 2)`: in the yes case it is `hi - mid = g - ceil(g / 2) = floor(g / 2)`, and in the no case it is `mid - 1 - lo = ceil(g / 2) - 1`, which is below that. A gap of `g` takes at most `floor(log2(g)) + 1` rounds, so the search asks at most `floor(log2(n)) + 1` questions. For `n = 100000` that is 17. The test checks this bound for every `n` up to 60 and every edge, and checks 17 on a run of 100000.

## Why the scan answers fit

With prefix sums `pre`, where `pre[i]` is the sum of the first `i` costs, the cost of the window that starts at `s` with length `L` is `pre[s + L] - pre[s]`. The scan tries every start from 0 to `n - L` and returns true when one of them is at most `B`. For `L = 0` there is no question.

## The second form

When the unknown is a value `T`, the claim is the same with a different reason. If `T` can be reached with at most `k` new stations, the same stations reach `T - 1`, since the power of every city is at least `T` and so at least `T - 1`. So `reach(T)` is monotone and the loop above finds its edge. The scan for one `T` is a greedy pass, and its correctness is argued on the page for problem 2528.

## What fails if the claim is dropped

Take costs `-5 9 -5` and budget 0. The whole array costs -1, so length 3 fits. The windows of length 2 cost 4 and 4, so length 2 does not fit. With `n = 3` the first question is `mid = 0 + (3 - 0 + 1) / 2 = 2`. The answer is no, so `hi` becomes 1. The next question is about length 1, where the cost -5 fits, so the search returns 1, but the true answer is 3. That is why the class rejects negative costs.
