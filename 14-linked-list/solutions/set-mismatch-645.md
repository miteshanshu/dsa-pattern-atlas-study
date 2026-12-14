[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 645. Set Mismatch

Easy. A set that should have held every number from one to n repeated one of them and lost another. Given the resulting array, answer the repeated number and then the missing one. The array holds between two and ten thousand values.

## The examples

- One, two, two, four answers two and three.
- One, one answers one and two.

## The solution

Treat each value as a seat number and the array as the record of seats. For each value, look at the seat it names and flip the sign there. If the seat is already negative, that value is the duplicate. After the pass, the seat that is still positive is the missing number.

![Diagram: Set mismatch](../diagrams/cyc-solution-645.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Value v marks seat v"]
 A --> B["Seat already marked: duplicate"]
 B --> C["Seat left unmarked: missing"]
 C --> D["Return both in order"]
```

</details>

## What it costs

Two passes of the array, so time is linear and the extra space is the returned pair. The array is changed in place: the signs record which seats were taken, which is why the method returns before the caller can rely on the original values.

## How it relates to the row

This problem does not need the two-rate walk. It needs the row's habit of using what is already in the input as the record, the same way the detector uses node identity rather than a separate structure. It is on this page because it is the cheapest place to see that a marking question and a cycle question answer each other, and because the sign trick is what a chain's visited flag looks like when the chain is an array of indices.

## Three hints

<details>
<summary>Hint one</summary>

Sorting answers it in one line and costs a sort. Counting answers it with one extra array. The sign trick answers it with none.

</details>

<details>
<summary>Hint two</summary>

The absolute value names the seat, so the sign is free to carry information. Take the absolute value before indexing, or the second visit reads a negative index.

</details>

<details>
<summary>Hint three</summary>

A value that appears twice flips its seat twice, so the seat ends positive again. The duplicate has to be recorded on the second visit, while the seat is still negative from the first.

</details>

## The accepted source

The accepted source records the duplicate when it meets a seat that is already negative, then reads the single remaining positive seat as the missing number. The suite checks it against a count array on the official examples and on random broken sets.
