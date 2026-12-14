# Choose what an endpoint can certify

[Two pointers chapter](../README.md) | [Repository](../../README.md)

These three exercises share converging endpoints, but the proof for moving them changes. Solve them as separate contracts. The [main note](../notes/01-opposite-direction-two-pointers.md), [template](../patterns/left-right-convergence.md) and [comparison](../comparisons/convergence-or-window.md) prepare the distinctions. Later source rows remain unfinished even though these exercises use their applications here.

## Easy 344, Reverse String

[Official problem](https://leetcode.com/problems/reverse-string/) | [Separate original solution](../solutions/reverse-344.md)

<details>
<summary>Hint 1</summary>

Write the destination index for each original position.

</details>

<details>
<summary>Hint 2</summary>

One swap can settle both endpoints without losing either char.

</details>

<details>
<summary>Hint 3</summary>

After swapping, move both ends. Stop before crossing; an odd middle needs no work.

</details>


## Medium 11, Container With Most Water

[Official problem](https://leetcode.com/problems/container-with-most-water/) | [Separate original solution](../solutions/container-11.md)

<details>
<summary>Hint 1</summary>

Start with widest remaining pair and record its area.

</details>

<details>
<summary>Hint 2</summary>

If one wall is shorter, what bound holds for every nearer partner using that wall?

</details>

<details>
<summary>Hint 3</summary>

Every such pair is dominated by the current pair. Retire the shorter wall; on a tie either end is safe.

</details>


## Hard 42, Trapping Rain Water

[Official problem](https://leetcode.com/problems/trapping-rain-water/) | [Separate original solution](../solutions/rain-42.md)

<details>
<summary>Hint 1</summary>

At one position, water depends on the smaller of both side maxima.

</details>

<details>
<summary>Hint 2</summary>

Keep actual maxima over the already processed prefix and suffix.

</details>

<details>
<summary>Hint 3</summary>

When leftMax<=rightMax, move left, update its maximum, and finalize that position. Otherwise do the symmetric right step.

</details>

## Check the difference

Reversal changes the original array. Container and rainwater do not. Container maximizes one area; rainwater sums settled depths. All three native Java 17 classes compile separately and each passes 30000 independent queries plus both official examples. Full repository validation is local, not an online acceptance record or personal solved claim. Read the dry runs and explain why a movement is safe before reusing the loop.

## Visual contract

![Diagram: convergence-practice](../diagrams/convergence-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph A[Easy 344]
 B[Reversed destinations] --> C[Swap both endpoints]
 end
 subgraph D[Medium 11]
 E[One best rectangle] --> F[Retire shorter wall]
 end
 subgraph G[Hard 42]
 H[Sum of depths] --> I[Use certified side maximum]
 end
 C ~~~ E
 F ~~~ H
```

</details>

[Editable diagram](../diagrams/convergence-practice.mmd)
