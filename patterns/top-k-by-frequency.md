[Patterns](../README.md) | [Repository root](../README.md)

# Top K by Frequency

![Diagram: count first, then order the counts](diagrams/top-k-by-frequency.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Count every value once] --> B[The counts are what the question is about]
  B --> C[A heap of size k orders them as it reads]
  C --> D[A bucket array uses a count as an index]
  D --> E[Both answer with the same k values]
```

</details>

## Central idea and why it works

A question about how often values appear is a question about their counts, and the order of the input carries no information about them. So the first pass always turns the array into a map from value to count, and everything after that works on the distinct values and their counts.

Two readings follow. A min heap of size k over the counts keeps the k strongest values and drops the rest at one comparison each, which is the reading to use when the counts are large or the values arrive over time. A bucket array indexed by count needs no comparison at all, because a count is a small whole number bounded by the length of the input, so it can be used as an address rather than as something to compare.

## Complexity and when to choose it

The heap reading costs the count plus the distinct count times the logarithm of k, and holds k values. The bucket reading costs the count plus the distinct count, and holds one slot per possible count. On a thousand values drawn from two hundred, with a k of ten, the heap made 339 comparisons and 111 moves and the buckets made 207 moves with no comparison.

Choose buckets when the counts are bounded by the input length and the input is in memory; choose the heap when the counts are not bounded, when the input is a stream, or when the distinct values are too many to bucket cheaply.

## Template implementation

```java
                comparisons++;
                if (!weaker(heapValue[0], heapCount[0], value, count)) {
                    continue;
                }
                heapValue[0] = value;
                heapCount[0] = count;
```

## Pitfalls

- Ordering the values before counting them, which does work that the counts make unnecessary.
- Keeping only the values in the heap when the comparison needs the count as well, so the two have to travel together.
- Reading the bucket array from the bottom, which returns the rarest values instead of the most frequent.
- Forgetting the tie rule, which decides the order of two values with equal counts.
- Bucketing a key that is not a small whole number, such as a sum or a distance, where the array would be enormous.
- Removing part of a value in a removal problem, which does not reduce the count of distinct values.

## Where to read next

- [Kth Largest Selection](kth-largest-selection.md) is the bounded heap this row reuses with counts instead of values.
- [Max Heap of Size K](max-heap-of-size-k.md) is the mirror reading for the kth smallest.
- [The row that writes this guide](../20-heap-and-priority-queue/notes/09-top-k-frequent-elements.md)
