[Linked List](../README.md) | [Repository root](../../README.md)

# Merging Two Sorted Runs

## What the merge promises

Two chains, each already sorted, become one chain that is sorted and holds every node of both. The merge never compares a node with anything except the current front of the other run, and it never moves a node twice: each node is attached once, in the order the comparisons decide.

The promise is why merge sort works at all. If the halves are sorted, the smallest value of the whole chain is one of the two front values, so the merge can decide the next node of the answer by looking at two nodes and nothing else.

![Diagram: Compare the fronts, attach the smaller](../diagrams/sl-merge.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two sorted runs"]
 A --> B["Compare the two fronts"]
 B --> C["Take the smaller"]
 C --> D["Advance that run"]
 D --> E["One run ends, attach the rest"]
```

</details>

## The dummy node

The answer is built behind a dummy node, and a tail reference starts on the dummy. That removes the special case for the first node: the first attachment is written the same way as every later one, and the answer is the dummy's next reference at the end.

The dummy costs no write of its own, because it is created rather than linked. That is the same trick the chapter's merge lessons use, and the row reuses it rather than inventing a second shape.

## The tail attach

When one run runs out, the rest of the other is already sorted and already linked, so it is attached with a single write on the tail. The merge does not walk the remainder and does not write it node by node.

That single write is where the merge saves the most work on a chain. On the row's lesson chain the six merges together write twenty five references, and without the tail attach each merge would write every remaining node as well.

## Equal values

When the two front values are equal, the merge takes the left node. That keeps equal values in the order they arrived, which is what makes the sort stable. The row's tests check the order of duplicates rather than only the sorted values, because a merge that takes the right node on a tie produces a correctly sorted chain with a different order for equal values.

## What to take away

- The merge compares only the two fronts, and the smaller one goes next.
- A dummy node removes the special case for the first node.
- Only the chain a node came from advances.
- The rest of a spent run is attached with one write.
- Taking the left node on a tie is what makes the sort stable.
