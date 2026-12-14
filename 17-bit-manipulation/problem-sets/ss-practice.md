[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: a mask as a table index

Two problems, both Hard, both free, neither used earlier in this repository.

## 1799. Maximize Score After N Operations

[Solution](../solutions/maximize-score-after-n-operations-1799.md)

Pairs are taken from the array, the i-th pair scoring i times its gcd, and the answer is the largest total. The state is the mask of values already used, and the table holds the best score per mask. The official examples answer one, eleven and fourteen.

## 2172. Maximum AND Sum of Array

[Solution](../solutions/maximum-and-sum-of-array-2172.md)

Every value goes into a slot holding at most two, and the score is the sum of each value and-ed with its slot number. The state is the mask of values already placed, and the slots are filled in order with an empty slot allowed. The official examples answer nine and twenty-four.

## How to work them

- For 1799, say why the step number is the number of pairs already taken plus one.
- For 2172, say why a slot may be left empty and what that does to the table.
- Then read both solutions and say what each one stores per mask.

![Diagram: the practice route](../diagrams/ss-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Practice route] --> B[1799 Score after n operations]
  B --> C[2172 Maximum AND sum]
  C --> D[Both index a table by mask]
```

</details>
