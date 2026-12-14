[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Why the shared values cancel

## The identity again

`v ^ v` is zero for every value, and `0 ^ v` is `v`. Folding the indices and the array into one running number therefore pairs each present value with its own index, and each pair disappears.

## What is left

Exactly one index has no matching value, and exactly one value has no matching index. They are the same thing seen from two sides: the absent value is both the index without a value and the value without an index, so the fold lands on it.

## Why the range matters

The route needs the array's values to lie inside zero up to the length, because the indices are the other half of every pair. A value outside the range would appear in the fold with no partner and would corrupt the answer, which is why the code refuses it before folding.

## Where it goes wrong

- Treating the fold as a search, when it never looks at a value's position.
- Allowing values outside the range and still trusting the answer.
- Forgetting that the array may hold duplicates in other problems, where this route does not apply.

![Diagram: shared values cancel, one value is left](../diagrams/ms-pair.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Every index appears once] --> B[Every value but one appears once]
  B --> C[Folding both cancels the shared values]
  C --> D[Only the absent value is left]
```

</details>
