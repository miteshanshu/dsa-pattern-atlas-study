# Practice

The row's own problem is Connect Ropes, which the row teaches through its own class and demo. The practice below is the same repeated choice on two problems where the heap does the work.

## 2530 Maximal Score After Applying K Operations

Each operation adds a number to the score and replaces it with the ceiling of a third of itself. The question is the largest score after a fixed number of operations.

1. An operation adds the chosen number, so the largest adds the most.
2. The replacement only shrinks, so the largest stays the best choice.
3. Keep the numbers in a max-heap and take the root each operation.

This is the row's reading with the choice on top: the two-shortest rule becomes a largest-first rule, and the heap is what makes it cheap.

[Hints and the solution](../solutions/maximal-score-after-applying-k-operations-2530.md).

## 1834 Single-Threaded CPU

One processor, tasks that arrive at different times, and the shortest available task runs next. The question is the order the tasks run in.

1. Sort the tasks by arrival.
2. Keep a heap of the tasks that have arrived, shortest first, breaking ties by the smaller index.
3. When nothing has arrived, jump the clock to the next arrival.

This is the same reading again, and the heap holds what is available rather than what is shortest overall, which is the difference that makes the problem interesting.

[Hints and the solution](../solutions/single-threaded-cpu-1834.md).

## What the two add

Both are one choice repeated with a heap, and both are checked against a second implementation: the score against an exhaustive search over choices, the CPU order against a rescan of the available tasks.

![Diagram: the practice route](../diagrams/rop-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One repeated choice, two problems"] --> B["2530 takes the largest"]
 B --> C["1834 takes the shortest that has arrived"]
 C --> D["Both checked against a second reading"]
```

</details>

[Editable diagram](../diagrams/rop-practice.mmd).

## Where to read next

- [The row](../notes/14-connect-ropes.md)
- [The ledger](../worked-examples/rop-ledger.md)
- [Huffman merging](../../patterns/huffman-merging.md)
