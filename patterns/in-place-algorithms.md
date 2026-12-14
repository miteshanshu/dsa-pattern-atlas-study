# In-place work changes the caller-owned storage

## Central idea

Reuse the input array instead of allocating another full array. This changes the mutation contract, so memory savings alone do not make it an interchangeable replacement.

## Why it works

Swap the first and last remaining items. Those positions are then correct forever, and the unprocessed interval shrinks from both ends until at most one middle item remains.

## Recognition clues

The caller permits mutation and the result can be arranged through a small amount of saved state.

## Preconditions

This method reverses a nonnull int array in place, has no recursive calls and makes no input-sized allocation. Other references to the same array observe the changes.

## Typical problem types

Reversal, partitioning and constant-workspace heap sorting. Each requires its own invariant; in-place does not by itself establish correctness or stability.

## Template implementation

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

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/SpacePatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

For [2,4,6,8,10], swap indices 0 and 4, then 1 and 3. Index 2 already occupies the middle and needs no swap.

## Step-by-step dry run

The states are [10,4,6,8,2] with left=1,right=3, then [10,8,6,4,2] with left=2,right=2. Stop before swapping the middle item with itself.

## Pattern-specific diagram

![Diagram: in place algorithms](diagrams/in-place-algorithms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2,4,6,8,10; left 0 right 4"] --> B["10,4,6,8,2; left 1 right 3"]
 B --> C["10,8,6,4,2; left 2 right 2"]
 C --> D["remaining interval has one cell;<br/>stop"]
```

</details>

[Editable source](diagrams/in-place-algorithms.mmd).

## Complexity

floor(n/2) swaps give Theta(n) time for growing n and O(1) auxiliary workspace. No separate output array is produced. A caller that clones first restores O(n) extra allocation for the complete workflow.

## Common variants

A recursive in-place-looking method may still use a growing call stack. A stable transformation may require more work or storage than a simple swap-based approach.

## Common mistakes

Overwriting one endpoint before saving it, continuing after pointers meet, or excluding a caller-side clone when advertising the full operation as constant-space.

## Failure conditions

Aliased callers may need the original order. Read-only inputs or shared data without a mutation agreement do not fit this method.

## Alternative patterns

Use reversedCopy to preserve input. Use a view only when the surrounding API supports its indexing and lifetime rules explicitly.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/sort-an-array.md).

## Related patterns

[Related reasoning guide](auxiliary-space-analysis.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
