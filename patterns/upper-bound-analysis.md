# Upper bound analysis

## Central idea

Name the cost being bounded before simplifying it. For a first-match scan, I count equality tests and ask how large that count can become for arrays of length n.

## Why it works

The loop visits an index at most once. There are n valid indices, so every input takes at most n equality tests. This is a proof from the loop bounds, not an observation from one quick run.

## Recognition clues

A question asks for a guaranteed growth ceiling, or a loop may exit early but still has a clear maximum number of visits.

## Preconditions

Fix the input-size measure, the input case and the operation model. Here array access and int equality have constant cost, and no hidden scan validates the input first.

## Typical problem types

Early-exit scans, bounded candidate generation and checking whether an advertised algorithm can exceed a resource limit.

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

Searching [6, 2, 9, 4] for 9 uses three tests. Searching for 7 uses four. Both satisfy C(x) <= n, but neither single trace establishes a lower bound for every input.

## Step-by-step dry run

At i=0, compare 6. At i=1, compare 2. At i=2, compare 9 and return index 2 with count 3. The unvisited suffix costs no equality tests.

## Pattern-specific diagram

![Diagram: upper bound analysis](diagrams/upper-bound-analysis.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["n = 4; target 9"] --> B["test 6, then 2, then 9"]
 B --> C["return index 2; comparisons 3"]
 A --> D["target 7 instead: inspect all 4"]
 C --> E["both counts at most n"]
 D --> E
```

</details>

[Editable source](diagrams/upper-bound-analysis.mmd).

## Complexity

Worst-case equality count is n, hence O(n). Including setup and return, runtime is O(n+1); for n>=1 this is O(n). The local index and result record use O(1) auxiliary space. Big O alone does not assert tightness.

## Common variants

Bound repeated calls by adding their costs. For two independent input sizes n and m, retain O(n+m) unless a relationship between them is part of the contract.

## Common mistakes

Calling Big O the worst case by definition, treating an upper bound as an exact count, or hiding a validation pass outside the reported method.

## Failure conditions

An early return cannot justify O(1) worst-case time. A bound on one inner operation also does not automatically account for expensive work done inside that operation.

## Alternative patterns

Use a matching lower bound to prove Theta. Use amortised analysis when the guarantee belongs to a whole operation sequence.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/contains-duplicate.md).

## Related patterns

[Related reasoning guide](lower-bound-analysis.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
