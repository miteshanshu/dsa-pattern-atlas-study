# Counting the rings

[The row itself](../notes/09-rotting-oranges.md) · [Chapter 24](../README.md)

![Diagram: counting the rings](../diagrams/rotten-rings.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Read the queue width"] --> B["Take that many cells"]
    B --> C["Add one minute"]
    C --> D["Stop when nothing fresh"]
```

</details>

## The width is read before the pass

The queue holds one ring of the spread. Read its width at the top of a pass, take exactly that many cells, and the cells taken are one layer of distance from the sources. Everything the pass turns goes to the back of the queue and belongs to the next layer.

Without that reading there is no way to tell one layer from the next: the queue simply grows, and a walk that counts cells taken would be counting the wrong thing. The width is the only state the count needs, and it is why the loop is written as a pass over a fixed number rather than as a pass until the queue empties.

## When to stop

There are two stopping rules and the row uses both. The loop stops when the queue empties, which is the ordinary one, and it also stops when no fresh cell is left, which is what keeps the count exact: a pass that would turn nothing is never entered, so the last pass counted is always a pass that turned something.

The count is also why the answer for a board that is already clear is zero rather than one. The loop is never entered, no pass is counted, and the answer is the starting value.

## The negative answer

A fresh cell that no path of fresh cells joins to a rotten one is never reached. Counting the fresh cells before the walk and decrementing as each is turned makes that case a single test at the end: a count that is not zero means the board cannot be cleared, and the answer is minus one.

Doing it the other way, by scanning the board again afterwards, costs a second pass and gives the same answer. The count is cheaper and it fails loudly, because a walk that turns a cell twice would drive the count below zero and be caught.

## The table instead of the count

When every cell needs its own number, the ring count is replaced by a table. A cell's distance is written when it is first reached, and the walk reads a neighbour's distance to answer the next one, so the ring count is no longer needed at all.

The two forms are the same walk. What differs is whether the level is the answer or the means, and the row's code has one method for each so the difference can be read side by side.
