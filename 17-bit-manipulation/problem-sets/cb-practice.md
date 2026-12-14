[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: one value's bits, and a range of counts

Two problems, both Easy, both free, neither used earlier in this repository.

## 191. Number of 1 Bits

[Solution](../solutions/number-of-1-bits-191.md)

One value's set bits, counted without any table. It is the single cell this row's table fills, so it is the place to check that the recurrence's addition is right. The official examples answer three for eleven, one for one hundred and twenty-eight, and thirty for a value with two zero bits in a word of ones.

## 762. Prime Number of Set Bits in Binary Representation

[Solution](../solutions/prime-number-of-set-bits-in-binary-representation-762.md)

A range of values, and the question is how many of them have a prime number of set bits. Counting each value on its own costs a pass per value; the table this row builds answers every count in one pass and the rest is a lookup and a small primality test. The official examples answer four and five.

## How to work them

- For 191, count eleven's bits by hand, then say how many shifts the loop took.
- For 762, write the counts of six to ten from the table and mark which are prime.
- Then read both solutions and say where each one gets its counts from.

![Diagram: the practice route](../diagrams/cb-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Practice route] --> B[191 one number's bits]
  B --> C[762 a range with prime counts]
  C --> D[Both read the same table]
```

</details>
