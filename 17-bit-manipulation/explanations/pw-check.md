[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Asking the machine, and the and that answers the check

## What the check does

`n & (n - 1)` is one instruction's worth of work. For a power of two it answers zero, because the subtraction borrows through every zero below the single one. For any other positive value it leaves the higher ones alone, so the answer is not zero.

## Reading sixteen

- Sixteen is `10000`.
- Fifteen is `01111`.
- The and of the two is `00000`.
- Zero means the value had exactly one one, so it is a power of two.

## Asking the machine

`Integer.bitCount` answers the number of ones in one instruction on every machine this code runs on. That is how code that ships counts, and the loop is how the count is learned. Both answer one for sixteen, and the counters say which one spent steps.

## Where it goes wrong

- Forgetting the positive guard, which lets zero through.
- Assuming the built-in count takes the same time as the loop on every machine.
- Reporting steps for a call that has no loop.

![Diagram: sixteen, fifteen, and the and](../diagrams/pw-check.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sixteen 10000] --> B[Fifteen 01111]
  A --> C[And the two]
  B --> C
  C --> D[Zero, so a power]
```

</details>
