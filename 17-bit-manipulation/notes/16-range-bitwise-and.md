[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 16. Range Bitwise AND

## The problem in one line

The AND of every number from left to right is the part of their bits that never changes across the range, which is the binary prefix the two ends still share once they are shifted together.

## Why it works

A bit that changes anywhere in the range is cleared by the AND, because the AND keeps a bit only when every number has it. Shifting both ends right until they are equal strips exactly the bits that differ, and what is left is the shared high prefix. Shifting that back by the same count restores its place, and the result is the AND of the whole range.

The route never visits the numbers in between, so it costs the number of bits rather than the length of the range, which is what makes it usable on a range that spans a billion values.

## Two routes to the same answer

- [Shifting both ends together](../explanations/cp-shift.md) until they agree.
- [Masking the bits that differ](../explanations/cp-mask.md) with the XOR of the two ends.

The [comparison](../comparisons/cp-forms.md) puts them side by side, and the [worked ledger](../worked-examples/cp-ledger.md) walks five to seven.

## The code

```java
    /** Shifts both ends right until they are equal, then shifts back: the shared high bits are the answer. */
    public static PrefStats andRange(int left, int right) {
        require(left, right);
        int steps = 0;
        int a = left;
        int b = right;
        while (a != b) {
            a >>>= 1;
            b >>>= 1;
            steps++;
        }
        return new PrefStats(steps, a, a << steps);
    }
```

## Where it goes wrong

- Shifting only one end, which compares a number with itself.
- Forgetting to shift back, which answers the prefix instead of the AND.
- Counting the shifts from the wrong bit, so the restored value is off by a power of two.
- Looping over the range instead, which is correct and far too slow.

![Diagram: shift both ends, shift back](../diagrams/16-range-bitwise-and.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Two ends of a range] --> B[Shift both right until equal]
  B --> C[The shared high bits]
  C --> D[Shift back by the same count]
  D --> E[The AND of the range]
```

</details>
