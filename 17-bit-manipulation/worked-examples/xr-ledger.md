[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked example: four, one, two, one, two

## The array

Five values, two pairs and one single: four appears once, one twice, two twice.

## The fold

- Zero XOR four is four.
- Four XOR one is five.
- Five XOR two is seven.
- Seven XOR one is six.
- Six XOR two is four.

Five steps, two pairs cancelled, and four left standing. Counting the same array gives the same survivor: one is seen twice, two is seen twice, and four is seen once.

## What the counters say

The fold's steps are the length of the array, five. The pairs it cancelled are two, which is `(5 - 1) / 2`. The survivor is four, and the written-out oracle reaches four from the same list.

## The same fold on other arrays

- One value needs no pair: a single seven folds to seven in one step.
- A pair around a zero leaves zero, because the pair cancels and the zero contributes nothing.
- Negative values cancel the same way, because XOR works on the bits, not on the sign.

![Diagram: five values, two pairs, survivor four](../diagrams/xr-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Five values] --> B[Two pairs]
  B --> C[Steps five]
  C --> D[Survivor four]
```

</details>
