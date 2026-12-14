# Practice

The row's own problem is Huffman Coding, which the row teaches through its own class and demo. The practice below is the same heap-and-greedy reading on two problems where the choice is easy to see.

## 2208 Minimum Operations to Halve Array Sum

Each operation halves one number, and the question is how many operations it takes to remove half of the total.

1. Halving a larger number removes more than halving a smaller one.
2. Keep the numbers in a max-heap and halve the largest each time.
3. Stop as soon as the removed total reaches half of the original sum.

This is the row's reading with the heap on top instead of at the bottom: the choice is which weight to take, and taking the largest removes the most.

[Hints and the solution](../solutions/minimum-operations-to-halve-array-sum-2208.md).

## 2558 Take Gifts From the Richest Pile

Every second, take the gifts from the fullest pile and leave the floor of its square root. The question is what is left after a given number of seconds.

1. The fullest pile is the one that gives the most.
2. Keep the piles in a max-heap and take the root each second.
3. Put the square root back and repeat.

This is the same reading again, with a replacement that is not a join: the heap is what makes the repeated choice cheap, and the answer is the sum of what is left.

[Hints and the solution](../solutions/take-gifts-from-the-richest-pile-2558.md).

## What the two add

Both are one choice repeated with a heap, which is the shape the row teaches, and both are checked against a second implementation rather than against a second copy of the reasoning: the halving against a breadth-first search over states, the gifts against a rescan of the piles.

![Diagram: the practice route](../diagrams/huf-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One repeated choice, two problems"] --> B["2208 halves the largest"]
 B --> C["2558 roots the fullest pile"]
 C --> D["Both checked against a second reading"]
```

</details>

[Editable diagram](../diagrams/huf-practice.mmd).

## Where to read next

- [The row](../notes/13-huffman-coding.md)
- [The ledger](../worked-examples/huf-ledger.md)
- [Huffman merging](../../patterns/huffman-merging.md)
