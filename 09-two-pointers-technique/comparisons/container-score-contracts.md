# Write the score before choosing a pointer rule

The same array shape can hide different questions. I do not choose an endpoint move until I know what is being maximized or summed.

[Main note](../notes/10-container-with-most-water.md) | [Chapter](../README.md) | [Repository](../../README.md)

## One rectangle between two walls

Container With Most Water chooses i<j and maximizes distance times min(height[i],height[j]). Heights need not be sorted. The shorter endpoint family has an upper bound at its widest surviving partner. All-pairs is O(n squared); endpoint dominance is O(n) time and O(1) extra space. Intervening heights do not reduce this rectangle score.

Moving the taller wall is not justified by saying the current cap cannot improve. On [1,100,100], that wrong move returns 2 instead of 100. I must retire the shorter wall's entire bounded family, not discard the taller wall's unexplored partners.

## Visual certificate

![Diagram: container-objective-choice](../diagrams/container-objective-choice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Rectangle: width times endpoint minimum"] --> B["Retire shorter endpoint family"]
 B ~~~ C["Terrain sum: water above every column"]
 C --> D["Finalize using boundary maxima"]
 D ~~~ E["Stock: later price minus earlier price"]
 E --> F["Track minimum earlier price"]
 F ~~~ G["Sorted target: ordered endpoint sum"]
 G --> H["Retire impossible target sums"]
```

</details>

[Editable source](../diagrams/container-objective-choice.mmd).

## Sum above terrain columns

[Trapping Rain Water](../../04-arrays/notes/23-trapping-rain-water.md) adds water above individual bars. For [3,0,3], container area is 6 but rainwater volume is 3. Prefix/suffix maxima give a linear baseline with linear storage; the existing two-sided boundary method is linear with constant storage. The finalized-column proof is different from retiring one pair family. Later source 09.11 remains separate work.

## Profit from an earlier buy

[Stock buy and sell](../../04-arrays/notes/22-stock-buy-and-sell.md) maximizes prices[sell]-prices[buy] with buy<sell. Width is not multiplied into profit. A prefix minimum summarizes the best earlier buy. A quadratic baseline is complete; the one-pass method is linear and constant-space. Applying the container's min-times-width formula would change the question.

## Sorted pair sum

[Sorted pair sum](../notes/03-pair-sum-in-sorted-array.md) uses numeric order to retire impossible sums relative to a target. Container heights can be in arbitrary order. Sorting heights to imitate pair-sum movement destroys their original distances. Similar pointer syntax does not transfer the proof.

## Height ranking alone

For [8,1,1,8,7], choosing the two tallest lines scores 24; an 8 and the far 7 score 28. A heap or sort of heights needs a different completeness argument and must retain coordinates. It is not automatically an improvement over linear endpoint elimination.

## What may transfer

All these tasks benefit from a complete slow oracle, saved best separate from current state, exact arithmetic and boundary tests. Their movement certificates do not transfer automatically. Use [verified practice](../problem-sets/container-dominance-practice.md) to explain the differences before writing code. If no endpoint-specific upper bound exists, keep the all-pairs baseline and look for another structure instead of forcing two pointers.
