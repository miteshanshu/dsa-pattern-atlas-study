# Arrays & Basic Collections

Arrays give positions a stable meaning. Collections give different access and update contracts. A pattern choice must match the structure's actual operations.

## Why this concept exists

Index-based access is useful when a position is known. Iteration is useful when every element must contribute. Element updates require an ownership decision, especially when the caller still needs the original values.

## Prerequisites

Understand zero-based indexing, loops and copied reference values.

## Mapped techniques and recognition

### Index-Based Access

An array access at i retrieves one position in constant time after checking 0 <= i < length. The same complexity claim is not automatically true for an arbitrary List implementation. Linked-list positional access may require traversal. See the [index-based access guide](../../patterns/linear-traversal.md).

### Iteration

Use enhanced for when only the values matter, as in sum. Use an index loop when the position or neighbour relationship matters. Assigning to the enhanced-for local variable does not replace an int array element. See the [iteration guide](../../patterns/linear-traversal.md).

### Element Updates

Choose mutation or a new result deliberately. `incremented` fills a new array and leaves the input unchanged. If an increment overflows partway through, the caller's array is still intact because no input elements were changed. See the [element updates guide](../../patterns/linear-traversal.md).

## Visual explanation

![Diagram: 08 arrays and basic collections](../diagrams/08-arrays-and-basic-collections.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["input [1, 2]; output [0, 0]"] --> B["i = 0: output[0] = 2"]
 B --> C["output [2, 0]; input [1, 2]"]
 C --> D["i = 1: output[1] = 3"]
 D --> E["return [2, 3]; input unchanged"]
```

</details>

[Editable diagram](../diagrams/08-arrays-and-basic-collections.mmd).

## Step-by-step dry run

Input `[1, 2]` starts with an output array `[0, 0]`. Index 0 computes 2 and stores it in output[0], yielding `[2, 0]`. Index 1 computes 3, yielding `[2, 3]`. The input remains `[1, 2]` throughout.

## Baseline, optimisation and alternatives

An in-place increment avoids a second array but changes caller-owned state and may leave a partial update if a later element overflows. A two-pass in-place method could validate all increments first, then update, using more traversal but no output array. Returning a fresh result makes the current failure and ownership policy simpler.

## Why it works

After processing i elements, the result's first i positions contain exactly input[j] + 1, with checked arithmetic, and no input position has changed. The next assignment preserves this invariant. At length, the whole output satisfies the contract.

## Java implementation

Use `sum` and `incremented` in [TraversalPatterns.java](../src/main/java/atlas/basics/TraversalPatterns.java). Null inputs are rejected. Arrays of length zero produce a zero sum or a fresh empty output.

Build and test from the repository root with `mvn -pl 01-programming-fundamentals test`. The classes are independent of the notes; JUnit examples provide executable input and expected output.

## Complexity

An array lookup is O(1). Processing all n entries is O(n). Sum retains O(1) auxiliary state. Incremented returns O(n) output storage and uses O(1) additional loop state. Stating only the loop state would hide the allocated result.

## Edge cases

Check empty input, one element, negative values, repeated values and Integer.MAX_VALUE. Check that the original input is unchanged after both a successful call and an overflow failure.

## Common mistakes and failure conditions

Do not assume every collection has array-like indexing. Do not remove elements from a collection during a for-each traversal unless that traversal's contract permits the operation. Do not describe a reference copy as a deep copy.

## Practice

[Running Sum of 1d Array](../../problem-sets/running-sum.md) contrasts a returned array with an in-place update. [Two Sum](../../problem-sets/two-sum.md) shows why original positions can matter.

Each linked problem has increasing hints and a separate original solution explanation. The topic README groups the verified references by difficulty.

## Revision notes

Choose indexed or value iteration from the needed operation. State mutation and output allocation explicitly. A fresh output can preserve input on failure.

## Interview questions

1. How does the failure contract differ between a fresh result and in-place updates?
2. When is an index loop clearer than enhanced for?

## Related concepts

[Input & Output](07-input-and-output.md) | [Nested Loops](09-nested-loops.md)

[Parent topic](../README.md) | [Repository root](../../README.md)
