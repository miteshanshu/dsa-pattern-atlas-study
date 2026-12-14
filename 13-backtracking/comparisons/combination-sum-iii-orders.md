# The same answer in four shapes

[Backtracking](../README.md) | [Repository root](../../README.md)

## What is compared

Four ways to answer the row's question for k of 3 and n of 7, and for every other pair the limits allow. Two of them build the answers and two count them, and the point of the page is that all four agree while costing very different amounts of work.

![Diagram: The four shapes](../diagrams/combination-sum-iii-orders.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["All 512 subsets"] --> B
 B["Bounded loop"] --> C
 C["Count by walk"] --> D
 D["Count by table"] --> E
 E["Same number four ways"]
```

</details>

## The full walk

The full walk visits every subset of the nine numbers and keeps the ones of size 3 and sum 7. It costs 512 visits, always, whatever the pair is, and it makes the question look like a filter over a fixed list.

Its virtue is that it needs no reasoning: no bound can be wrong because no bound exists. That is why it is kept in the class and used as one of the oracles.

## The bounded walk

The bounded walk takes the next number from a start value and stops a branch when the slots or the sums say it cannot finish. For 3 and 7 it makes 5 calls at a depth of 3, and it finds the same single answer.

The difference is the point of the row. The walk is smaller because the two bounds are statements about all completions of a branch, so a branch that fails either one can be dropped before any number is taken from it.

## The count by the same walk

The count runs the identical loop with the list removed. It returns one at zero slots and zero when n is not reached, and it adds what its branches return. For 3 and 7 it returns 1, for 3 and 9 it returns 3, and for 9 and 45 it returns 1.

The loop and the bounds are the same lines of reasoning; only the payload changes. This is worth seeing once, because it is the general shape of a count that is not a search over answers.

## The count by a table

The table keeps one row per number of slots and one column per amount. It walks the numbers from 1 to 9 and adds the ways that end at each amount, so the answer sits at the row of k and the column of n after nine steps.

The table costs k times n cells, which is small here, and it needs no recursion. It agrees with the mask count and with the bounded count on every pair of inputs the limits allow, and the tests hold all three to that.

## Which one to reach for

- If the question asks for the answers, the bounded walk is the one to write, because the bounds are the whole cost.
- If the question asks only how many, the count by the same walk costs the same reasoning with no list work.
- If the question asks for a number and the candidates are a fixed small set, the table is the shortest to write and the easiest to check.
- If the question is whether a particular answer exists, all four are overkill, and a single greedy walk from the largest number down is enough for this row's numbers.
