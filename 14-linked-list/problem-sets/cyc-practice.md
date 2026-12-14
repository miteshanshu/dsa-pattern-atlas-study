[Linked List](../README.md) | [Repository root](../../README.md)

# The practice route

## Three problems, one walk

Each problem on this page turns an input into a successor and then asks a question about the walk that follows. None of them needs a new technique: the row's two-rate walk answers one of them directly, and the other two are the same idea written over numbers and over an array.

![Diagram: The practice route](../diagrams/cyc-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["202: squares until one"]
 A --> B["565: index chains are cycles"]
 B --> C["645: value signs mark seats"]
 C --> D["Each checked against a brute force"]
 D --> E["Each keeps its input"]
```

</details>

## Easy: 202, Happy Number

Replace the number by the sum of the squares of its digits and repeat. The process either reaches one, where it stays, or it loops in a cycle that does not contain one. The question is which. The input is a positive integer up to the largest value an int can hold, and the official examples are nineteen, which is happy, and two, which is not.

This fits the row closely. The successor is a number, not a node, and the two-rate walk needs no change at all: one reference applies the sum once per round and the other twice, and a meeting at one is a happy number while any other meeting is not. The demo prints four steps to reach one from nineteen and eight steps for two to close its loop, and the harness checks every number from one to four hundred against a set of visited values.

## Medium: 565, Array Nesting

The array is a permutation of the values zero to n minus one, so each index points at exactly one other index and every chain of indices closes into a loop. The question asks for the longest such loop. The official example is five, four, zero, three, one, six, two, whose longest set holds four elements, and the second example is zero, one, two, whose answer is one.

The row's walk applies with the array as the successor function. A visited flag per index makes the total work linear, because each index is visited once across all chains, and the longest count wins. The demo prints the answer four for the official example and the lengths four and two for the chains starting at the first and second indices.

## Easy: 645, Set Mismatch

A set that should hold every number from one to n lost one number and repeated another. The question asks for both, in that order. The official examples are one, two, two, four, which answers two and three, and one, one, which answers one and two.

This problem uses the row's habit rather than its walk: it treats the array itself as a record. Each value names a seat, and the sign of that seat says whether the seat has been taken. A seat already marked is the duplicate and a seat left unmarked is the missing number. It is the same idea as marking nodes, written so that it needs no extra array.

## What each page checks

Every page states its own method and its own complexity, and every one of them is checked against a brute force on random inputs: a set of visited values for 202, an explicit walk from every index for 565, and a count array for 645. Each solution leaves its input unchanged, and the pages say so where it matters.
