# Turn constraints into a work and memory budget

## Central idea

Use the largest allowed input, required output and available resources to reject unsuitable approaches before coding. Complexity is a filter, not a machine-independent stopwatch.

## Why it works

A pair loop has n(n-1)/2 candidate visits. At n=100000 that is 4,999,950,000 candidates before any per-candidate work. A formula gives a count cheaply only if counting all pairs is the actual task.

## Recognition clues

The statement supplies maximum n, several test cases, memory limits, output requirements or a time limit. I check all of them rather than choosing from a single size threshold.

## Preconditions

Read constraints from the verified problem statement. Distinguish total input across cases from a per-case maximum, and include preprocessing, allocations, recursion and output formatting.

## Typical problem types

Choosing a baseline for testing, comparing hashing with sorting, and spotting when subset or permutation output cannot fit the intended input range.

## Template implementation

```java
  public static long pairCountFormula(int n) {
    requireNonnegative(n);
    return (long) n * (n - 1L) / 2;
  }
```

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/BoundPatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

At n=1000 the pair count is 499500. Raising n by a factor of 100 increases the count to nearly five billion, not fifty million. A seeded small-input oracle can still use the pair loop while the final solver uses a faster pattern.

## Step-by-step dry run

List candidate algorithms, calculate their largest work expressions, estimate storage objects, check mutation/output requirements, then benchmark representative cases on the actual environment if timing matters.

## Pattern-specific diagram

![Diagram: constraint based analysis](diagrams/constraint-based-analysis.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["read max n and output contract"] --> B["compute candidate work<br/>expressions"]
 B --> C["check memory and stack growth"]
 C --> D["discard invalid contracts or<br/>excessive growth"]
 D --> E["test surviving implementations;<br/>no universal ops-per-second rule"]
```

</details>

[Editable source](diagrams/constraint-based-analysis.mmd).

## Complexity

This formula template itself is O(1) fixed-width work; it is an estimator, not a replacement for arbitrary pair predicates. A solver needs its own proven time and storage bounds. For multiple cases, add the costs over their actual sizes.

## Common variants

For explicit subsets, count both 2^n rows and n*2^(n-1) stored entries. For permutations, n! length-n rows impose an output lower bound before considering search overhead.

## Common mistakes

Memorising that one complexity always passes at a particular n, treating all operations as equally expensive, or ignoring boxed collections and temporary allocations.

## Failure conditions

Asymptotic order alone cannot guarantee a time limit. Hardware, JVM warm-up, I/O, constants and memory pressure can change practical outcomes.

## Alternative patterns

When no candidate fits, look for stronger problem structure, reduced state, approximation only if permitted, or an output-sensitive contract. Do not silently weaken exactness.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/contains-duplicate.md).

## Related patterns

[Related reasoning guide](dominant-term-analysis.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
