[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Two routes to the AND of a range

| Route | Steps | Extra memory | Reads the range | When to use it |
| --- | --- | --- | --- | --- |
| Shift both ends | One per differing bit | Two numbers | No | The stated problem, and the shortest code |
| Mask the differing bits | One per differing bit | Two numbers | No | When a mask is wanted anyway |

## What separates them

The shifting route ends with the answer directly and needs no mask. The masking route builds a mask of the low bits and clears them from one end, which is the same idea written for code that already works with masks.

## What they share

Both cost the width rather than the length of the range, and both answer the same number, which the tests check on five hundred random ranges and on the lesson. Neither ever looks at a value between the ends.

## Where it goes wrong

- Comparing the two by their steps, which count the same shifts.
- Choosing either route and then looping over the range as well.
- Assuming a long range is slow, when both routes ignore its length.

![Diagram: shift, or mask](../diagrams/cp-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Range] --> B[Shift until equal]
  B --> C[Mask the differing bits]
  C --> D[Both answer four]
```

</details>
