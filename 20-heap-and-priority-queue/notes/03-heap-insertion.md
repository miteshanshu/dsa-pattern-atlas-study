[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 3. Heap Insertion

## The problem in one line

A new value joins a heap at the next free slot and walks up until its parent is no larger than it, so the shape stays complete and only one path changes.

## Why the walk goes up

The new value is always a leaf, because the array is complete and the next free slot is at the end. A leaf has no children, so nothing below it can break the rule; the only pair that can be wrong is the value and its parent. Fixing that pair moves the value into the parent's place, which leaves the same question one level higher, so the walk repeats upwards.

| Step | What is compared | What happens |
| --- | --- | --- |
| One | the value and its parent | the walk stops if the parent is no larger |
| Two | otherwise | they swap and the value moves up |
| Three | repeat | until the root or a smaller parent |

## The lesson stream

The seven chapter values pushed one at a time.

| Push | Array afterwards | Comparisons | Swaps |
| --- | --- | --- | --- |
| 50 | 50 | 0 | 0 |
| 30 | 30, 50 | 1 | 1 |
| 70 | 30, 50, 70 | 1 | 0 |
| 20 | 20, 30, 70, 50 | 2 | 2 |
| 40 | 20, 30, 70, 50, 40 | 1 | 0 |
| 60 | 20, 30, 60, 50, 40, 70 | 2 | 1 |
| 80 | 20, 30, 60, 50, 40, 70, 80 | 1 | 0 |

The first push makes no comparison because the heap was empty, and every later push makes one comparison per level it climbs. The value 20 climbed two levels and swapped twice; the value 70 stayed where it was put.

## The smallest value and the equal value

| Push | Array afterwards | Comparisons | Swaps |
| --- | --- | --- | --- |
| 5 into the seven values | 5, 20, 60, 30, 40, 70, 80, 50 | 3 | 3 |
| 5 again | 5, 5, 60, 20, 40, 70, 80, 50, 30 | 3 | 2 |

The smallest possible value walks every level to the root, which is the worst case of a push and still only the height. The second 5 makes the same three comparisons and only two swaps, because the walk stops as soon as the parent is equal rather than larger: the rule allows equal values, so a parent that is equal is already in order.

## The code

```java
public void push(int value) {
    if (size == data.length) {
        int[] grown = new int[data.length * 2];
        System.arraycopy(data, 0, grown, 0, size);
        data = grown;
    }
    data[size] = value;
    size++;
    siftUp(size - 1);
}

public void siftUp(int index) {
    int i = index;
    while (i > 0) {
        int parent = MinHeap.parent(i);
        comparisons++;
        if (data[parent] <= data[i]) {
            return;
        }
        int held = data[i];
        data[i] = data[parent];
        data[parent] = held;
        swaps++;
        i = parent;
    }
}
```

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| One push | one comparison per level climbed | none |
| The worst case | the height of the tree, which is the logarithm of the count | none |
| Growing the array | a copy when the array fills, which happens rarely and costs the count | twice the array at the moment of the copy |

![Diagram: the value that walks up](../diagrams/03-heap-insertion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The new value goes in the next free slot] --> B[The shape stays complete]
  B --> C[The value walks up while its parent is larger]
  C --> D[It stops at the root or at a parent no larger]
  D --> E[One path up is repaired]
```

</details>

## Where to read next

- [Why the walk goes up](../explanations/in-up.md)
- [What a push costs](../explanations/in-cost.md)
- [Insert, remove or build](../comparisons/in-forms.md)
- [The ledger of this row](../worked-examples/in-ledger.md)
- [Practice route](../problem-sets/in-practice.md)
- [The guide this row writes](../../patterns/sift-up.md)
