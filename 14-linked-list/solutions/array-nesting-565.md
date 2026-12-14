[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 565. Array Nesting

Medium. The array is a permutation of zero to n minus one. A set starts at some index, takes the value there, then takes the value at that index, and so on, stopping just before a value would repeat. Answer the largest size such a set can reach. The array holds at least one and at most a hundred thousand values.

## The examples

- Five, four, zero, three, one, six, two answers four: starting at the first index the values are five, six, two and zero, and the next value would repeat.
- Zero, one, two answers one, because every index points at itself.

## The solution

Walk each chain with the array as the successor, marking every index as it is used. A marked index is never walked again, so the total work over all chains is one pass of the array. The longest chain wins.

![Diagram: Array nesting](../diagrams/cyc-solution-565.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Index points to a value"]
 A --> B["Follow it as a chain"]
 B --> C["Every chain is a cycle"]
 C --> D["Count each cycle once"]
 D --> E["Longest count wins"]
```

</details>

## What it costs

Every index is marked once and read once, so time is linear in the array's length and space is one flag per index. The input is not changed: the flags live in their own array.

## How it relates to the row

Every chain here is a cycle, because a permutation of zero to n minus one cannot leave the index range. So the row's question, whether there is a loop, has the same answer everywhere and the interesting question is the loop's length. The row's length call, which stands on a meeting node and walks round, is exactly what each chain needs, and the visited flags make the sum of those walks linear instead of quadratic.

## Three hints

<details>
<summary>Hint one</summary>

Write the walk from one index first, stopping when an index repeats. Then ask what happens if you start from every index without remembering anything.

</details>

<details>
<summary>Hint two</summary>

Without marks the same long chain is walked once for every index inside it, which is quadratic on a chain that covers the whole array. The marks turn that into one pass.

</details>

<details>
<summary>Hint three</summary>

A chain's length is not the same as the distance from its first index to the repeat; on the official example the chain from the first index has four elements and the one from the second has two.

</details>

## The accepted source

The accepted source walks with the flags and keeps the longest count, and the suite checks it against an explicit walk from every index on the official examples and on random permutations.
