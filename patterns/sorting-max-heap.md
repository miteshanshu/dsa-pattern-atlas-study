[Patterns](../README.md) | [Repository root](../README.md)

# Sorting with a Max Heap

![Diagram: sort to fix the order, heap to take the best](diagrams/sorting-max-heap.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort by the limit each item needs] --> B[Push what the limit now allows]
  B[Push what the limit now allows] --> C[A max heap holds the best of them]
  C[A max heap holds the best of them] --> D[Take the front and raise the limit]
  D[Take the front and raise the limit] --> E[The sort makes the pushes one way]
```

</details>

## Central idea and why it works

Some problems give every item a price to start and a value once it is taken, and one number, the budget, decides which items are open. Sorting the items by their price and walking that order with one pointer turns the open items into a prefix: the pointer stops at the first item the budget cannot reach, and everything behind it has been pushed into a max heap keyed by value.

The front of the heap is then the best item the budget can reach, and taking it can only raise the budget, so the prefix never shrinks and no item is ever pushed twice. The reading is correct because taking the best available value never costs a later choice: after taking it the budget is at least as large as after taking any other open item, so every item that was open remains open, and the same number of picks remains.

## Complexity and when to choose it

The sort costs the items times the logarithm of the items, and every item is pushed once and popped at most once, which costs the logarithm of the heap for each. Choose this reading when the budget only grows, when the items are many and the picks are many, and when the items arrive in no order. When the picks are few or the list is short, walking every item on every pick finds the same answer with no sort and no heap, at a cost of picks times items.

## Template implementation

```java
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (one, other) -> Integer.compare(required[one], required[other]));
        PriorityQueue<Integer> heap = new PriorityQueue<>((one, other) -> Integer.compare(other, one));
        int cash = capital;
        int at = 0;
        int rounds = 0;
        int pushes = 0;
        int pops = 0;
        for (int round = 0; round < k; round++) {
            while (at < n && required[order[at]] <= cash) {
                heap.add(profits[order[at]]);
                pushes++;
                at++;
            }
            if (heap.isEmpty()) {
                break;
            }
            cash += heap.poll();
            pops++;
            rounds++;
        }
```

## Pitfalls

- Sorting by value instead of by the price to start, which pushes items the budget cannot reach.
- Using a min heap, which takes the cheapest value instead of the best one.
- Pushing an item again after it was already pushed, which counts its value twice.
- Rebuilding the open set every pick, which throws away the prefix the sort built.
- Continuing after the heap is empty, which claims a pick that takes nothing.
- Assuming the answer is the k largest values, which ignores the price of starting them.
- Sorting by price from the largest down, which leaves the first pick with nothing open.
- Letting the budget fall, which would break the prefix and the one-way pointer.

## Where to read next

- [Max Heap of Size K](max-heap-of-size-k.md) keeps only the k best values instead of every open one.
- [Max Heap + Greedy](max-heap-greedy-refill.md) takes the best value each round without a sorted prefix.
- [The row that writes this guide](../20-heap-and-priority-queue/notes/20-ipo-project-selection.md)
