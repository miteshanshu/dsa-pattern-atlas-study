[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# The fold that leaves two values

## What the fold gives

Folding one, two, three, two, one, four cancels the pairs and leaves three XOR four, which is seven. Seven is not an answer: it is the two answers combined.

## Why seven is useful

Seven is `111`, and both three and four are set in it at some position: three is `011` and four is `100`, so they disagree at every bit of seven. Any set bit of seven separates them, and the lowest one is the cheapest to take.

## What the counters say

The fold reads every value, so its steps are the length of the array. The bit it reports is the lowest set bit of the combined value, and the two values are the answers sorted, so a test can compare them directly.

## Where it goes wrong

- Reporting the combined value as the answer.
- Choosing a bit that is set in only one of the two singles and not checking that it is set in the combined value at all.
- Assuming the combined value is the larger single.

![Diagram: fold to seven, then take its lowest bit](../diagrams/pr-xor.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One two three two one four] --> B[XOR everything]
  B --> C[Three XOR four is seven]
  C --> D[Lowest set bit is one]
```

</details>
