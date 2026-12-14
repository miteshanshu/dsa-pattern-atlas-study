[Backtracking](../README.md) | [Repository root](../../README.md)

# Why the ordering changes the work and not the answer

## The property

The ordering is a permutation of the moves that are still legal at a square. It is computed from the board and the squares already visited, and it does not depend on how the walk reached that square. So the ordered walk explores the same tree of partial tours as the plain walk, only in a different order.

## Why the answer cannot change

A tour exists exactly when some path down the tree reaches the twenty fifth square without repeating a square. The tree is the same tree, and the walk visits every branch of it that the rule allows, so the set of complete tours in the tree is the same set for both orders.

A walk that stops at the first tour it finds can only be affected by the order in the sense of which tour it finds first. On the five by five board both orders find the same tour, and that is a fact about this board rather than a property of the ordering.

## Why the work can change so much

The counters measure how many nodes of the tree are visited before the first answer. An order that puts cramped squares first tends to reach a dead end late and an answer early, and an order that puts roomy squares first tends to build a long chain that dies at the last square.

On the four by four board there is no answer at all, so both orders visit the whole tree and the counters are identical: two thousand two hundred and twenty three calls, two thousand two hundred and twenty two placements, two thousand two hundred and twenty two undos. That case is the control for the claim, because the ordering has nothing to save when the answer is no.

## Why the undo is the honest count

A placement is a square the walk filled. An undo is a square it had to empty again. The difference between the placements and the undos on the plain five by five run, eight thousand eight hundred and thirty nine against eight thousand eight hundred and fifteen, is the size of the branch that happened to survive, which is twenty four squares after the start.

The ordered run has no undo, so its placements are exactly the twenty four steps of the tour. A reader who wants to know whether an order is helping should read the undos first, because the calls alone can look large for a search that is making steady progress.

## What the property does not give

The property does not say the ordering is optimal, and it does not say it will find a tour quickly on every board. It says only that no tour is lost and no tour is invented. Boards where the ordering has to undo are not failures of the row, they are the row's own warning that a heuristic is a way of choosing, not a way of proving.

![Diagram: Ordering keeps the tree](../diagrams/knight-tour-heuristic-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The order is a permutation"] --> B["Same tree of partial tours"]
 B --> C["No tour lost, none invented"]
 C --> D["Counters measure the order"]
 D --> E["A no costs the whole tree"]
```

</details>

## How the code is held to it

Two checks hold the row to this page. The ordered tour is validated against the eight moves, so a tour that broke the rule would fail. And the ordered walk is compared with a plain oracle on every board from one to five squares and every start on the first column, so a lost tour would show as a disagreement.
