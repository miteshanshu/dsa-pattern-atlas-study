# Two-pointer recursion and a loop

[Recursion](../README.md) | [Repository root](../../README.md)

## Three shapes for the same reversal

- Two-pointer recursion: swap the ends and call on the range between them.
- A loop with two indices: the same swap and the same moves, written as `while (left < right)`.
- A loop that copies from the last cell to the first into a new array.

All three return the same array. The tests compare the recursion with the copying loop for every length from 0 to 300 and for the largest length the class accepts.

## Where each shape wins

The loop with two indices wins for reversal itself. It has the same steps, it needs no stack, and it has no length limit. The copying loop is the plainest and is the oracle in the tests. The recursion is the form to learn here, because a call with two indices carries over to problems where each step needs a decision, such as comparing the two ends of a text in the next lesson.

For problem 832 a double loop over the cells is as short as the recursion. For problem 1190 a stack of partial strings gives the same answer in one pass, and the oracle class uses it. For problem 546 the recursion with a table is the natural form, and the loop form needs the three-index table filled by the length of the range.

## The stack cost

The recursion has `n / 2 + 1` calls waiting at its deepest. A loop has none. In Java a chain of tens of thousands of calls overflows the stack, so a long array needs a loop.

![Diagram: the three shapes](../diagrams/reverse-array-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Recursion: swap ends, call inside"] --> B
 B["Loop: the same swap and moves"] --> C
 C["Copy loop: read last to first"] --> D
 D["All three give the same array"] --> E
 E["Only the stack differs"]
```

</details>

## Measured against the tests

The module tests compare the recursion with the copying loop, check that reversing twice gives back the input, and check the exact swaps. The problem tests compare each class with a different method: a cell-by-cell copy for 832, a stack of strings for 1190, and an exhaustive search for 546. No timing is claimed.
