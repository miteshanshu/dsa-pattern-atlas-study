# Huffman Coding

A prefix code gives every symbol a binary string, and no string is the start of another. The cost of a code is the sum over symbols of the symbol's weight times the length of its string, so a common symbol should get a short string and a rare one can afford a long one.

Huffman's reading builds the code from the bottom: take the two lightest symbols, join them under one parent whose weight is their sum, and repeat until one tree is left. Every join adds the joined weight to the total, so the cost is the sum of the joined weights, and the depths are what the tree gives each symbol.

![Diagram: Huffman coding](../diagrams/13-huffman-coding.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each symbol needs a prefix code"] --> B["Weights are the symbol frequencies"]
 B --> C["Take the two lightest and join them"]
 C --> D["The joined weight is added to the cost"]
 D --> E["Repeat until one tree is left"]
 E --> F["Depths are the code lengths"]
```

</details>

[Editable diagram](../diagrams/13-huffman-coding.mmd).

## The reading

Put every weight in a heap. Take the two smallest, join them, and put their sum back. Each join costs the joined weight, so the running total is the cost of the code, and after one fewer join than there are weights the heap holds a single tree.

The depths come out of the tree: a symbol joined early sits deep and gets a long string, a symbol joined last sits at depth one and gets the shortest. The row prints the depths in the order the weights were given.

## Why the two lightest

The two lightest symbols are the deepest leaves in some best tree. If a best tree has a deeper leaf that is heavier than a lighter leaf higher up, swapping the two never raises the cost, because the heavier weight moves up and the lighter moves down. Repeating that swap leaves a best tree where the two lightest are the two deepest, and those two can be joined first without loss.

Once they are joined, the joined weight is a symbol of the smaller problem, and the same argument applies again. That is the whole proof, and it is why the reading is exact rather than merely sensible.

## The lesson

| Weights | Cost | Depths |
| --- | --- | --- |
| 1, 2, 3, 4 | 19 | 3, 3, 2, 1 |
| 5, 5, 5 | 25 | 2, 2, 1 |
| 7 | 0 | 0 |
| 1, 1, 1, 1, 100 | 112 | 3, 3, 3, 3, 1 |

The first case is the smallest where the reading has a choice: joining 1 and 2 costs 3, then joining 3 and 3 costs 6, then joining 4 and 6 costs 10, and the total is 19. The heavy-weight case shows what the reading does with a symbol that dominates: the 100 is joined last and gets a string of length one.

## What the cost means

The cost is also the number of bits a message with these frequencies needs, so the reading is a compression reading. The two lightest symbols get the longest strings and the heaviest gets the shortest, which is exactly the trade a prefix code makes.

## The checks

An exhaustive search tries every order of merges and returns the smallest total, and it agrees with the heap reading on two hundred random sets. A second check is the Kraft equality: the depths of a prefix code satisfy the sum of two to the minus depth equal to one, and the row asserts that on a hundred random sets as well.

## What to read next

- [Why the two lightest](../explanations/huf-two-lightest.md)
- [The cost of a prefix code](../explanations/huf-prefix-cost.md)
- [The three readings](../comparisons/huf-forms.md)
- [The ledger](../worked-examples/huf-ledger.md)
- [Practice](../problem-sets/huf-practice.md)
- [Huffman merging](../../patterns/huffman-merging.md)
- [Chapter 21](../README.md)
