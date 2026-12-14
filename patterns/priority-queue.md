[Patterns](../README.md) | [Repository root](../README.md)

# Priority Queue

## Central idea and why it works

A queue hands out work in the order it arrived. A priority queue hands out the work with the smallest key, whatever its arrival order was, so the caller says what matters and the container answers with the most urgent item it holds.

The rules:

- Store the key with the item, and compare keys only.
- Keep the container as a heap: the root is the smallest key, and every other cell is at least as large as its parent.
- On an offer, append and sift up until the parent is no larger. On a poll, take the root, move the last cell into it and sift down until both children are larger.
- Break ties by a second key that is fixed, such as the label, so equal keys still leave in one known order.

## Complexity and when to choose it

An offer and a poll both walk one path of the heap, so both cost the logarithm of the size, and the heap never needs the whole block sorted. A drain of `n` items therefore costs `n` logarithm steps rather than the `n` log `n` of a full sort.

Choose it when the work arrives over time and the most urgent item has to be found again after every arrival, which is exactly where a sort stops being enough: a sort needs every item in hand before it can start. Choose a plain sort when all the work is known at once and nothing arrives later.

## Template implementation

The row's engine: a poll that takes the root, moves the last cell into it and sifts down until the heap is ordered again.

```java
    public int poll() {
        if (size == 0) {
            throw new IllegalStateException("the priority queue is empty");
        }
        int top = cells[0];
        cells[0] = cells[size - 1];
        size--;
        if (size > 0) {
            siftDown(0);
        }
        polls++;
        return top;
    }
```

## Where it goes wrong

- Sifting up on a poll, which moves the largest key to the root instead of the smallest.
- Comparing children against the cell itself instead of against the best child, which leaves the heap unordered after one step.
- Forgetting the second key, so equal keys leave in whatever order the heap happened to hold them.
- Sorting the whole block on every offer, which costs more than the heap and answers the same thing.
- Treating a non-preemptive priority run as a queue problem, when all it is is a sort of the work in hand.


![Diagram: a key that orders the work](diagrams/priority-queue.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A key orders the work"]
 A --> B["The smallest key leaves"]
 B --> C["The heap keeps it cheap"]
```

</details>
