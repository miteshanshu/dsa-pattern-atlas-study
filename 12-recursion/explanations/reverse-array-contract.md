# The contract of the TwoPointerRecursion class and the practice classes

[Recursion](../README.md) | [Repository root](../../README.md)

## What TwoPointerRecursion promises

In `TwoPointerRecursion`, `reversed(values)` returns a new array with the cells in reverse order, for a length from 0 to `2000`. The input array is not changed. It throws an `IllegalArgumentException` for a longer array.

In the same class, `reversedRange(values, from, to)` returns a copy in which only positions `from` to `to` are reversed. It throws an `IllegalArgumentException` unless `0 <= from`, `to < length` and `from <= to + 1`. An empty range, where `to` is `from - 1`, returns an unchanged copy.

Also there, `reversedText(text)` returns the reversed text for a length from 0 to `2000`.

Also there, `swapTrace(length)` returns the swaps in the order they happen, as `swap i j`, and `callCount(length)` returns `length / 2 + 1`. Both reject a length below 0 or above `2000`.

## What the problem classes promise

- In `FlippingImage`, `flipAndInvertImage(image)` flips each row of a square matrix of 0 and 1 and inverts each cell, in place, and returns the same matrix. The size is from 1 to 20 by the official limit.
- In `ReverseParentheses`, `reverseParentheses(s)` returns the text with each bracketed part reversed from the innermost pair outward and no brackets left. The text has lowercase letters and balanced brackets and is at most 2000 characters long by the official limit, so the depth of the calls is at most 1000.
- In `RemoveBoxes`, `removeBoxes(boxes)` returns the largest score, where removing `k` equal boxes in a row scores `k * k`, for 1 to 100 boxes with colors from 1 to 100 by the official limit.

The three standalone classes do not call the module classes. Each carries its own recursion, so each can be pasted into a judge on its own.

![Diagram: the contract](../diagrams/reverse-array-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reject lengths above the limit"] --> B
 B["Copy the input"] --> C
 C["Stop when left >= right"] --> D
 D["Swap the two end cells"] --> E
 E["Call on left + 1 and right - 1"]
```

</details>

## What the classes do not promise

- They do not make a long array safe. A chain of tens of thousands of calls would overflow the stack, so the module class stops at `2000` cells. A first limit of `10000` overflowed the stack in the trace during the harness run, so the limit is `2000`.
- They do not reverse in place. The module methods copy first, because a caller may still need the original.
- The judge classes for 832 reverse in place and return the same matrix, because that is what the problem allows.
- The trace is a list of strings for teaching. It is not a fast way to count swaps.
