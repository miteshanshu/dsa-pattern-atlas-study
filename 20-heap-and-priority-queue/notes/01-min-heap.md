[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 1. Min Heap

## The problem in one line

A min heap is a complete tree held in an array, where every parent is no larger than either of its children, and that one rule is enough to keep the smallest value at the front.

## The shape and the rule

The tree is complete, so every level is full except the last, and the last fills from the left. That is what lets an array hold it with no gaps: the value at index i has its left child at 2i+1, its right child at 2i+2, and its parent at (i-1)/2.

| Index | Holds | Left child | Right child | Parent |
| --- | --- | --- | --- | --- |
| 0 | the smallest value | 1 | 2 | none |
| 3 | any value | 7 | 8 | 1 |

The rule is one comparison per edge: a parent is no larger than its children. It says nothing about two siblings, and nothing about values that are not on the same path, which is why a heap is not sorted and does not try to be.

## The lesson array

The row's lesson array is 50, 30, 70, 20, 40, 60, 80, which is the chapter's lesson tree written in level order.

| Reading | Value |
| --- | --- |
| Does the rule hold | no |
| The first index that breaks it | 1, because its parent is 50 and it holds 30 |
| One repair from the root | 4 comparisons and 2 swaps |
| Does the rule hold afterwards | no, because the value that reached index 1 is 20 and its parent is 30 |

That last line is the row's point: a repair fixes one path and nothing else. The array had several breaks, and one walk down from the root cannot fix the ones that are not on its path.

## The repair

A repair at an index compares the node with its two children, moves the smallest of the three into the node's place, and continues from the child the value came from. It stops when the node is already the smallest or when it reaches a leaf.

| Shape | Before | After | Comparisons | Swaps |
| --- | --- | --- | --- | --- |
| Already a heap | 10, 20, 30, 40, 50 | unchanged | 2 | 0 |
| One break at the root | 30, 10, 20, 40, 50 | 10, 30, 20, 40, 50 | 4 | 1 |
| A value that walks two levels | 90, 20, 30, 40, 50, 60, 70 | 20, 40, 30, 90, 50, 60, 70 | 4 | 2 |
| A leaf | 1, 2, 3 | unchanged | 0 | 0 |

A repair on a heap makes no swap at all, which is what makes the same method safe to call on every node of an array, as the build row does.

## The code

```java
public void siftDown(int index) {
    int i = index;
    while (true) {
        int left = leftChild(i);
        int right = rightChild(i);
        int smallest = i;
        if (left < size) {
            comparisons++;
            if (data[left] < data[smallest]) {
                smallest = left;
            }
        }
        if (right < size) {
            comparisons++;
            if (data[right] < data[smallest]) {
                smallest = right;
            }
        }
        if (smallest == i) {
            return;
        }
        int held = data[i];
        data[i] = data[smallest];
        data[smallest] = held;
        swaps++;
        i = smallest;
    }
}
```

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| One repair | one comparison per existing child on the path | none |
| The whole path | the height of the tree, which is the logarithm of the count | none |
| Reading the smallest value | constant, because it is at index zero | none |

![Diagram: the shape and the rule](../diagrams/01-min-heap.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A complete tree fits an array with no gaps] --> B[Index i has children 2i+1 and 2i+2]
  B --> C[Every parent is no larger than its children]
  C --> D[Siblings are in no order]
  D --> E[So one path down is enough to repair a node]
```

</details>

## Where to read next

- [The rule the array keeps](../explanations/hp-invariant.md)
- [One repair down a path](../explanations/hp-repair.md)
- [The array rule or sorted order](../comparisons/hp-forms.md)
- [The ledger of this row](../worked-examples/hp-ledger.md)
- [Practice route](../problem-sets/hp-practice.md)
- [The guide this row writes](../../patterns/heap-invariant-and-heapify.md)
