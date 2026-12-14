[Backtracking](../README.md) | [Repository root](../../README.md)

# Practice route for graph backtracking

## What this route is for

The row's technique refuses a candidate before placing it and takes a placement back when a branch dies. The three problems below practise the two halves of that: extending a partial answer that must keep growing by a rule, and placing values so that a distance rule holds at every step. None of them colours a graph, and the page says so plainly rather than pretending otherwise.

## The three problems

- Easy: there is none. The free colouring problems that would fit, 785 Is Graph Bipartite and 1042 Flower Planting With No Adjacent, are already used by the Handbook, and this route does not repeat them.
- Medium: 842 Split Array into Fibonacci Sequence. A digit string is cut into at least three pieces, each piece is a number without a leading zero, and each number after the second is the sum of the two before it. The search fixes the first two pieces and then extends by the only value that can follow, which is the row's extend and undo on a sequence instead of a graph.
- Medium: 1718 Construct the Lexicographically Largest Valid Sequence. The value one appears once and every other value appears twice, with its two copies exactly that many positions apart, and the largest such sequence is wanted. Values are tried from large to small, and a placement is refused when the position it needs is already taken, which is a placement rule read against what is already placed.
- Hard: 1866 Number of Ways to Rearrange Sticks With K Sticks Visible. A table over sticks and visible sticks, where the shortest stick either stands at the very front, which uses one visible stick, or hides behind one of the other sticks. This one fits weakly: it is a count over a table and not a graph search, and it is here because the row's chapter is about counting the leaves of a search as well as finding one.

![Diagram: Practice route](../diagrams/graph-backtracking-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["842 extends a growing split"] --> B["1718 places values by a distance"]
 B --> C["1866 counts arrangements"]
 C --> D["None of the three colours a graph"]
```

</details>

## How each one is read

842 is solved by fixing the first two pieces and then extending: the next value is forced, so the search either matches the digits or gives up on that pair of pieces. The class keeps the int limit in view, because a piece above the int range can never be part of an answer.

1718 is solved by filling the array from the left, always trying the largest unused value first, and refusing a value whose second position is already taken. Trying values from large to small is what makes the first complete array the largest one.

1866 is solved with a table. The shortest stick of a set of sticks is visible only when it stands at the very front, so it either stands there, which uses one visible stick, or it hides behind one of the other sticks in one of n minus one places, which keeps the visible count and gives the factor n minus one. The answer is kept modulo one billion and seven.

## What the practice does not cover

The row's own search is exponential, and none of these three is: 842 and 1718 are small searches over a bounded shape, and 1866 is a table. That gap is deliberate, because a colouring search has no known polynomial form and the route does not pretend to teach one.

The route also has no Easy problem, which is stated above rather than filled with a problem that does not fit. A reader who wants an Easy problem on the row's own ground should read the Graph Colouring lesson of this chapter and colour a small graph by hand.

## The order to solve them

Start with 842, because its rule is a sum and the undo is easy to see. Then 1718, where the rule reads the array that is already partly filled. Then 1866, which is a count and needs the table argument written down before any code.
