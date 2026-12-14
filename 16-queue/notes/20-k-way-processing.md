[Queue](../README.md) | [Repository root](../../README.md)

# K-Way Processing

## The row and what it asks

The chapter's last row puts several sorted runs side by side and asks for one sorted run out of them. Each run has a cursor, the smallest value still waiting in it is its head, and the next value of the answer is the smallest head among the runs. A line cannot answer that, because the run to take from changes with every value; a heap can, because the smallest head is always at its root.

The row teaches one technique, the priority queue, and the shape it takes here: the heap holds run indexes rather than values, and the comparison reads each run's head through the index. That is the same split the chapter's other rows make between a container and the state beside it.

## The guide this row maps

The technique already has a guide, [Priority Queue](../../patterns/priority-queue.md), so this row reuses it and adds no new page.

## The two forms and their rules

- The heap form: offer every run that has a head, poll the smallest, take its head, advance that run, and offer it again while it still has values.
- The sorting form: collect every value and sort, which uses no heap and is the check the merge is measured against.
- Both produce the same answer, and both read every value once; they differ in what the work is per value.

The heap form costs a logarithm of the number of runs per value, and the sorting form costs a logarithm of the total number of values, which is why the heap wins when the runs are many and long.

## The lesson

Four runs of three, three, three and two numbers.

```
run  values
0    1  4  7
1    2  5  8
2    3  6  9
3    0  10
```

- The merged run is `0 1 2 3 4 5 6 7 8 9 10`.
- The merge reads eleven offers, eleven polls and twenty-nine comparisons, and its heap peaks at four runs.
- The sorting form gives the same eleven values, and the merge agrees with it.

The first poll takes run `3`, because its head is `0`. Run `3` is offered again with its `10`, which is then the largest head in the heap, so it waits until the other three runs are spent.

## Three more sets, and what they show

- No runs at all merge to nothing, which is the empty answer rather than a refusal.
- A set with an empty run inside merges as if that run were absent, because a run with no head is never offered.
- Two runs that both hold a `1` come out in run order, which is what makes the merge stable.

The first shows that the answer's length is the sum of the run lengths, and the third shows that a tie needs the run's own index as a second key.

## What the answer has to keep true

- Every value of every run appears exactly once, in non-decreasing order.
- A run is offered only while it has a head, so no spent run is ever polled.
- The merge agrees with collecting and sorting on five hundred random sets of runs.
- The heap holds at most one entry per run, so its peak is the number of runs.

## Where this goes next

This is the chapter's last source row. What remains is the chapter's own review and the next chapter of the source, where the same containers reappear over trees rather than lists.

![Diagram: four runs, one heap, one answer](../diagrams/20-k-way-processing.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Four sorted runs wait"]
 A --> B["The smallest head leaves"]
 B --> C["The merge stays in order"]
```

</details>
