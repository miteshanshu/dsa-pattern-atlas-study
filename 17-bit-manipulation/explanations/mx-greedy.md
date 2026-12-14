[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# The bitwise greedy

## The idea

The answer is built one bit at a time from the top. At each bit, the algorithm assumes the answer can gain a one and asks whether two values' prefixes XOR to the prefix that would give it. If they do, the bit is one; if not, it stays zero.

## The lesson

- The prefixes of the six values, shifted down to the current bit, are put in a set.
- For each prefix p, the wanted partner is p XOR wanted, and the set is asked whether it holds it.
- Both partners being present means a pair exists whose XOR has the prefix the algorithm assumed.

## What it costs

- Thirty-one passes over the values, one per bit.
- A set of prefixes per pass.
- Linear in the values times the width, with no tree and no pointers.

## Where it goes wrong

- Assuming the bit is one without checking that a pair exists.
- Shifting by the wrong amount, which compares prefixes of different lengths.
- Forgetting that a prefix may pair with itself, which is only valid when the XOR of the prefix with itself is the wanted one.

![Diagram: assume the bit, then check](../diagrams/mx-greedy.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Prefixes of every value] --> B[Assume the next bit can be one]
  B --> C[Two prefixes that differ there]
  C --> D[Keep the one that differs]
  D --> E[Move to the next bit]
```

</details>
