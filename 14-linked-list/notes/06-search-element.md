[Linked List](../README.md) | [Repository root](../../README.md)

# Search Element

## The row and what it asks

This row is the sixth lesson of the chapter and the first about finding a node rather than changing one. The source row is Search Element with one technique, Linear Traversal. The name is the method: a chain has no index, so the only way to find a value is to visit nodes from the head and stop when the value turns up, and the cost of the search is the number of nodes that had to be read.

## The walk and what it answers

Every call in this lesson is one loop over the nodes. What changes is when the loop may stop and what it keeps as it goes.

- Find the first match and answer its position. The loop stops on the match, so a match at the third node costs three visits and a value that is absent costs the whole list.
- Answer only whether the value is there. That is the same walk with a yes or no instead of a position, and it costs the same steps.
- Count the matches, or answer the last position. Neither can stop early, because the answer depends on every node, so both cost the whole list however early the first match is.
- Start the walk part way in. The nodes skipped before the start still cost a visit, which is why a search from position two costs four visits to reach the fourth node.
- Search a sorted chain. The loop stops as soon as a value is larger than the target, so the search can end before the chain does even when the value is absent.
- Answer the smallest or the largest. The loop keeps the best position so far and compares every node with it, so it costs the whole list and one comparison per node after the first.

The lesson list shows these on two chains. On three, one, four, one, five, finding the value four costs 3 steps and 3 comparisons, finding nine costs 5 steps, counting the ones costs 5 steps, and the smallest and the largest each cost 5 steps and 4 comparisons. On the sorted chain one, two, four, seven, nine, finding the value five costs 4 steps and then stops, because seven is already larger.

![Diagram: Six shapes of one search](../diagrams/06-search-element.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A chain has no index"] --> B["Walk from the head"] --> C["Stop on the first match"] --> D["Count or last match: the whole list"] --> E["A sorted chain can stop early"] --> F["Best so far for the smallest"]
```

</details>

## The sentinel

The loop that searches a chain has two conditions in it: the node is not nothing, and its value is not the target. A sentinel removes the first one. A node holding the target is put at the end of the chain, so the loop is certain to stop on a value and needs no emptiness test at all; when the loop ends, the node it stopped on says whether the match was real.

On three, one, four, one, five the sentinel search for four costs the same 3 steps as the ordinary search, because the stopping point is the same. The difference shows when the value is absent: the sentinel walk visits six nodes, the five real ones and the sentinel, and reports no match, while the ordinary walk visits five and stops on nothing. The sentinel trades one extra visit for one less test per node, and it has to be taken off the chain again before the call returns, which the tests check.

## The two counters

A step is a node visited, whether or not its value was compared. A comparison is a value compared with the target. The two are the same for a search that compares every node it visits, and they are not the same for a search that starts part way in, where the skipped nodes cost a step each and no comparison. Keeping both is what makes the cost of the start visible, and it is the difference between this lesson and the deletion lesson before it, whose second counter was a saved reference.

## What the row does not promise

It does not promise a faster search. A chain has no random access, so even a sorted chain pays a walk, and the early stop saves only the nodes past the target. It does not promise that a match is unique, and the calls that answer the first and the last match disagree on purpose. It does not sort the chain, does not build an index, and says nothing about finding a node by position from the end, which the previous row's third problem used.

## Where the numbers come from

The demo prints every number above and the official examples of the three practice problems. The tests check the same counters call by call, and an array reference agrees with the chain on five families of two hundred random calls of add, find, count, last find, find from a start, the smallest and the largest, and the sentinel search. The empty list is checked separately: a search on it visits no node at all, and a sentinel search on it visits one.
