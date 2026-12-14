[Patterns](../README.md) | [Repository root](../README.md)

# Max Heap with a Greedy Refill

![Diagram: take the most frequent and hold it](diagrams/max-heap-greedy-refill.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The most frequent item blocks the next place] --> B[A max heap gives it in one read]
  B --> C[Take it and hold it for one round]
  C --> D[Place the item held before]
  D --> E[Every round separates the frequent item]
```

</details>

## Central idea and why it works

When the arrangement has to separate items from themselves, the only item that can make it impossible is the most frequent one. So every round places the most frequent item that is allowed right now, and the rule that makes the greedy safe is that the item just placed cannot be placed again immediately: it is held for one round, and the item held from the round before is released in its place.

The heap gives the most frequent item in one read, and the hold keeps the heap honest because every item in it is allowed to be placed. That is the whole reading: a max heap, one held item, and a check on the largest count before the first placement.

## Complexity and when to choose it

The heap holds at most one entry per distinct item, so a round costs the logarithm of the number of distinct items and the whole arrangement costs the length times that, with the counts held in one array. The arrangement is impossible exactly when the largest count passes the ceiling of half the length, because that many copies need at least that many other items between them.

Choose this reading when the items arrive over time, when the wait between two uses is more than one round, or when the same greedy has to decide something else as it goes. When the whole input is in hand and the wait is one round, laying the items out by count into the even places and then the odd places needs no heap and does the same work in one pass.

## Template implementation

```java
            if (held != null && held[0] > 0) {
                heap.add(held);
                pushes++;
            }
            if (top[0] > 0) {
                held = top;
                holds++;
            } else {
                held = null;
            }
```

## Pitfalls

- Putting the item straight back into the heap, which lets it be placed twice in a row.
- Releasing the held item after taking the next one, which leaves two of the same item allowed at once.
- Forgetting the check on the largest count, which builds half an arrangement before failing.
- Using a min heap, whose front is the item that matters least.
- Comparing the largest count with the length instead of with the ceiling of half.
- Holding the item for more than one round without a queue, which loses the release.
- Reading the problem as "no three in a row" when it says no two, or the other way round.

## Where to read next

- [Top K by Frequency](top-k-by-frequency.md) is the counting reading that supplies these counts.
- [Max Heap of Size K](max-heap-of-size-k.md) is the bounded heap that keeps the strongest of a stream.
- [The row that writes this guide](../20-heap-and-priority-queue/notes/15-reorganise-string.md)
