[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: the cheapest values to remove, and the follower of a key

The first problem reads the counts and removes the cheapest whole values. The second counts the values that follow a key and takes the largest count.

## 1481. Least Number of Unique Integers after K Removals

Medium. Removing a value costs one removal per copy of it, so the cheapest values to remove are the ones with the fewest copies. Counting the values and placing each count in the bucket of its own size puts them in order without a sort.

- Answer 5, 5, 4 with a budget of one, where the single 4 is the cheapest value to remove.
- Then 4, 3, 1, 1, 3, 3, 2 with a budget of three, where the two cheapest values cost one and two.
- Then a budget too small for the cheapest value, where nothing can be removed.

## 2190. Most Frequent Number Following Key In an Array

Easy. One pass counts how often each value follows the key, and the answer is the value with the largest count. No heap is needed for the largest of a map of counts.

- Answer 1, 100, 200, 1, 100 with a key of one, where 100 follows twice.
- Then 2, 2, 2, 2, 3 with a key of two, where the key follows itself three times.
- Then say why a single comparison per entry is enough here and when a heap would be needed.

## The order to try them

1. Read [why a bounded heap of the counts](../explanations/tf-heap.md) and write the reading from memory.
2. Read [why a bucket array needs no comparison](../explanations/tf-buckets.md) and solve 1481 with buckets.
3. Solve 2190, then say what the map holds and why the largest count is enough.
4. Come back to [the row](../notes/09-top-k-frequent-elements.md) and say which reading you would pick for a stream of values.

![Diagram: the practice route](../diagrams/tf-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[1481 counts the values first] --> B[Then removes the cheapest counts]
  B --> C[2190 counts the followers of the key]
  C --> D[And takes the largest count]
  D --> E[Both start from a frequency map]
```

</details>

## Where to read next

- [Least Number of Unique Integers after K Removals](../solutions/least-number-of-unique-integers-after-k-removals-1481.md)
- [Most Frequent Number Following Key In an Array](../solutions/most-frequent-number-following-key-in-an-array-2190.md)
- [The guide this row writes](../../patterns/top-k-by-frequency.md)
