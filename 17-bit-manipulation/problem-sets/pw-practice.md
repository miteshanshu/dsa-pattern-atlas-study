[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: the check and the count

Two problems, both Easy, both free, neither used earlier in this repository.

## 231. Power of Two

[Solution](../solutions/power-of-two-231.md)

Given a value, answer whether it is a power of two. The check is the and with one less, behind a positive guard. The official examples answer true, true and false for one, sixteen and three.

## 338. Counting Bits

[Solution](../solutions/counting-bits-338.md)

Given a length, answer the number of ones in every value from zero up to that length. The count of a value is one more than the count of the same value without its lowest one, which is exactly the clearing step this chapter teaches. The official examples answer `[0,1,1]` and `[0,1,1,2,1,2]`.

## How to work them

- Write the check for 231 first, by hand, on paper: sixteen, fifteen and the and.
- For 338, write the first eight counts by hand and look for the step from one value to the next.
- Then read both solutions and say which form of the check each one uses.

![Diagram: the practice route](../diagrams/pw-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Practice route] --> B[231 Power of Two]
  B --> C[338 Counting Bits]
  C --> D[Both read one count]
```

</details>
