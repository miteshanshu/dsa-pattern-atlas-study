# Filling from the right

## The idea

The feasibility reading decides one letter at a time from the left and asks, for each, whether the rest can still reach the sum. The right-to-left reading decides the same string without asking anything.

Start with every letter at a, which is the smallest string of the right length and gives the smallest possible sum, n. The value left over is k minus n. Hand it out from the right end, twenty-five at a time, because a letter can be raised from a to z by at most twenty-five. When the leftover runs out, the letters to the left are still a, which is exactly the property that makes the string smallest.

## Why the two agree

Both readings leave the longest possible run of a's at the front. The feasibility reading does it by preferring a whenever a is still feasible, and a is feasible whenever the remaining positions can absorb the whole leftover, which is the case until the leftover exceeds twenty-five per remaining position. The right-to-left reading does it by construction: it starts with all a's and only raises letters from the end.

The leftover is then absorbed in the same way in both. The feasibility reading raises the next letter by the smallest amount that still lets the rest absorb what is left, and the right-to-left reading fills the last positions to the maximum first. The two produce the same letters in the same order, which the row's tests confirm on two hundred random cases.

## What the right-to-left reading buys

It is simpler and faster: one pass, no inner search over letters, and the same answer. It is also the reading that makes the structure obvious, which is why the lesson is easier to explain with it: n a's, then the leftover spread over the tail.

What it does not do is generalise as easily. If the condition were a bound on adjacent letters rather than a sum, the tail could not absorb the leftover independently, and the feasibility test would be back. That is why the row teaches the feasibility rule as the technique and keeps the right-to-left reading as the second view of the same answer.

## A worked case

Length 4 with value 40. All a's are worth 4, so 36 is left over. The last position takes 25, leaving 11, which the third position takes, leaving nothing. The string is aalz, and the feasibility reading reaches the same letters: at the first position a leaves 39 for three positions, whose maximum is 78, so a is allowed; at the second a leaves 38 for two positions, whose maximum is 52, so a is allowed; at the third the smallest allowed letter is l, because a would leave 37 for one position whose maximum is 26.

![Diagram: filling from the right](../diagrams/lxc-right-to-left.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Start with every letter at a] --> B[Count the value left over]
    B --> C[Raise the last letter by up to twenty five]
    C --> D[Carry the leftover one position left]
    D --> E[The front stays at a]
```

</details>
