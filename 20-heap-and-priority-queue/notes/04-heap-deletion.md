[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 4. Heap Deletion

## The problem in one line

The smallest value leaves from index zero, the last value fills the hole so the tree stays complete, and that value walks down until the rule holds again.

## Why the hole cannot stay

The array holds a complete tree, so a hole at index zero would leave every later index in the wrong place: the children of the root are at 1 and 2, and if the root were missing the whole array would shift. Moving the last value into the hole keeps every index where it was and makes the tree complete with one fewer node.

| Step | What happens | Why |
| --- | --- | --- |
| One | the value at index zero is taken | it is the smallest, by the rule |
| Two | the last value moves to index zero | the shape stays complete |
| Three | the value walks down | it can only be too large for its new place |

## The lesson heap

The heap 20, 30, 60, 50, 40, 70, 80 emptied one poll at a time.

| Poll | Array afterwards | Comparisons | Swaps |
| --- | --- | --- | --- |
| 20 | 30, 40, 60, 50, 80, 70 | 4 | 2 |
| 30 | 40, 50, 60, 70, 80 | 4 | 2 |
| 40 | 50, 70, 60, 80 | 3 | 2 |
| 50 | 60, 70, 80 | 2 | 1 |
| 60 | 70, 80 | 1 | 1 |
| 70 | 80 | 0 | 0 |
| 80 | empty | 0 | 0 |

Every poll leaves a heap, and the values come out in order, which is what makes the removal the other half of the sort. The counts fall as the heap shrinks, because the walk down has fewer levels to cross.

## The small shapes

| Heap | Poll | Comparisons | Swaps | Left |
| --- | --- | --- | --- | --- |
| 5, 9 | 5 | 0 | 0 | 9 |
| 4 | 4 | 0 | 0 | empty |

A pair needs no comparison at all: the last value moves to the root, the heap is then one node, and a node with no children is already in order.

## The code

```java
public int poll() {
    int top = data[0];
    polls++;
    size--;
    if (size > 0) {
        data[0] = data[size];
        siftDown(0);
    }
    return top;
}
```

The two lines that matter are the copy of the last value into index zero and the repair from there. Everything else is bookkeeping, and the repair is the same walk the first row's array reading uses.

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| One removal | one comparison per existing child on the path | none |
| The worst case | the height, which is the logarithm of the count | none |
| Emptying the whole heap | the count times the logarithm, which is what a heap sort costs | none |

![Diagram: the front leaves and the last value walks down](../diagrams/04-heap-deletion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The smallest value leaves from index zero] --> B[The last value fills the hole]
  B --> C[The shape stays complete with one fewer node]
  C --> D[The only break left is on the path down]
  D --> E[So the repair walks down, never up]
```

</details>

## Where to read next

- [Why the last value fills the hole](../explanations/dl-move.md)
- [What a removal costs](../explanations/dl-cost.md)
- [A push, a removal or a build](../comparisons/dl-forms.md)
- [The ledger of this row](../worked-examples/dl-ledger.md)
- [Practice route](../problem-sets/dl-practice.md)
- [The guide this row writes](../../patterns/sift-down.md)
