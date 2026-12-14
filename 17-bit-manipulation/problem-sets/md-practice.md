[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: a cheapest pairing, and equal groups

One Hard and one Medium, both free, neither used earlier in this repository.

## 1879. Minimum XOR Sum of Two Arrays

[Solution](../solutions/minimum-xor-sum-of-two-arrays-1879.md)

Two arrays of the same length, and the second may be rearranged so that the sum of the pairwise xors is smallest. Every arrangement is a pairing, and the mask of columns already used says everything about the rest, so the row's assignment table answers it. The official examples answer two and eight.

## 698. Partition to K Equal Sum Subsets

[Solution](../solutions/partition-to-k-equal-sum-subsets-698.md)

A list of values and a number of groups, and the question is whether the values split into that many equal groups. The mask of placed values plus the running sum of the group being filled is the whole state, which is the row's second use of the table. The official examples answer true and false.

## How to work them

- For 1879, write the four pairings of two values by hand and say which mask each one takes.
- For 698, try to split four, three, two, three, five, two and one into four groups by hand before reading the solution.
- Then read both solutions and say what each one stores in a cell.

![Diagram: the practice route](../diagrams/md-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Practice route] --> B[1879 cheapest pairing]
  B --> C[698 equal groups]
  C --> D[Both sweep the masks]
```

</details>
