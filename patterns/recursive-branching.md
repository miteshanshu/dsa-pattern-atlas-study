# Count the whole branching tree

## Central idea

One recursive level is only a path through the computation. Count all child calls when a state branches into several smaller states.

## Why it works

The include-or-skip generator makes two calls at each non-leaf index. Level k contains 2^k states. Summing levels 0 through n gives 2^(n+1)-1 calls before charging the cost of output snapshots.

## Recognition clues

A recursive function makes more than one recursive call, or an explanation reports linear time merely because recursion depth is linear.

## Preconditions

State which branches actually execute. If pruning or memoisation avoids calls, analyse the resulting state graph rather than assuming a complete binary tree.

## Typical problem types

Subset generation, brute-force decision trees and understanding why a naive recurrence can become exponential.

## Template implementation

```java
  private static void chooseSubset(
      int[] values, int index, List<Integer> path, List<List<Integer>> result) {
    if (index == values.length) {
      result.add(new ArrayList<>(path));
      return;
    }
    chooseSubset(values, index + 1, path, result);
    path.add(values[index]);
    chooseSubset(values, index + 1, path, result);
    path.remove(path.size() - 1);
  }
```

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/EnumerationPatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

With two values there are one root call, two calls at index 1 and four leaf calls at index 2. That is seven calls, even though the maximum active path contains only three frames.

## Step-by-step dry run

Follow the leftmost path to a leaf, return to its parent, explore the sibling, and only then return upward. Calls already finished do not remain on the Java stack.

## Pattern-specific diagram

![Diagram: recursive branching](diagrams/recursive-branching.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["level 0: 1 call"] --> B["level 1: 2 calls"]
 B --> C["level 2: 4 calls"]
 C --> D["total calls 1+2+4 = 7"]
 A --> E["only 3 frames on one active path"]
```

</details>

[Editable source](diagrams/recursive-branching.mmd).

## Complexity

Constant-work nodes give Theta(2^n) tree traversal for this recurrence. The actual materialising subset method additionally copies outputs and takes Theta(n*2^n). Peak auxiliary stack depth is O(n), not the number of nodes.

## Common variants

A single half-size child gives logarithmic depth and work when local work is constant. Two half-size children give a different recurrence from two children of size n-1.

## Common mistakes

Multiplying depth by a guessed branching factor once, using total calls as stack space, or applying the balanced Master Theorem to T(n)=2T(n-1)+O(1).

## Failure conditions

The full-tree count is not exact for value-dependent pruning. Also, repeated identical states suggest memoisation, which changes the accounting from paths to distinct states and transitions.

## Alternative patterns

Draw a recursion tree first. Use memoisation for repeated subproblems, and use a recurrence theorem only after matching its hypotheses.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/subsets.md).

## Related patterns

[Related reasoning guide](recurrence-relations.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
