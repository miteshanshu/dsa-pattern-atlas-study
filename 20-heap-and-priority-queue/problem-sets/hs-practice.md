[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: values by count, and words by count

Both problems count first and then order the distinct keys. The first writes the whole array back out, the second takes only the first k.

## 1636. Sort Array by Increasing Frequency

Easy. The distinct values are what needs ordering, and the counts are known before the ordering starts, so the distinct values go into a heap and are sorted in place by it.

- Answer 1, 1, 2, 2, 2, 3 and check that the rarest value comes first.
- Then 2, 3, 1, 3, 2, where the two equal counts put the larger value first.
- Then say what the heap ranks as larger, and why the frequent values end up at the back.

## 692. Top K Frequent Words

Medium. Counting gives each word a number, and only the first k words of the order are wanted, so the heap is read k times instead of being emptied.

- Answer the six words with k of 2 and check that the tie goes to the smaller word.
- Then the ten words with k of 4.
- Then say why this reading takes the top of the heap instead of swapping it to the end.

## The order to try them

1. Read [why the two phases fit together](../explanations/hs-two-phases.md) and write the extraction loop from memory.
2. Solve 1636, then say what the heap ranks as larger and why the answer comes out rarest first.
3. Solve 692, then say what changes when only k values are taken.
4. Come back to [the row](../notes/06-heap-sort.md) and say why the sorted array costs more than the descending one.

![Diagram: the practice route](../diagrams/hs-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[1636 counts the values first] --> B[The distinct values go into a heap]
  B --> C[The whole array is written back out]
  C --> D[692 counts the words first]
  D --> E[Only the first k words are taken]
```

</details>

## Where to read next

- [Sort Array by Increasing Frequency](../solutions/sort-array-by-increasing-frequency-1636.md)
- [Top K Frequent Words](../solutions/top-k-frequent-words-692.md)
- [The guide this row writes](../../patterns/heap-sort.md)
