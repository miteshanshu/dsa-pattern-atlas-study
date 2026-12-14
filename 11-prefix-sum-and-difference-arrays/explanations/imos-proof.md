# Why two marks per range price every point

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The marks keep one invariant

Claim: after the batch, the running sum `M[i]`, the sum of `diff[0..i]`, is the final value at point `i`. An update `[l, r, delta]` writes `+delta` at `l` and `-delta` at `r + 1`. For a point `i`, the first mark is inside the prefix exactly when `l <= i`, and the second exactly when `r + 1 <= i`, that is, `i` past the range. Before the range, neither is inside and the coefficient is `0`. Inside the range, only the first is inside and the coefficient is `1`. Past the range, both are inside and `1 - 1 = 0`. So `M[i]` collects `delta` from exactly the updates that cover `i`. This is the argument of the [difference array proof](diffarray-proof.md), and the marks array needs one extra cell so a range ending at the last point still has a home for its stop mark.

## The wrapped range is two ordinary ranges

On a circle of `n` points, an inclusive cyclic range `[l, r]` with `l > r` covers `l..n - 1` and then `0..r`. Splitting it into `[l, n - 1]` and `[0, r]` and marking each one gives coefficient `1` on exactly those points and `0` elsewhere, by the claim above applied to each part. The two parts do not overlap because `r < l`, so no point is counted twice. A range with `l <= r` needs no split. A range that would cover the whole circle is not produced by problem 798, whose ranges have length at most `n - 1`.

## Why the cost on a sum axis is a baseline plus ranges

In problem 1674 a pair `(a, b)` with target sum `s` costs `0` if `s = a + b`, `1` if `min(a, b) + 1 <= s <= max(a, b) + limit`, and `2` otherwise. Start every pair at `2`. Subtract `1` on the range `[min + 1, max + limit]`, which is where one change reaches `s`. Subtract another `1` at the single point `a + b`, where no change is needed. The point `a + b` always lies inside the one-move range, so there the cost is `2 - 1 - 1 = 0`, as required. The total cost of target `s` is the baseline `n` (which is `2` per pair over `n / 2` pairs) plus the running sum of these marks, and the answer is the smallest total over `s` from `2` to `2 * limit`.

## Why element `x` at index `i` loses its point on a cyclic range in problem 798

After rotation by `k`, the element at original index `i` sits at position `j = (i - k) mod n`, and it scores when `x <= j`. It loses its point when `j < x`, that is, `j` in `0..x - 1`. The rotations that put it at position `j` are `k = (i - j) mod n`, so the losing rotations are `k = i, i - 1, ..., i - x + 1` taken mod `n`: the cyclic range `[(i - x + 1) mod n, i]`. Marking one such range per element with `x > 0` and sweeping gives the number of points lost at every rotation, and the best rotation is the one that loses the fewest, smallest index first.

![Diagram: the invariant](../diagrams/imos-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start mark adds delta"] --> B
 B["Stop mark one past the end subtracts it"] --> C
 C["Running sum at i counts covering ranges"] --> D
 D["Wrapped range is two ordinary ranges"] --> E
 E["value(i) is exact"]
```

</details>
