[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: two lists relinked, and one stream per prime

Both problems are the same reading in a smaller shape. The twenty first merges two lists, where one comparison per value is already enough, and the three hundred and thirteenth merges as many sorted streams as there are primes.

## 21. Merge Two Sorted Lists

Easy. Two sorted linked lists are given as nodes, and the answer is one sorted list made by rearranging the links rather than by copying values. With two lists there is only ever one candidate per list, so a single pointer at the end of the answer and one comparison per value is enough.

- Merge the lists 1, 2, 4 and 1, 3, 4, where both contain a 4.
- Then merge two empty lists, and then an empty list with the list 0, and say what the dummy node is for.
- Then say what a heap would add here, and why it would only add work.

## 313. Super Ugly Number

Medium. A super ugly number has no prime factor outside the given list, and every such number is a smaller one times one of the primes. So the numbers can be read as one sorted stream per prime, and a min heap keeps the front of every stream.

- Find the twelfth super ugly number for the primes 2, 7, 13 and 19, where the answer is 32.
- Then the first for 2, 3 and 5, and say why the answer is 1 rather than 2.
- Then say what the set of pushed numbers is for, and which number would arrive twice without it.

## The order to try them

1. Read [one cursor per list](../explanations/mk-cursors.md) and write the merge from memory.
2. Solve 21, then say why two lists need no heap.
3. Solve 313, then say what each stream of the heap stands for.
4. Come back to [the row](../notes/11-merge-k-sorted-lists.md) and say what the two problems share with the row.

![Diagram: the practice route](../diagrams/mk-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[21 merges two linked lists by relinking] --> B[Two lists need one comparison per value]
  B --> C[313 reads one stream per prime]
  C --> D[A min heap holds the fronts of the streams]
  D --> E[A set keeps a number from arriving twice]
```

</details>

## Where to read next

- [Merge Two Sorted Lists](../solutions/merge-two-sorted-lists-21.md)
- [Super Ugly Number](../solutions/super-ugly-number-313.md)
- [The guide this row writes](../../patterns/k-way-merge-by-heap.md)
