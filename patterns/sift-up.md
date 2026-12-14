[Patterns](../README.md) | [Repository root](../README.md)

# Sift Up

![Diagram: the value that walks up](diagrams/sift-up.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A new value joins at the end] --> B[Compare it with its parent]
  B --> C[Swap while the parent is larger]
  C --> D[Stop at the root or a smaller parent]
  D --> E[Only one path changes]
```

</details>

## Central idea and why it works

A heap is a complete tree in an array, so a new value can only join in the next free slot, which is a leaf. A leaf has no children, so nothing below it can break the rule, and the only pair that can be wrong is the value and its parent. Swapping that pair moves the value up one level and leaves the same question one level higher, so the repair walks upwards until the parent is no larger or the value reaches the root.

The swap is safe for everything it does not touch. The parent that moves down was already no larger than the value's siblings, because it was a parent in a heap before the push, so putting it into a leaf's slot cannot break anything below. That is why the walk never looks at another branch.

## Complexity and when to choose it

One push costs one comparison per level climbed, so the height of the tree, which is the logarithm of the count, and it uses no space beyond the array. When the array is full it is copied into one twice the size, which costs the count but happens after 1, 2, 4, 8 and so on pushes, so the average push stays constant.

Choose the walk up when a value arrives into a structure that is already a heap and the extreme is wanted afterwards: a priority queue, a stream of values whose smallest is asked for after each one, a set of candidates that keeps growing. It is the wrong walk when the change is at the root, because then the value has to go down, and it is the wrong walk when the whole array is known in advance, because a bottom-up build is one pass over half the array.

## Template implementation

```java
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

## Pitfalls

- Comparing with the sibling instead of the parent, which the rule never does.
- Stopping only when the parent is strictly smaller, which swaps an equal value for nothing.
- Walking up from the root, which makes no comparison and hides a wrong index.
- Copying the array without keeping the indexes, which moves every value and breaks the shape.
- Reading a push as a build, when the whole array needs one repair per node rather than one path.

## Where to read next

- [Heap Invariant and Heapify](heap-invariant-and-heapify.md) is the walk down that this one mirrors.
- [Recursive DFS](recursive-dfs.md) is the shape of a walk that a heap replaces with an index arithmetic.
- [The row that writes this guide](../20-heap-and-priority-queue/notes/03-heap-insertion.md)
