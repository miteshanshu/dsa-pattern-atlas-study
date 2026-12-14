[Backtracking](../README.md) | [Repository root](../../README.md)

# Knight's Tour

## The row and what it asks

The row of the PDF is the Knight's Tour and its technique is Backtracking + Heuristics. A knight is placed on one square of a board of size n, and it has to visit every square exactly once with its own move, two squares one way and one square the other. The question is whether such a tour exists from that square, and the search that answers it is a backtracking walk whose only addition is the order in which it tries the eight moves.

The lesson uses three boards. A four by four board has no tour from any square, a five by five board has one from the corner, and the plain and ordered walks differ on the five by five by three orders of magnitude, which is the whole point of the row.

## The three lesson runs

The four by four board from the top left corner has no tour. The walk spends two thousand two hundred and twenty three calls, makes two thousand two hundred and twenty two placements, takes all of them back, and never gets deeper than fifteen squares. The ordered walk spends exactly the same, because the ordering can only reorder the moves and there is no tour to find, so the whole tree is visited either way.

The five by five board from the top left corner has a tour. The plain walk spends eight thousand eight hundred and forty calls, makes eight thousand eight hundred and thirty nine placements, takes eight thousand eight hundred and fifteen of them back, and reaches all twenty five squares. The ordered walk reaches the same tour in twenty five calls with twenty four placements and no undo at all.

The tour the ordered walk finds is one, twenty two, eleven, sixteen, seven on the first row, and so on to five in the bottom right corner. The validator of the lesson checks it against the eight moves and accepts it, and a plain oracle with no ordering finds the same answer on every board from one to five squares.

![Diagram: Knight's tour](../diagrams/18-knight-s-tour.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Place the knight"] --> B["List the eight moves"]
 B --> C["Order them by onward moves"]
 C --> D["Step to the first square"]
 D --> E["No square left: undo"]
 E --> F["Every square: tour"]
```

</details>

## What the heuristic is

The ordering is the fewest onward moves rule. For each of the eight moves that is still legal, count how many moves would be legal from the square it lands on, and try the moves with the smallest count first. A square with two onward moves is a corner of the search, and going there early is what keeps the walk from painting itself into a corner later.

The ordering never removes a move. It only decides which one is tried first, so the tree of choices is the same tree and the answer is the same answer. What changes is how much of the tree the walk has to visit before it finds a tour.

## Why the numbers differ so much

The counters measure work done before the first answer. The plain walk on the five by five board wanders: it places a knight, follows a legal chain, and only discovers at the twenty fifth square that something went wrong, then undoes and tries the next move. Most of its eight thousand eight hundred and fifteen undos are that discovery.

The ordered walk places a knight, always steps to the most cramped legal square, and reaches a full tour on its first attempt. Twenty five calls is the twenty five squares, one call each, and no undo means no branch died.

## What the row does not promise

The ordering is a heuristic and not a guarantee. It is very effective on the boards of this lesson and on larger boards from a corner, but there are boards and starting squares where it still has to undo, and there are starts where the tour exists and a different order finds it sooner. The row says that plainly rather than presenting the ordering as an algorithm with a bound.

The row also does not claim a tour for every board. Four by four has none from any square, three by three has none, and the search proves it by exhausting the tree, which is why those two runs are the expensive ones.

## Where the numbers come from

Every count on this page and on the ledger page is printed by the demo class of the lesson against the two boards. The plain oracle, which has no ordering at all, agrees with the ordered walk on every board from one to five squares and from every start on the first column, and it counts three hundred and four tours from the corner of the five by five board.

## What to read next

- [Why the ordering changes the work and not the answer](../explanations/knight-tour-heuristic-invariant.md) argues the property the row depends on.
- [What the lesson code promises](../explanations/knight-tour-heuristic-contract.md) lists the calls, the refused inputs and the counters.
- [Four readings of a tour](../comparisons/knight-tour-forms.md) puts the plain walk, the ordered walk, the validator and the count side by side.
- [The ledger of the five by five board](../worked-examples/knight-tour-ledger.md) walks the twenty five calls one at a time.
- [The practice route](../problem-sets/knight-tour-practice.md) has three problems that read a board or search it.
