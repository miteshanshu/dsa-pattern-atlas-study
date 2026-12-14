[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: the pair, and the pair under a limit

Two problems, one Medium and one Hard, both free, neither used earlier in this repository.

## 421. Maximum XOR of Two Numbers in an Array

[Solution](../solutions/maximum-xor-of-two-numbers-in-an-array-421.md)

The answer is the largest XOR of any two values, and the greedy over prefixes finds it in thirty-one passes. The official examples answer twenty-eight and one hundred and twenty-seven.

## 1707. Maximum XOR With an Element From Array

[Solution](../solutions/maximum-xor-with-an-element-from-array-1707.md)

Each query asks for the largest XOR with a value no larger than a limit. Sorting the values and the queries by that limit turns the problem into inserts followed by queries, which is exactly what the trie is for. The official examples answer `[3,3,7]` and `[15,-1,5]`.

## How to work them

- For 421, say why a high bit outweighs every lower bit.
- For 1707, say what has to be true before a query may be answered.
- Then read both solutions and say which route each one uses.

![Diagram: the practice route](../diagrams/mx-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Practice route] --> B[421 Maximum pair XOR]
  B --> C[1707 XOR under a limit]
  C --> D[Both read bits from the top]
```

</details>
