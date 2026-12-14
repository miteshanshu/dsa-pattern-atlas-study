[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 2. Max Heap

## The problem in one line

A max heap is the same complete tree held in the same array, with one word changed: every parent is no smaller than its children, so the largest value sits at the front.

## What changes and what does not

| Part | Min heap | Max heap |
| --- | --- | --- |
| The array form | index i has children 2i+1 and 2i+2 | the same |
| The parent index | (i-1)/2 | the same |
| The rule | a parent is no larger than its children | a parent is no smaller than its children |
| The check | the first parent larger than its child | the first parent smaller than its child |
| The repair | the smallest of three moves up | the largest of three moves up |

Nothing about the shape moves, because the shape is fixed by the count rather than by the values. That is why one class can be read as the mirror of the other, and why the indexes are shared.

## The lesson array in the other direction

The same array, 50, 30, 70, 20, 40, 60, 80, read as a max heap.

| Reading | Value |
| --- | --- |
| Does the rule hold | no |
| The first index that breaks it | 2, because its parent is 50 and it holds 70 |
| One repair from the root | 4 comparisons and 2 swaps |
| The array afterwards | 70, 30, 80, 20, 40, 60, 50 |
| Does the rule hold afterwards | no, because the value that reached index 2 is 50 and its child is 80 |

The min heap broke at index 1 and the max heap breaks at index 2, on the same array. The two rules disagree about which parent is at fault, which is the cleanest way to see that they are two rules and not two structures.

## The repair

| Shape | Before | After | Comparisons | Swaps |
| --- | --- | --- | --- | --- |
| Already a max heap | 50, 40, 30, 20, 10 | unchanged | 2 | 0 |
| One break at the root | 50, 70, 30, 20, 10 | 70, 50, 30, 20, 10 | 4 | 1 |
| A value that walks two levels | 10, 70, 60, 50, 40, 30, 20 | 70, 50, 60, 10, 40, 30, 20 | 4 | 2 |

The counts are the same as the min heap's on shapes of the same height, because the number of comparisons is one per existing child and the number of swaps is the number of levels the value fell.

## The code

```java
public void siftDown(int index) {
    int i = index;
    while (true) {
        int left = leftChild(i);
        int right = rightChild(i);
        int largest = i;
        if (left < size) {
            comparisons++;
            if (data[left] > data[largest]) {
                largest = left;
            }
        }
        if (right < size) {
            comparisons++;
            if (data[right] > data[largest]) {
                largest = right;
            }
        }
        if (largest == i) {
            return;
        }
        int held = data[i];
        data[i] = data[largest];
        data[largest] = held;
        swaps++;
        i = largest;
    }
}
```

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| One repair | one comparison per existing child on the path | none |
| Reading the largest value | constant, because it is at index zero | none |
| Reading the smallest value | a scan, because it can be any leaf | none |

That last row is the trade the direction makes: a max heap answers the largest question in constant time and the smallest not at all, and a min heap is the mirror image.

![Diagram: the same tree with the rule turned round](../diagrams/02-max-heap.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The same complete tree in an array] --> B[Every parent is no smaller than its children]
  B --> C[The largest value sits at index zero]
  C --> D[The indexes do not change]
  D --> E[Only the comparisons turn round]
```

</details>

## Where to read next

- [The rule turned round](../explanations/mx-mirror.md)
- [The repair that moves the largest](../explanations/mx-repair.md)
- [Two directions, one structure](../comparisons/mx-forms.md)
- [The ledger of this row](../worked-examples/mx-ledger.md)
- [Practice route](../problem-sets/mx-practice.md)
- [The guide this row reuses](../../patterns/heap-invariant-and-heapify.md)
