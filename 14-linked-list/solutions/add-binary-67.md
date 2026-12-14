[Linked List](../README.md) | [Repository root](../../README.md)

# 67 Add Binary

## What the problem asks

Two strings hold two binary numbers, most significant digit first, with no leading zeros except the number zero itself. The task is their sum as a binary string. Each string holds between one and ten thousand characters, so the numbers are far past what a machine word holds. The official statement is at https://leetcode.com/problems/add-binary/ and the method name addBinary is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The columns are added from the right ends, because that is where the least significant bits are. Two indexes, one per string, walk left together.

</details>

<details>
<summary>Hint two</summary>

The carry is base two here: the digit written is the sum modulo two, and the carry is the sum divided by two. A sum of three writes one and carries one.

</details>

<details>
<summary>Hint three</summary>

A string is cheap to grow at the end and expensive at the front, so append each digit as it is computed and reverse once at the end.

</details>

## The solution

Two indexes start at the last characters. The loop continues while either index is in range or a carry is in hand, which is the row's own condition. Each turn adds the two bits that exist and the carry, appends the remainder to a builder, and keeps the quotient as the next carry. The builder is reversed at the end because the digits were produced least significant first.

The method never converts the strings to numbers, which is the point: ten thousand bits is not a number any machine holds.

![Diagram: Reading from the right ends, appending, reversing](../diagrams/at-solution-67.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read from the right ends"]
 A --> B["Add two bits and carry"]
 B --> C["Append the bit"]
 C --> D["Reverse at the end"]
```

</details>

## Cost

One pass over the longer string, and the builder holds the answer. Time is linear in the longer length and the extra space is the answer itself, which the return type requires anyway.

## What it teaches the row

The row adds chains in base ten and this problem adds strings in base two, and the difference is one constant. The carry rule is written once, as quotient and remainder, and the base is the only thing that changes. That is why the technique is worth a shared guide rather than a chapter of special cases.
