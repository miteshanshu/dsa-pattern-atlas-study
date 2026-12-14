[Patterns](../README.md) | [Repository root](../README.md)

# Heap Invariant and Heapify

![Diagram: the rule and the repair](diagrams/heap-invariant-and-heapify.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A complete tree is held in an array] --> B[Every parent is no larger than its children]
  B --> C[A node is repaired by walking it down]
  C --> D[The smallest child takes its place]
  D --> E[One path is repaired and nothing else moves]
```

</details>

## Central idea and why it works

A heap is a complete tree, so an array holds it with no gaps and the indexes do the work of the links: index i has its children at 2i+1 and 2i+2 and its parent at (i-1)/2. The rule is one comparison per edge, every parent no larger than either child, and it says nothing about two siblings.

That weaker promise is what makes the structure cheap to keep. A sorted array would order every pair; a heap orders only the edges, which is why the smallest value of the whole array sits at index zero while the rest of the array is nearly unordered.

A repair at one index walks down: compare the node with its two children, move the smallest of the three into the node's place, and continue from the child the value came from. The walk stops at a leaf or as soon as the node is already the smallest, so it costs one comparison per existing child on one path and nothing anywhere else.

## Complexity and when to choose it

One repair costs the height of the tree, which is the logarithm of the count, and the space is nothing beyond the array. A repair on an array that is already a heap changes nothing, and that property is what lets the same method run over every node of an array to build a heap, or over one path to restore the rule after a value is inserted or removed.

Choose the structure when only the front matters and the values keep changing: the smallest of a stream, the k largest of a list, the next pile to halve, the two halves of a stream around its median. It is the wrong structure when the whole order is needed, because a heap does not have one.

One repair is not a build. A repair fixes the path it walks and nothing else, so an array with breaks on several paths needs one repair per node, taken from the bottom up, which is the build row's reading.

## Template implementation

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

## Pitfalls

- Comparing the node with only one child, which misses the smaller of the two and breaks the rule it was meant to restore.
- Continuing from the node instead of from the child the value came from, which walks the wrong path.
- Reading one repair as a build, when an array with several breaks needs one repair per node.
- Comparing two siblings, which the rule never does and which costs a comparison for nothing.
- Assuming a heap is sorted, which it is not, and which is why an ordered walk over it is not an ordered answer.

## Where to read next

- [Ordering Invariant](ordering-invariant.md) is the search-tree rule this one is often confused with.
- [Postorder Tree DP](postorder-tree-dp.md) is the other reading of a tree that this chapter turns upside down.
- [The row that writes this guide](../20-heap-and-priority-queue/notes/01-min-heap.md)
