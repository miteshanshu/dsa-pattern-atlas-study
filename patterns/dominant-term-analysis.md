# Dominant terms come from the actual count

## Central idea

Derive a count first, then keep the term that controls growth. Dropping constants before identifying the repeated work can hide the wrong loop model.

## Why it works

For unordered pairs, the inner loop visits n-1, n-2, ..., 0 candidates. Their sum is n(n-1)/2. For n>=2 this lies between n²/4 and n²/2, so its growth is Theta(n²).

## Recognition clues

A cost is a sum of sequential phases or a polynomial produced by nested iteration. I look for the largest term only after all phases have been counted.

## Preconditions

Terms must describe the same input-size parameter, with nonnegative operation costs. If n and m vary independently, n²+m is not automatically just n².

## Typical problem types

Comparing a setup pass with a pair loop, simplifying exact candidate counts and separating preprocessing from query cost.

## Template implementation

```java
  public static long pairLoopCount(int n) {
    requireNonnegative(n);
    long visits = 0;
    for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) visits++;
    return visits;
  }
```

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/BoundPatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

For n=5 the pair loop makes 4+3+2+1=10 visits. At n=10 it makes 45, not 20. A separate linear validation pass would add work without changing the eventual quadratic order.

## Step-by-step dry run

Fix i=0 and visit j=1..4. Then i=1 visits j=2..4. Continue until i=4 has no partner. Each unordered index pair appears exactly once.

## Pattern-specific diagram

![Diagram: dominant term analysis](diagrams/dominant-term-analysis.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["n = 5"] --> B["Candidate rows<br/>4,3,2,1,0"]
 B --> C["10 visits<br/>n(n-1)/2"]
 C --> D["Quadratic term<br/>controls eventual growth"]
```

</details>

[Editable source](diagrams/dominant-term-analysis.mmd).

## Complexity

Theta(n²) runtime for this explicit enumeration, including its loop control. O(1) auxiliary storage because only a counter is retained. The closed-form method that computes the same count is Theta(1), a different algorithm.

## Common variants

For n log n+n, n log n dominates as n grows. For 2^n+n^8, the exponential eventually dominates, but that says nothing about the crossover on a specific machine.

## Common mistakes

Looking only at the number of nested loops, cancelling positive costs incorrectly, or assigning quadratic time to a formula merely because its returned value is quadratic.

## Failure conditions

Dominance is not a wall-clock benchmark. A small input may favour the method with the worse growth rate, and an output-size term cannot be discarded merely because it is inconvenient.

## Alternative patterns

Use a closed form when only the count is required. Use hashing or sorted elimination when the task asks for a qualifying pair rather than every pair.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/contains-duplicate.md).

## Related patterns

[Related reasoning guide](mathematical-formulas.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
