# Stack space follows the longest active chain

## Central idea

A recursive call keeps its frame live until its children return. Space depends on the longest chain of unfinished calls, not the total number of calls made over time.

## Why it works

The linear recursive sum calls the next suffix before adding its current element. At the deepest point, every earlier suffix is still waiting for its returned sum.

## Recognition clues

A recursive method looks short or has only constant local variables, yet its input can create a long dependency chain.

## Preconditions

Count each frame and any per-frame allocations. Java does not guarantee tail-call elimination, and this particular sum is not tail-recursive anyway.

## Typical problem types

Recursive array processing, tree traversals, DFS and comparing a recursive reduction with an iterative accumulator.

## Template implementation

```java
  private static long suffixSum(int[] values, int index) {
    if (index == values.length) return 0;
    return values[index] + suffixSum(values, index + 1);
  }
```

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/RecurrencePatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

For [4,7,9], calls wait at indices 0,1,2,3. Index 3 returns zero; indices 2,1,0 then return 9,16,20. Four frames can coexist.

## Step-by-step dry run

Push a frame for index 0, then 1, then 2, then the base case 3. Unwind in reverse order. The completed base frame is no longer live when the outermost result returns.

## Pattern-specific diagram

![Diagram: recursion stack analysis](diagrams/recursion-stack-analysis.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["index 0 waits for suffix 1"] --> B["index 1 waits for suffix 2"]
 B --> C["index 2 waits for suffix 3"]
 C --> D["index 3 returns zero"]
 D --> E["unwind 9,16,20; peak 4 frames"]
```

</details>

[Editable source](diagrams/recursion-stack-analysis.mmd).

## Complexity

Theta(n) time and O(n) auxiliary stack for growing n, despite constant local fields per frame. A balanced index-range sum uses O(log n) stack; an iterative sum needs O(1) local state.

## Common variants

A factorial-output backtracker can have only O(n) stack. A balanced recursion tree can have O(n) total calls but logarithmic peak depth.

## Common mistakes

Calling this O(1) space because it allocates no explicit array, assuming Java removes recursive frames, or using stack-overflow experiments to infer a portable maximum n.

## Failure conditions

Large inputs may throw StackOverflowError before the heap is exhausted. The exact safe depth depends on the JVM, method frame and stack configuration.

## Alternative patterns

Prefer a loop for a simple linear reduction. Use an explicit stack when traversal control or a deep input makes recursive call depth unsuitable.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/permutations.md).

## Related patterns

[Related reasoning guide](recursion-tree-analysis.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
