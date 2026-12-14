[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: the strongest values, and the largest sum

Both problems want k values rather than one, so both keep a min heap of size k and read it at the end.

## 1471. The k Strongest Values in an Array

Medium. Strength is measured as the distance from the centre of the array, and the centre is a selection of its own, so the row's partition finds it and then a heap keeps the k largest distances.

- Answer 1, 2, 3, 4, 5 with a k of two, where the centre is 3 and the answer is 5 and 1 in either order.
- Then 1, 1, 3, 5, 5 with a k of two, where both answers are the same value.
- Then 6, 7, 11, 7, 6, 8 with a k of five, and say which value the tie-break keeps.

## 2099. Find Subsequence of Length K With the Largest Sum

Easy. The sum of a subsequence is the sum of the values chosen, so the answer takes the k largest values and then puts them back in the order they appeared.

- Answer 2, 1, 3, 3 with a k of two.
- Then minus 1, minus 2, 3, 4 with a k of three, where a negative value has to be kept.
- Then say what the heap has to carry beside the value, and why.

## The order to try them

1. Read [why a min heap of size k](../explanations/kl-heap.md) and write the reading from memory.
2. Solve 1471, then say why the centre is found before the heap is filled.
3. Solve 2099, then say what the second array beside the heap is for.
4. Come back to [the row](../notes/07-kth-largest-element.md) and say when the partition is the better reading.

![Diagram: the practice route](../diagrams/kl-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[1471 selects the centre first] --> B[Then keeps the k largest distances]
  B --> C[2099 keeps the k largest values]
  C --> D[And carries their places]
  D --> E[Both read a min heap of size k]
```

</details>

## Where to read next

- [The k Strongest Values in an Array](../solutions/the-k-strongest-values-in-an-array-1471.md)
- [Find Subsequence of Length K With the Largest Sum](../solutions/find-subsequence-of-length-k-with-the-largest-sum-2099.md)
- [The guide this row writes](../../patterns/kth-largest-selection.md)
