[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Walking every mask

## The walk

Count from zero to seven for three values. Each count is a mask, each mask is a choice, and the loop over the indices turns the choice into a subset.

## The first and last masks

Mask zero selects nothing, which is the empty subset and a real answer. Mask seven selects everything, which is the whole array. A walk that starts at one drops the empty subset, and a walk that ends at seven on a four-value array drops the last mask.

## The counters

Three values give eight masks and twenty-four bit tests, which is the length times the number of masks. The number of values actually taken across all subsets is twelve, because each value is taken in half of the masks.

## Where it goes wrong

- Starting the count at one and losing the empty subset.
- Building the subset once outside the loop, so every mask appends to the same list.
- Using a mask walk where the count of values is large, when the cost is exponential by nature.

![Diagram: from mask zero to mask seven](../diagrams/mk-walk.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Mask zero] --> B[Empty subset]
  B --> C[Mask one]
  C --> D[Value one]
  D --> E[Up to mask seven]
  E --> F[All three values]
```

</details>
