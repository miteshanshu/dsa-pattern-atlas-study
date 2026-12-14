[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: what is absent, and what a fold rebuilds

Two problems, one Medium and one Hard, both free, neither used earlier in this repository.

## 2433. Find The Original Array of Prefix Xor

[Solution](../solutions/find-the-original-array-of-prefix-xor-2433.md)

A prefix fold of an array is given, and the answer is the array. The first value is the first prefix, and each later value is two neighbouring prefixes XOR-ed, because the shared part of the two folds cancels. The official examples answer `[5,7,2,3,2]` and `[13]`.

## 41. First Missing Positive

[Solution](../solutions/first-missing-positive-41.md)

An unsorted array is given, and the answer is the smallest positive value it does not hold, in linear time and constant space. This one is a contrast rather than a repeat: the range is not known in advance and values may lie outside it, so the fold this lesson teaches cannot apply, and the array is rearranged so each value sits at its own index instead. The official examples answer three, two and one.

## How to work them

- For 2433, write the prefixes of a three-value array by hand and see which value the two folds share.
- For 41, say why the fold of this lesson cannot answer it before you read the solution.
- Then read both solutions and say what each one assumes about the values it is given.

![Diagram: the practice route](../diagrams/ms-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Practice route] --> B[2433 Prefix XOR array]
  B --> C[41 First Missing Positive]
  C --> D[Both rebuild what is absent]
```

</details>
