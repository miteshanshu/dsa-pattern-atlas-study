# Count live workspace separately from required output

## Central idea

List which storage is input, output and temporary workspace. Then count what is simultaneously live rather than every allocation ever made.

## Why it works

reversedCopy reads the original array and allocates one independent output array. Indices and a reference are constant-size working state, but the returned array still needs n cells.

## Recognition clues

Two solutions have the same runtime but different buffers, mutation rules or recursion stacks. A claimed O(1) space bound needs its accounting convention stated.

## Preconditions

Here auxiliary space excludes caller-owned input and the required output. A different convention may include output, so report both totals explicitly.

## Typical problem types

Copied transformations, merge buffers, result-generating searches and comparing in-place operations with preserved-input versions.

## Template implementation

```java
  public static int[] reversedCopy(int[] values) {
    Objects.requireNonNull(values, "values");
    int[] result = new int[values.length];
    for (int i = 0; i < values.length; i++) result[values.length - 1 - i] = values[i];
    return result;
  }
```

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/SpacePatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

For [4,7,9], allocate a separate length-three array and fill positions 2,1,0 with 4,7,9. The original stays unchanged and the caller receives [9,7,4].

## Step-by-step dry run

At i=0 write result[2]=4. At i=1 write result[1]=7. At i=2 write result[0]=9. Only the loop index changes; the output array remains live after return.

## Pattern-specific diagram

![Diagram: auxiliary space analysis](diagrams/auxiliary-space-analysis.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["input 4,7,9 remains live"] --> B["allocate output of length 3"]
 B --> C["write 4 at 2; 7 at 1; 9 at 0"]
 C --> D["output 9,7,4; constant local<br/>state"]
```

</details>

[Editable source](diagrams/auxiliary-space-analysis.mmd).

## Complexity

Theta(n) time for n>=1. O(1) auxiliary workspace excluding required output, Theta(n) output storage, and Theta(n) total extra allocation including output. Empty input still returns a distinct empty array object.

## Common variants

A temporary buffer not returned to the caller is auxiliary space. A merge-sort result copy and its additional merge buffer must be distinguished even though both have linear size.

## Common mistakes

Saying O(1) memory without mentioning output, counting a full recursion tree as live stack space, or forgetting temporary arrays used inside helpers.

## Failure conditions

If input preservation is required, an in-place routine on the original is not a valid substitute. If all outputs are materialised, no small stack can erase their storage cost.

## Alternative patterns

Use in-place reversal when mutation is allowed. Stream results when the contract permits consumption without retaining every item.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/subsets.md).

## Related patterns

[Related reasoning guide](in-place-algorithms.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
