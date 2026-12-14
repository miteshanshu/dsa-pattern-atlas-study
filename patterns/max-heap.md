[Patterns](../README.md) | [Repository root](../README.md)

# Max Heap

## Central idea and why it works

A max heap is a complete binary tree in a block, with one rule: a parent is never smaller than its children. That single rule puts the largest value at index zero and keeps it there, so the value the caller wants most is one read away, while the rest of the block stays only as ordered as the rule requires.

The rules:

- The tree is stored in level order, so the parent of index `i` is `(i - 1) / 2` and its children are `2i + 1` and `2i + 2`.
- An offer writes at index `size`, adds one to the size, and sifts up while the value is larger than its parent.
- A poll reads the root, moves the last value into it, drops the size by one, and sifts down while the value is smaller than its larger child.
- The block is not sorted, and only the root is in its final place.
- The block grows by doubling and copies its values into the same indices, which keeps every parent-child pair intact.
- A capacity below one is rejected, and an empty poll refuses rather than answering a sentinel.

## Complexity and when to choose it

An offer and a poll each walk one path of the tree, so both cost the height, which is the logarithm of the size. A peek is one read. The space is the block's length, and a growth copies the values once.

Choose a max heap when the largest value is wanted repeatedly, or when the `k` smallest values have to be kept and the one to drop is the largest of the kept ones. The mirror rule is the useful one: the heap whose root is the value to read is the heap to keep, even when the question is about the other end.

## Template implementation

The row's engine: the reversed sift up, which is where the max heap differs from the min heap.

```java
    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            comparisons++;
            if (values[parent] >= values[index]) {
                return;
            }
            swap(parent, index);
            index = parent;
            siftsUp++;
        }
    }
```

## Where it goes wrong

- Reversing the comparison in the sift up but not in the sift down, which leaves a block that is ordered in one direction only.
- Reversing both comparisons but following the smaller child, which leaves the larger child below its parent.
- Copying a growth in a different order, which breaks every parent-child pair at once.
- Reading the block as sorted descending, which it never is.
- Keeping a min heap and negating the answers, which works for numbers and stops working for anything else.
- Answering a sentinel from an empty poll, which cannot be told apart from a value that was really in the heap.
- Reporting the block's length as the size after a growth, which counts cells that were never written.


![Diagram: the pattern in three steps](diagrams/max-heap.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Every comparison is reversed"]
 A --> B["The largest value reaches the root"]
 B --> C["A poll answers it first"]
```

</details>
