# Space Complexity

## Central idea

Space analysis asks what storage is live at the same time. I separate the caller-owned input, required output, temporary workspace and recursive frames before reporting a bound.

## Why this concept exists

Two methods can have the same running time but very different memory or mutation requirements. Calling something in-place can also hide recursive stack growth unless the definition is stated.

## Prerequisites

Use array indices, loops, method contracts and fixed-width arithmetic from [programming fundamentals](../../01-programming-fundamentals/README.md). For recursive examples, trace one call and its returned value before counting the whole call tree.

## Core explanation

### Auxiliary Space

Auxiliary workspace normally excludes the input and, under the convention used here, required output. State that convention. reversedCopy needs n output cells and only constant local working state, so it has O(1) auxiliary workspace excluding output but Theta(n) total extra allocation including it.

### Recursion Stack

A recursive suffix sum keeps n+1 frames live at its deepest point, even though each frame stores only constant state. A balanced range sum has logarithmic active depth. The number of calls made over the whole run is not the number simultaneously live.

### In-place Algorithms

Here the strict in-place convention means O(1) auxiliary workspace while changing the input storage. Reversal uses two indices and a saved value. After swapping the outer remaining values, their positions are final; the unprocessed interval shrinks inward.

Some texts allow logarithmic stack space under a broader in-place label. I avoid that ambiguity by reporting actual stack growth. Cloning an input before calling an in-place method also means the complete caller workflow allocates linear extra storage.

## Visual explanation

![Diagram: 14 space complexity](../diagrams/14-space-complexity.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["same input array; endpoints 0,4"] --> B["swap; endpoints become 1,3"]
 B --> C["swap; endpoints meet at 2"]
 C --> D["stop; one saved value was enough"]
```

</details>

[Editable source](../diagrams/14-space-complexity.mmd).

## Brute-force and improved approaches

Returning a reversed copy preserves the original at the cost of n output cells. Swapping the existing array avoids that allocation only when the caller permits mutation. Neither approach is universally preferable; they satisfy different output and aliasing contracts.

## Step-by-step working

For [2,4,6,8,10], swap 2 and 10, then 4 and 8. The result is [10,8,6,4,2]. The middle 6 stays in place and no second full array is created.

## Java implementation

```java
  public static void reverseInPlace(int[] values) {
    Objects.requireNonNull(values, "values");
    int left = 0, right = values.length - 1;
    while (left < right) {
      int saved = values[left];
      values[left++] = values[right];
      values[right--] = saved;
    }
  }
```

Use the [complete compiled class](../src/main/java/atlas/complexity/SpacePatterns.java), including imports and helpers. Run `mvn -pl 02-time-and-space-complexity -am test` from the repository root. This excerpt is not an independent standalone class.

## Detailed dry run

| left,right | after the swap | next interval |
|---|---|---|
| 0,4 | [10, 4, 6, 8, 2] | 1..3 |
| 1,3 | [10, 8, 6, 4, 2] | 2..2 |
| 2,2 | no swap needed | done |

## Complexity analysis

Reversal performs floor(n/2) swaps, so time is Theta(n) for growing n and auxiliary space is O(1). There is no new result array. A copied reversal has Theta(n) output storage. The list-producing subset method requires exponential output storage regardless of its linear-depth path stack.

## Problem-solving patterns

### Auxiliary Space

Auxiliary Space needs an explicit input/output convention and peak-live-storage accounting. [Detailed guide](../../patterns/auxiliary-space-analysis.md).

### Recursion Stack

Recursion Stack counts unfinished frames on the longest active call chain. [Detailed guide](../../patterns/recursion-stack-analysis.md).

### In-place Algorithms

In-place Algorithms reuse caller-owned storage and therefore need a clear mutation agreement. [Detailed guide](../../patterns/in-place-algorithms.md).

## Edge cases

Empty and singleton arrays need no swaps. Even lengths stop after the endpoints cross; odd lengths stop when they meet. Null is rejected. Every alias to the original array sees the reversed contents.

## Common mistakes

Do not overwrite one endpoint before saving it. Do not ignore recursive frames because no new array appears. Do not advertise a cloned-then-in-place workflow as constant total extra allocation.

## Practice problems

### Medium

- [Subsets](https://leetcode.com/problems/subsets/). Use the [increasing hints and original solution](../../problem-sets/subsets.md) to connect this note's reasoning to a concrete input/output contract.

- [Sort an Array](https://leetcode.com/problems/sort-an-array/). Use the [increasing hints and original solution](../../problem-sets/sort-an-array.md) to connect this note's reasoning to a concrete input/output contract.

## Revision notes

Separate input, output, buffer and stack. Report peak usage and mutation. A small working path does not imply small retained output.

## Interview questions

Which memory convention is used for required output? Why can a method with no new array still use O(n) stack? When is preserving the original worth an extra array?

## Related concepts

[Amortised Complexity](13-amortised-complexity.md) | [Constraint-Based Analysis](15-constraint-based-analysis.md)

[Topic index](../README.md) | [Repository root](../../README.md)
