[Linked List](../README.md) | [Repository root](../../README.md)

# Six readings of one search

## One question, six answers

The question is where the value is, and six shapes answer it, each with its own stopping rule and its own count of visits.

## The first match

Stop on the match. On three, one, four, one, five the value four costs 3 steps and 3 comparisons, and a value that is absent costs 5 steps and 5 comparisons. This is the shape every other one is measured against.

## Whether it is there

The same walk, answering a yes or a no. The cost is identical to the first match, which is why a search that only needs an answer should not be written as two walks.

## The count and the last match

Neither may stop, because a later node can change the answer. Both cost 5 steps on the same chain, and the count answers two for the value one while the last match answers position three.

## The walk from a start

The nodes before the start are visited and not compared. A search from position two for the value one costs 4 steps and 2 comparisons, which is the only place in the lesson where the two counters disagree.

## The sorted chain

The loop stops as soon as a value is larger than the target, so an absent value can be cheaper than the whole chain. On one, two, four, seven, nine the value five costs 4 steps, because seven ends the search, and the value nine costs 5.

## The sentinel

A node holding the target is appended, so the loop needs no emptiness test and always stops on a value. The cost is the same when the value is there and one visit more when it is not: 3 steps for four, 6 steps for nine.

![Diagram: The six readings](../diagrams/sel-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Where is the value"] --> B["First match: stop on it"] --> C["Presence: the same walk"] --> D["Count and last: the whole chain"] --> E["From a start: visits without comparisons"] --> F["Sorted: stop when values pass"] --> G["Sentinel: no emptiness test"]
```

</details>

## What the six share

All six read nodes from the head, none of them writes a reference, and each one's cost is the number of nodes its stopping rule allows it to read.

## When to reach for which

- The first match is the everyday search and the base of the others.
- Presence is the first match when only the answer matters.
- The count and the last match are for a chain where duplicates matter.
- The walk from a start is for searching a slice without copying it.
- The sorted chain is the one place a walk may stop before the end without a match.
- The sentinel is for a loop that is run often enough that one test per node is worth a temporary node.
