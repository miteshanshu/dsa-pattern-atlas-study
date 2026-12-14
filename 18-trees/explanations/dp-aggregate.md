[Trees](../README.md) | [Repository root](../../README.md)

# One number per subtree

## The idea

Some questions need only a single number from each subtree, such as the sum of its values. The number comes up from the leaves, and the answer is read by combining it with something known at the top.

## The largest product

Splitting one edge leaves a subtree below it and the rest of the tree above. The product of the two is the subtree's sum times the total minus that sum. So one pass computes every subtree's sum, and a second look compares each of them with the rest.

## Doing it in one pass

The total has to be known before the products can be formed, so the total is read first and the sums are gathered in a second pass. That is two linear passes, and it is the simplest shape. A single pass can do it as well by keeping every sum in a list and forming the products at the end.

## Why the aggregate is enough

The subtree's internal shape does not matter for the product, only its sum. That is what makes one number per node sufficient, and it is the reason the aggregate shape is cheaper than a table of states.

## The modulo

The best product is chosen on the full numbers and only the answer is reduced, because the largest product and the largest remainder are different questions. Reducing first would pick the wrong edge.

![Diagram: one number up](../diagrams/dp-aggregate.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read the total first] --> B[Sum every subtree]
  B --> C[Multiply each by the rest]
  C --> D[Take the best, then reduce]
```

</details>
