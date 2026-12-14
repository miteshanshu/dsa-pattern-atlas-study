[Backtracking](../README.md) | [Repository root](../../README.md)

# The practice route

## Three problems, one pattern

The row's pattern is a search that keeps its best answer, cuts a branch that cannot beat it, and orders its choices so a good answer arrives early. The three problems below all cut a search of their own, each with a different bound, and each one is free and unused in both repositories before this row.

There is no Easy problem here. The three that fit are Medium, Medium and Hard, and the page says so rather than reaching for an Easy that does not carry the pattern.

## Medium: 1981, Minimize the Difference Between Target and Chosen Elements

One number is chosen from each row of a matrix, and the sum of the chosen numbers has to land as close to a target as possible. The official limits are up to seventy rows and seventy numbers per row, every number between one and seventy, and a target up to eight hundred.

It fits the pattern closely. The sum only ever grows as rows are added, so a branch that has already passed the target by as much as the best distance found cannot get closer, and that is the cut. The walk also remembers the sums it has already tried at a row, because two ways of reaching the same sum at the same row lead to the same future.

## Medium: 2397, Maximum Rows Covered by Columns

A matrix of zeros and ones is given with a count of columns to choose. A row counts as covered when every one in it sits in a chosen column, and the question is the largest number of rows that can be covered. The official limits are at most twelve rows and twelve columns, with a column count between one and the number of columns.

It fits the pattern partly, and the page says which part is missing. The walk decides one column at a time, and its cut is a feasibility cut: when the columns left cannot fill the choice, the branch is dropped. There is no bound on the answer itself, because no cheap number above the covered rows of a partial choice is available here. The cut still removes branches, and the choice order is the column index.

## Hard: 2065, Maximum Path Quality of a Graph

A walk starts at node zero, has a time budget, and collects each node's value the first time it visits that node. The question is the largest quality over every walk that returns to node zero inside the budget. The official limits are up to a thousand nodes, two thousand edges, a time budget of at most one hundred, edge times of at least ten, and at most four edges at each node.

It fits the pattern closely, and it uses two cuts. A step whose time would pass the budget is dropped, and a walk whose quality plus every value still unvisited cannot beat the best quality found is cut. The second cut is a bound of the kind the row teaches, and the four edge limit is what keeps the walk short: with every edge costing at least ten, a path inside a budget of one hundred has at most ten steps.

## What the three do not do

None of the three is solved by copying the lesson's knapsack code. The first changes the state from a bag to a sum and the bound from a fractional fill to a distance that can only grow. The second has no answer bound at all. The third has a time limit in the state and a bound that shrinks as nodes are visited.

The solutions on the following pages are original and written for this row. No online verdict is claimed for any of them; they are checked against the official examples and against independent references, which the pages describe.

![Diagram: The practice route](../diagrams/branch-and-bound-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1981: closest sum"] --> B["2397: chosen columns"] --> C["2065: walk on a budget"] --> D["Same cut, other bound"]
```

</details>

## How to work through them

Read 1981 first and write the cut before you write the code: ask what a branch's best remaining outcome is, and compare it with the best distance already found. Then do 2397 and notice that its cut is about finishing the choice at all, not about beating a number. Leave 2065 until the first two are clear, because its state carries three things at once: the node, the time spent and which nodes have been visited.
