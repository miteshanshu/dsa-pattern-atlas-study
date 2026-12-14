# The practice route

## 1674. Minimum Moves to Make Array Complementary

An array of pairs and a limit, and the fewest changes that make every mirrored pair add to one value. A difference array over the possible sums scores every target at once: two moves for every pair by default, one inside the window a pair can reach, and none at the pair's own sum.

[The solution](../solutions/minimum-moves-to-make-array-complementary-1674.md)

## 995. Minimum Number of K Consecutive Bit Flips

Make every value one by flipping runs of exactly k, or report that it cannot be done. The leftmost zero forces a flip, and a difference array of the flips already started says whether each position is currently flipped.

[The solution](../solutions/minimum-number-of-k-consecutive-bit-flips-995.md)

## Why these two

Every range-update problem the chapter would reach for is already used by an earlier row, so the picks carry the difference array in two shapes. 1674 turns it into a scoring sweep where the marks move the cost up and down by one and two, and 995 uses it as a running count that stands in for flipping k cells. Both are free and both are new to the atlas.

![Diagram: the practice route](../diagrams/rng-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[1674 scores every target sum] --> B[One change or two per pair]
    B[One change or two per pair] --> C[995 counts active flips]
    C[995 counts active flips] --> D[The leftmost zero decides]
```

</details>
