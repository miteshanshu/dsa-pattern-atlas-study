[Patterns](../README.md) | [Repository root](../README.md)

# Sift Down

![Diagram: the front leaves and the last value walks down](diagrams/sift-down.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The front value leaves] --> B[The last value fills its place]
  B --> C[Compare it with its two children]
  C --> D[The smallest child takes its place]
  D --> E[Repeat until the node is already smallest]
```

</details>

## Central idea and why it works

A heap keeps its front at index zero, so removing it would leave a hole where the whole array's indexing depends on a value being present. The array has to stay complete, so the hole is filled by the last value, which costs one copy and keeps every index where it was. That value was a leaf, so it was no smaller than its own parent, and at the root it can only be too large: the walk down is therefore the only repair it can need.

At each step the node is compared with its two children and the smallest of the three takes the node's place, then the walk continues from the child the value came from. It stops when the node is already the smallest or when it reaches a leaf.

## Complexity and when to choose it

One removal costs one comparison per existing child on the path, so the height of the tree, which is the logarithm of the count, and it moves nothing outside that path. Emptying a heap of n values costs n times that, which is a heap sort, and the values come out in order.

Choose the walk down when the front is consumed and the structure has to stay whole: a priority queue, a stream whose smallest is wanted repeatedly, a set of k candidates that has to drop one whenever a new value arrives. It is the wrong walk when the change is at a leaf, because then the value has to go up, and it is the wrong walk when the whole array is known in advance, because a bottom-up build is one pass over half the array.

## Template implementation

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

## Pitfalls

- Shifting every value left after removing the front, which costs the count and breaks the shape.
- Leaving the hole at index zero, which makes every child index wrong.
- Repairing upwards after a removal, which is the wrong direction for a value that can only be too large.
- Comparing with only one child, which misses the smaller of the two.
- Forgetting the last value when the heap becomes empty, which reads past the end of the array.

## Where to read next

- [Sift Up](sift-up.md) is the walk that this one mirrors.
- [Heap Invariant and Heapify](heap-invariant-and-heapify.md) is the rule both walks keep.
- [The row that writes this guide](../20-heap-and-priority-queue/notes/04-heap-deletion.md)
