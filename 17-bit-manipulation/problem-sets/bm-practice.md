[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: Differences and a Complement

## What the two problems ask

- 461, Hamming Distance, gives two numbers and asks how many bit positions differ between them.
- 476, Number Complement, gives a number and asks for the value with every bit of its own binary form flipped, with no leading zero counted.

Both are answered by one of the four operations this row teaches, and neither needs a loop over thirty positions to be written well.

## Why they belong to this row

- In 461 the differing positions are exactly the ones where XOR answers one, so the problem is a XOR followed by a count of the ones.
- In 476 the number's own width is the mask, so the problem is a complement inside that width and nothing else.
- Neither needs a table of pairs, and both are the row's two ideas used once each.

## How to approach 461

- XOR the two numbers, which leaves a one in every position that differed.
- Count the ones in that value by clearing the lowest one at a time.
- Answer the count, and refuse a negative number.

## How to approach 476

- Find the number's width by shifting it right until nothing is left.
- Take the complement inside a mask of that width.
- Answer the complement, and answer one for a number of no bits, which is zero.

## What the tests check

- Both official examples of 461, which answer 2 and 1.
- Equal numbers, which answer 0, a zero against a one, which answers 1, and the widest pair this chapter allows, which answers 30.
- A negative number on either side, refused.
- The agreement of 461 with a position by position count on five hundred random pairs.
- Both official examples of 476, which answer 2 and 0.
- A single high bit, which answers 1, an all-ones number, which answers 0, and zero, which answers 1.
- A negative number, refused.
- The agreement of 476 with a bit by bit complement on five hundred random numbers.

## What to say about the cost

- 461 costs one XOR and one step per set bit, so it is as cheap as the number of differences.
- 476 costs one pass over the number's own width, which is at most thirty steps.
- Neither keeps a table, and neither reads a bit more than once.

![Diagram: 461 counts differences, 476 flips its own bits](../diagrams/bm-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["461 counts the differences"]
 A --> B["476 flips its own bits"]
 B --> C["Both read one xor"]
```

</details>
