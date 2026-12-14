[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: the median after every add, and the servers that free up

The first problem is this row's reading with an interface around it, and the second is the same idea of two heaps facing each other over a different pair of halves: servers that are free and servers that are busy.

## 295. Find Median from Data Stream

Hard. An interface adds one value at a time and asks for the median at any moment. The max heap holds the smaller half and the min heap the larger half, so the median is a front, or the mean of the two fronts.

- Add 1, 2, 3, 4 and 5, asking for the median after each, where the answers are 1, 1.5, 2, 2.5 and 3.
- Then the pair 2 and 3, where the median is 2.5, and say which heap holds the second value.
- Then say what happens to the two counts when the values arrive in descending order, and why the moves fall from six to two.

## 1882. Process Tasks Using Servers

Medium. Tasks arrive in order and each needs a server. A min heap holds the free servers ordered by weight and then by index, and another min heap holds the busy servers ordered by the time they free up.

- Place the tasks 1, 2, 3, 2, 1, 2 on the servers 3, 3, 2, where the answer is 2, 2, 0, 2, 1, 2.
- Then the seven tasks on the servers 5, 1, 4, 3, 2, where the answer is 1, 4, 1, 4, 1, 3, 2.
- Then say what the second heap is for, and what would go wrong if the busy servers were never moved back.

## The order to try them

1. Read [why two heaps face each other](../explanations/ms-two-heaps.md) and write the two heaps from memory.
2. Solve 295, then say which front holds the median when the count is odd.
3. Solve 1882, then say what each of the two heaps holds.
4. Come back to [the row](../notes/13-find-median-from-data-stream.md) and say what the two problems share.

![Diagram: the practice route](../diagrams/ms-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[295 asks for the median after every add] --> B[Two heaps answer it in constant time]
  B --> C[1882 asks which server takes each task]
  C --> D[A min heap of free servers by weight and index]
  D --> E[A min heap of busy servers by the time they free up]
```

</details>

## Where to read next

- [Find Median from Data Stream](../solutions/find-median-from-data-stream-295.md)
- [Process Tasks Using Servers](../solutions/process-tasks-using-servers-1882.md)
- [The guide this row writes](../../patterns/two-heaps-facing.md)
