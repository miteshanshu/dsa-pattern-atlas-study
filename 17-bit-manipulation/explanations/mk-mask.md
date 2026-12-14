[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Reading a mask

## What a mask names

Mask five is `101` over three values, so it takes the value at index zero and the value at index two, and skips index one. For one, two, three that is the subset one and three.

## How the bits are read

For each index, test the bit at that index: `mask & (1 << index)`. A non-zero answer means the subset takes that value. The test is one and one shift, so a mask costs n tests.

## The order the masks give

- Mask zero is the empty subset.
- Mask one takes the first value.
- Mask seven takes all three, which is the last mask.
- Every mask in between is one more subset, and no subset appears twice.

## Where it goes wrong

- Reading the mask from the wrong end, which reverses which index each bit names.
- Confusing the mask with the subset, when the mask is the choice and the subset is what it selected.
- Assuming the subsets come out in size order, when the mask order is by value.

![Diagram: mask five takes one and three](../diagrams/mk-mask.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Mask five is one zero one] --> B[Bit zero set]
  B --> C[Bit one clear]
  C --> D[Bit two set]
  D --> E[Take one and three]
```

</details>
