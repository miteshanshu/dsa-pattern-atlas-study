[Backtracking](../README.md) | [Repository root](../../README.md)

# Why a cut cannot hide a better answer

## The claim

The bounded walk answers exactly what the plain walk answers. It visits fewer branches, it cuts branches the plain walk would have walked, and it never turns a better answer into a worse one.

## What the cut assumes

The cut rests on three facts, and the walk is only correct while all three hold.

The best value in hand is always a value some branch really reached. It starts at zero, which is the value of carrying nothing, and it is only ever replaced by a value read at a leaf. So the number the walk compares against is achievable and never optimistic.

The bound never underestimates what a branch can reach. The loose fill takes whole items while they fit and a fraction of the one that does not, so it spends the remaining room at the best rate available at each step. That is at least as good as any set of whole items that fits the same room.

The bound is computed over the same items and the same room the branch would use. Nothing still decidable is left out of it.

## Why the three facts give the answer

Take any branch the walk cuts. Its bound is no better than the best value in hand. Every leaf below that branch is worth at most the bound, because the bound is the best that branch could reach. So every leaf below the cut is worth at most the best value already in hand, and the answer found elsewhere is already at least as good.

The plain walk would have walked that branch and found leaves no better than the ones the walk already has. Cutting it changes the work and not the answer.

## What the invariant does not say

It does not say the two walks make the same number of calls. On the nine item run the plain walk spends six hundred and twenty nine calls where the bounded walk spends four hundred and seventy six, and on the ten item run one thousand five hundred and fifty one against one thousand and twenty three. The invariant is about the answer, and the counters are about the work.

It does not say the bound is tight. The fractional fill can be far above what whole items can reach, and then the branch is walked even though it holds nothing better. A tighter bound cuts more and costs more to compute, and the row does not weigh that trade for the reader.

It does not say the cut is free. Every call of the bounded walk computes the bound, which costs a pass over the items still to come, and on a list where the bound never fires those passes buy nothing.

![Diagram: The invariant](../diagrams/branch-and-bound-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A branch is cut"] --> B["Bound below the best"] --> C["No better leaf inside"] --> D["Best stays the answer"]
```

</details>

## Where it is checked

The test class compares the bounded walk and the ordered walk with a table over the capacity on two hundred random lists, and the ordered walk with an enumeration of every subset on one hundred and fifty more. The demo does the same on two hundred lists before it prints the official examples of the practice problems.
