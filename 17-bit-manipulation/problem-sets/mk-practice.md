[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: masks over values and over letters

Two problems, one Easy and one Medium, both free, neither used earlier in this repository.

## 1863. Sum of All Subset XOR Totals

[Solution](../solutions/sum-of-all-subset-xor-totals-1863.md)

The sum of every subset's XOR is the OR of all the values shifted by one place per free value, because each bit that appears anywhere is set in exactly half of the subsets. The official examples answer six and twenty-eight.

## 318. Maximum Product of Word Lengths

[Solution](../solutions/maximum-product-of-word-lengths-318.md)

Each word becomes a mask of its letters, and two words share no letter exactly when their masks are disjoint. The answer is the largest product of lengths over disjoint pairs. The official examples answer sixteen, four and zero.

## How to work them

- For 1863, enumerate the four subsets of one and three by hand and add their XORs.
- For 318, write the letter mask of two words and say what their and must be.
- Then read both solutions and say which part of each is a mask and which part is a choice.

![Diagram: the practice route](../diagrams/mk-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Practice route] --> B[1863 Subset XOR totals]
  B --> C[318 Word length product]
  C --> D[Both read masks]
```

</details>
