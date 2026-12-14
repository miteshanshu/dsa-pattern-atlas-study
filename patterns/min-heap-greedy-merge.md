[Patterns](../README.md) | [Repository root](../README.md)

# Min Heap with a Greedy Merge

![Diagram: the two shortest joined first](diagrams/min-heap-greedy-merge.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Joining two items costs their sum] --> B[A min heap gives the two smallest]
  B --> C[Pay the sum and push it back]
  C --> D[Short items end up deepest]
  D --> E[Every item is paid once per join]
```

</details>

## Central idea and why it works

When joining two items costs their sum, an item that is joined early is paid for again every time the result is joined, so the cheapest plan puts the smallest items deepest and takes the two smallest each round. A min heap gives those two in two reads, and pushing their sum back makes the joined item available for the next round.

The greedy is safe because of how the cost is built: the total is the sum over items of the item's size times the number of joins it sits inside, and swapping a deeper item with a shallower one never lowers that total when the deeper one is the smaller. That is exactly the order the greedy produces.

## Complexity and when to choose it

One entry per item, one fewer joins than items, and a logarithm per read, so the plan costs the items times the logarithm of the items. Choose this reading when the items arrive over time or when the pool changes for reasons other than the joins. When every item is in hand at the start, sorting once and keeping two queues, the unjoined and the joined, does the same work with two comparisons per round and no heap.

## Template implementation

```java
        while (heap.size() > 1) {
            long first = heap.poll();
            long second = heap.poll();
            pops += 2;
            long joined = first + second;
            cost += joined;
            merges++;
            if (plan.length() > 0) {
                plan.append("; ");
            }
            plan.append(first).append('+').append(second).append('=').append(joined);
            if (!heap.isEmpty()) {
                heap.add(joined);
                pushes++;
            }
        }
```

## Pitfalls

- Joining the two longest, which is the most expensive plan and looks symmetric until it is priced.
- Pushing the sum back only when the heap is non-empty, which loses the last join.
- Forgetting that the joined item is an item now and must be joinable again.
- Using a max heap, whose front is the item that costs most to join.
- Sorting once and then re-sorting every round, which is correct but pays a sort per join.
- Reading the problem as a minimum spanning tree, where the cost is the edge and not the merged weight.
- Assuming the number of joins depends on the order, when it is always one fewer than the items.

## Where to read next

- [Max Heap with a Greedy Refill](max-heap-greedy-refill.md) is the same smallest first idea where the held item cannot be used twice in a row.
- [Max Heap with a Cooldown Queue](max-heap-cooldown-queue.md) is the same idea with a wait of several rounds.
- [The row that writes this guide](../20-heap-and-priority-queue/notes/17-minimum-cost-to-connect-ropes.md)
