[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: Indices With K Set Bits and a Binary Number Halved

## What the two problems ask

- 2859, Sum of Values at Indices With K Set Bits, gives a list of numbers and a count, and asks for the sum of the values whose index has exactly that many set bits.
- 1404, Number of Steps to Reduce a Number in Binary Representation to One, gives a binary number as a string and asks how many steps of halving, with one added whenever the number is odd, reach one.

Both are answered by asking about one position at a time, which is the mask this row builds.

## Why they belong to this row

- In 2859 every index is asked about position by position with a mask of one bit, and the values whose count matches are added.
- In 1404 the low bit decides whether the number is odd, and an odd number is made even by writing its low bit to zero through a carry.
- Neither needs a table of positions, and neither moves a value through a shift.

## How to approach 2859

- Walk the indices from zero to the end of the list.
- Count each index's set bits by asking about each position with a mask.
- Add the value when the count is the one asked for, and refuse a negative count or a missing value.

## How to approach 1404

- Read the number from its low end, keeping a carry.
- An odd position costs two steps, because the number is made even and then halved.
- A zero position costs one step, because the number is only halved.
- Answer the steps, plus one more when a carry is left over.

## What the tests check

- Both official examples of 2859, which answer 13 and 1.
- An empty list, a count of zero, and a count past every index.
- A missing list, a negative count and a missing value, all refused.
- The agreement of 2859 with a written-out count of each index's ones on five hundred random lists.
- All three official examples of 1404, which answer 6, 1 and 0.
- Two ones, one followed by zeros, three ones, and one followed by three zeros.
- An empty string, a missing string and a string that is not binary, all refused.
- The agreement of 1404 with a simulated string on five hundred random numbers.

## What to say about the cost

- 2859 costs one pass over the list and thirty-one questions per index, which is constant per index.
- 1404 costs one pass over the string's characters, so at most five hundred steps for the contract's longest number.
- Neither keeps a table, and neither builds a second number.

![Diagram: an index's ones, a number halved](../diagrams/st-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["An index and its ones"]
 A --> B["A mask per position"]
 B --> C["A binary number halved"]
 C --> D["Both ask about bits"]
```

</details>
