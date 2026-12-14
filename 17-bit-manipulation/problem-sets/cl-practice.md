[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: Two Singles and One Single

## What the two problems ask

- 260, Single Number III, gives a list where every value appears twice except two, and asks for those two values in any order.
- 137, Single Number II, gives a list where every value appears three times except one, and asks for that one.

Both are answered by asking about one position at a time, which is the mask this row builds.

## Why they belong to this row

- In 260 the two singles are found by XOR-ing everything and then isolating the lowest set bit of what is left, which is one mask and one and against its complement.
- In 137 each position is asked about with a mask, and the counts that are not divisible by three are the bits of the answer.
- Neither needs a table of values, and both keep the value's bits in view.

## How to approach 260

- XOR every value, which cancels the pairs and leaves the two singles XOR-ed together.
- Isolate the lowest set bit of that result, which is a mask that separates the two singles.
- XOR the values again into two groups by that bit, and sort the two answers.

## How to approach 137

- Ask about each of the thirty-two positions with a mask.
- Count how many values have that bit, and keep the bit when the count is not divisible by three.
- Answer the value those bits build, and refuse a missing or empty list.

## What the tests check

- The first official example of 260, which answers 3 and 5, and both of its small ones.
- A missing list, a list of one and a list whose singles are equal, refused.
- The agreement of 260 with a counted answer on five hundred random lists.
- Both official examples of 137, which answer 3 and 99.
- A single value, a negative single, and a list whose triple is zero.
- A missing list and an empty list, refused.
- The agreement of 137 with a counted answer on five hundred random lists.

## What to say about the cost

- 260 costs two passes over the list and no memory beyond two numbers.
- 137 costs thirty-two passes over the list, which is constant per element and constant in memory.
- Neither keeps a map, which is what the constant-space requirement asks for.

![Diagram: two singles, one single](../diagrams/cl-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two singles in a list"]
 A --> B["Xor leaves both"]
 B --> C["A counted answer beside it"]
 C --> D["Both ask about bits"]
```

</details>
