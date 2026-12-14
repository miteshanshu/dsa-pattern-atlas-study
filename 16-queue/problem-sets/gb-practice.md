[Queue](../README.md) | [Repository root](../../README.md)

# Practice: Generate Instead of Search

## What the two problems ask

- 752, Open the Lock, gives four wheels that start at `0000`, a list of dead ends and a target code, and asks for the fewest single-wheel turns to reach the target.
- 338, Counting Bits, asks for the number of ones in the binary form of every number from zero to `n`.

Neither is a queue problem on its face, and both are generation problems: one generates the states one turn away, and the other generates each count from a smaller count.

## Why they belong to this row

- In 752 the children of a state are its four wheels turned up or down, which is exactly the append-the-children step of the row.
- In 338 the answer for a number is built from the answer for half of it, which is the same idea one level down.
- Both need a record of what has already been produced, a set of seen codes in one and an array in the other.

## How to approach 752

- Start the line with `0000` and a set holding `0000`, and return at once if the start or the target is a dead end.
- Process the line one level at a time, counting a turn for each level.
- For each state, turn each of the four wheels one step up and one step down, wrapping at nine, and add the new code when it is neither blocked nor seen.
- The first level that contains the target is the answer, and an empty line means it cannot be reached.

## How to approach 338

- Write the count for zero, which is zero.
- For each number upward, take half of it and add its own last bit.
- One pass upward fills the whole array, because half of a number is always smaller.

## What the tests check

- All official examples of both problems, including the blocked start and the target that is already open.
- Forty random dead-end sets against a slow level-by-level walk written separately.
- The counts up to a thousand against the built-in bit count.

## What to say about the cost

- 752 walks at most ten thousand states, so linear in the number of codes.
- 338 is one pass over the numbers, so linear in `n`.
- Neither needs a comparison or a sort, because both produce their values in order.


![Diagram: two problems, one habit](../diagrams/gb-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["752 walks lock states by turns"]
 A --> B["338 builds counts from halves"]
 B --> C["Both generate instead of search"]
```

</details>
