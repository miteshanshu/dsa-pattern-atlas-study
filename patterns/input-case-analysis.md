# Input cases and bounds answer different questions

## Central idea

First choose which inputs are being described. Best case takes the minimum cost, worst case the maximum, and average case an expectation under a stated distribution.

## Why it works

On a nonempty array with a present target, an initial match costs one test and a final match costs n. If the first match is uniformly distributed over n positions, the mean is (1+...+n)/n=(n+1)/2.

## Recognition clues

There is an early return, a pivot chosen from the input, or a claim that typical inputs behave differently from adversarial ones.

## Preconditions

The successful-search distribution here assumes exactly one relevant first-match position, uniformly selected. Duplicates, absent targets or biased positions require a different probability model.

## Typical problem types

Searching, early duplicate detection and distinguishing expected hashing costs from assumptions about the user input distribution.

## Template implementation

```java
  public static ScanResult findFirst(int[] values, int target) {
    Objects.requireNonNull(values, "values");
    for (int i = 0; i < values.length; i++) {
      if (values[i] == target) return new ScanResult(i, i + 1);
    }
    return new ScanResult(-1, values.length);
  }
```

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/BoundPatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

For [5,7,9,11], searching for each present value once gives costs 1,2,3,4 and mean 2.5. Searching for 13 costs four. There is no justified universal average until the chance of absence is specified.

## Step-by-step dry run

If absence has probability q, and successful positions are uniform otherwise, E[C]=q*n+(1-q)*(n+1)/2 for n>=1. This derives an expectation instead of calling half the worst case the average.

## Pattern-specific diagram

![Diagram: input case analysis](diagrams/input-case-analysis.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph Cases["Compare input cases, not sequential steps"]
 B["Best present position<br/>1 test"]
 C["Uniform present positions<br/>mean 2.5 tests"]
 D["Last or absent target<br/>4 tests"]
 B ~~~ C
 C ~~~ D
 end
 D --> E["A different distribution<br/>changes the expectation"]
```

</details>

[Editable source](diagrams/input-case-analysis.mmd).

## Complexity

Best-case time is Theta(1), worst-case Theta(n), and the specified uniform-success average is Theta(n). All three can be described with upper, lower or tight notation. Auxiliary space remains O(1).

## Common variants

Randomised algorithm analysis averages over internal random choices for a fixed input. That is a different probability source from drawing random input arrays.

## Common mistakes

Calling Omega best case, using the arithmetic mean of best and worst without a distribution, or confusing expected hash-table operations with a distribution over search positions.

## Failure conditions

An unstated distribution makes an average-case claim incomplete. An amortised sequence guarantee needs no random input and cannot be substituted for this expectation.

## Alternative patterns

Use worst-case bounds for a hard guarantee. Use amortised reasoning for uneven operation sequences. Benchmark representative inputs separately when making a practical performance choice.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/contains-duplicate.md).

## Related patterns

[Related reasoning guide](dynamic-array-expansion.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
