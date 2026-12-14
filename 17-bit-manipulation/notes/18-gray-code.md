[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 18. Gray Code

## The problem in one line

The code of a position is the position xored with itself shifted one place down, so each step in the sequence flips exactly one bit and the whole sequence can be written by a formula instead of a table.

## Why it works

Count upward and the numbers change in bursts: three to four flips three bits at once, because the low bits all fall back to zero. Xor-ing a value with its own half cancels the bit that carries and keeps only the boundary, so the difference between two neighbouring codes is a single position. Written out for three bits, the codes are zero, one, three, two, six, seven, five and four, and every neighbour in that list differs from the next in exactly one bit, including the last from the first.

The same formula read backwards recovers the position. A code's bits each say whether that position's bit differs from the bit above it, so folding the code down through every power of two adds those differences back up and returns the position. That is why the two directions are one formula: the code is the difference of neighbouring bits, and the position is its running sum.

## Two directions, one formula

- [Encoding a position](../explanations/gc-encode.md) with an xor against its own half.
- [Decoding a code](../explanations/gc-decode.md) by folding it down through the powers of two.

The [comparison](../comparisons/gc-forms.md) puts them side by side, and the [worked ledger](../worked-examples/gc-ledger.md) walks zero to seven.

## The code

```java
    /** The code of a position: the position xored with itself shifted one place down. */
    public static int encode(int position) {
        require(position);
        return position ^ (position >>> 1);
    }
```

## Where it goes wrong

- Shifting the copy up instead of down, which changes which neighbour each bit meets.
- Xor-ing with a copy shifted by two places, which makes neighbours differ by two bits.
- Decoding with a single fold, which undoes only the first shift.
- Building the sequence by adding one each time, which is the counting order the code exists to avoid.

![Diagram: eight codes, one bit apart](../diagrams/18-gray-code.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Three bits] --> B[Eight codes]
  B --> C[Each step flips one bit]
  C --> D[Encode: a position xor its half]
  D --> E[Decode: fold the code down]
  E --> F[The round trip returns the position]
```

</details>
