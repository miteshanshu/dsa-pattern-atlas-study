# Linear Complexity O(n)

## Central idea

Linear work grows in proportion to the amount of input consumed. A single-pass traversal is useful when each value can be processed from a small summary of what came before it.

## Why this concept exists

Many tasks do not need pair comparisons, sorting or retained copies of every intermediate state. The main question is whether the required answer can be updated correctly as each next item arrives.

## Prerequisites

Use array indices, loops, method contracts and fixed-width arithmetic from [programming fundamentals](../../01-programming-fundamentals/README.md). For recursive examples, trace one call and its returned value before counting the whole call tree.

## Core explanation

### Single-Pass Traversal

For occurrence counting, the invariant is simple. Before the next value is read, matches equals the number of target values in the processed prefix. A matching value increments it; a nonmatch leaves it unchanged. After the full traversal, the processed prefix is the entire array.

There are n visits and constant fixed-width work per visit. This proves Theta(n) time for nonempty growing inputs. A loop by itself does not prove linearity: its body might scan another collection or construct increasingly large strings.

The same idea can maintain a running sum, a minimum or a small fixed set of statistics. It cannot answer every question from constant state. Returning every prefix sum requires n output values, and retaining an arbitrary frequency map may require input-sized workspace.

For this method, the original array is read only. The accumulated count never exceeds the array length and therefore fits int. A sum of int values, unlike a count, can need a long accumulator.

## Visual explanation

![Diagram: 07 linear complexity o n](../diagrams/07-linear-complexity-o-n.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["prefix count starts at 0"] --> B["read 2: count 1"]
 B --> C["read 5: count stays 1"]
 C --> D["read 2 then 2: count 3"]
 D --> E["all four values consumed once"]
```

</details>

[Editable source](../diagrams/07-linear-complexity-o-n.mmd).

## Brute-force and improved approaches

A wasteful baseline could rescan the prefix after every new element, repeating work for a total of 1+2+...+n visits. Maintaining a proven summary removes that repetition. There is no need to sort the array just to count one target.

## Step-by-step working

For [2,5,2,2] with target 2, the prefix counts are 1,1,2,3. Each update depends only on the previous count and current value, so the earlier prefix does not need to be read again.

## Java implementation

```java
  public static int countMatches(int[] values, int target) {
    Objects.requireNonNull(values, "values");
    int matches = 0;
    for (int value : values) if (value == target) matches++;
    return matches;
  }
```

Use the [complete compiled class](../src/main/java/atlas/complexity/BoundPatterns.java), including imports and helpers. Run `mvn -pl 02-time-and-space-complexity -am test` from the repository root. This excerpt is not an independent standalone class.

## Detailed dry run

| processed prefix | count of 2 | next action |
|---|---|---|
| empty | 0 | read index 0 |
| [2] | 1 | read 5; keep count |
| [2, 5] | 1 | read 2; increment |
| [2, 5, 2, 2] | 3 | return |

## Complexity analysis

Theta(n) runtime for growing n and O(1) auxiliary storage. If all prefix answers are returned, include Theta(n) output storage separately. A constant-cost array read repeated n times is not a constant-time algorithm.

## Problem-solving patterns

### Single-Pass Traversal

Single-Pass Traversal works when an invariant describes a sufficient prefix summary. The linked traversal guide supplies a tested related template; this note specialises the reasoning to an exact count. [Detailed guide](../../patterns/linear-traversal.md).

## Edge cases

The empty count is zero. All values may match, none may match, and negative values do not alter equality handling. A null reference is rejected explicitly.

## Common mistakes

Do not reset the accumulator inside the loop. Do not confuse one visible outer loop with linear work if helpers rescan the input. Select an accumulator type from the possible result range.

## Practice problems

### Easy

- [Running Sum of 1d Array](https://leetcode.com/problems/running-sum-of-1d-array/). Use the [increasing hints and original solution](../../problem-sets/running-sum.md) to connect this note's reasoning to a concrete input/output contract.

## Revision notes

Find a sufficient processed-prefix summary. Prove its update rule. Count all work performed for each item, including helpers and output.

## Interview questions

What invariant does the count maintain? Why might a sum need long even when a count fits int? When does returning a running result need linear storage?

## Related concepts

[Logarithmic Complexity O(log n)](06-logarithmic-complexity-o-log-n.md) | [Linearithmic Complexity O(n log n)](08-linearithmic-complexity-o-n-log-n.md)

[Topic index](../README.md) | [Repository root](../../README.md)
