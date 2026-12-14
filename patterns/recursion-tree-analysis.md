# Sum work across levels, not only down one path

## Central idea

Draw how calls spread across levels and sum their local work. Keep a second count for the maximum active path, because runtime and stack space measure different things.

## Why it works

A balanced sum splits the values into disjoint ranges and combines two returned sums with one addition. There are n leaf values and n-1 internal additions for nonempty input.

## Recognition clues

A recurrence has a clear branching shape, especially when comparing constant combine work with a linear merge stage.

## Preconditions

Local work must be labelled at the correct scale. Splitting by indices is constant-time; copying each subarray would add work and storage not present in this implementation.

## Typical problem types

Balanced reductions, merge-sort analysis and explaining why two algorithms with the same recursion depth can have different runtimes.

## Template implementation

```java
  private static long sumRange(int[] values, int from, int to) {
    if (from == to) return 0;
    if (to - from == 1) return values[from];
    int middle = from + (to - from) / 2;
    return sumRange(values, from, middle) + sumRange(values, middle, to);
  }
```

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/RecurrencePatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

For eight values, the call counts by level are 1,2,4,8. Constant work per call totals 15 calls. Merge sorting has the same balanced shape but performs Theta(8) combining work at each non-leaf level.

## Step-by-step dry run

The root asks for sum[0,8). Its children handle [0,4) and [4,8), then four length-two ranges and eight singletons. Returned sums combine only after their two children finish.

## Pattern-specific diagram

![Diagram: recursion tree analysis](diagrams/recursion-tree-analysis.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1 range of length 8"] --> B["2 ranges of length 4"]
 B --> C["4 ranges of length 2"]
 C --> D["8 singleton ranges"]
 D --> E["constant combine work: total<br/>proportional to 15 calls"]
```

</details>

[Editable source](diagrams/recursion-tree-analysis.mmd).

## Complexity

For divideSum, T(n)=2T(n/2)+Theta(1) gives Theta(n) time for nonempty growing n and O(log n) active stack. Merge sort adds Theta(n) per level and takes Theta(n log n). Array storage is input, not an extra recursive copy here.

## Common variants

Uneven trees require level-specific counts or another proof. A recursive walk over a skewed tree can have linear depth even though a balanced array split is logarithmic.

## Common mistakes

Multiplying n by the number of levels for a constant-combine sum, adding total calls as simultaneously live frames, or forgetting leaf work.

## Failure conditions

A picture of the first few levels is not a proof for arbitrary input. State the pattern and sum it; rounding and base cases must still terminate correctly.

## Alternative patterns

Use substitution to verify a guessed bound. Use the Master Theorem for its supported recurrence family, not as a replacement for identifying local work.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/sort-an-array.md).

## Related patterns

[Related reasoning guide](auxiliary-space-analysis.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
