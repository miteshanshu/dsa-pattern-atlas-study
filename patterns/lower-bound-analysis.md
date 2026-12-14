# Lower bound analysis needs a witness

## Central idea

A lower bound says the chosen cost function cannot grow more slowly than a stated rate after some threshold. I must say whether that function describes one algorithm or an entire problem.

## Why it works

For the worst-case first-match scan, an absent target makes the loop read all n positions. That family of inputs gives C_worst(n)>=n. Combined with the upper bound, it proves a tight linear worst-case count.

## Recognition clues

A proposed speedup claims to avoid examining necessary information, or an upper bound needs a matching hard input family.

## Preconditions

Keep the computation model and allowed preprocessing explicit. The unstructured membership argument assumes there is no trusted index, sorting contract or stored summary that reveals the answer.

## Typical problem types

Proving tight worst-case search bounds, output-size lower bounds and checking whether a comparison-sorting lower bound is being used in the right model.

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

Take n zeros and target 1. If an exact deterministic search leaves one cell unread, changing only that cell to 1 changes the answer without changing what it observed. It cannot be correct on both inputs.

## Step-by-step dry run

A length-four absent-target scan observes positions 0,1,2,3. An adversary can hide the only match in the last uninspected position. Reading three cells is insufficient to rule it out.

## Pattern-specific diagram

![Diagram: lower bound analysis](diagrams/lower-bound-analysis.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["three inspected cells contain 0"] --> B["fourth cell is unread"]
 B --> C["fourth = 0: target 1 absent"]
 B --> D["fourth = 1: target 1 present"]
 C --> E["same observations cannot decide<br/>both"]
 D --> E
```

</details>

[Editable source](diagrams/lower-bound-analysis.mmd).

## Complexity

The scan has Omega(n) worst-case time and Omega(1) best-case time for nonempty arrays. Omega does not mean best case. Proving a lower bound for this implementation alone would not exclude a different algorithm.

## Common variants

Use required output volume for enumeration. Use a decision-tree argument for general comparison sorting. Neither proof automatically applies to a different output contract or integer-key model.

## Common mistakes

Saying every input needs n tests when a first-position match needs one, or turning a measured slow example into a lower bound for all possible algorithms.

## Failure conditions

The membership adversary argument no longer establishes a linear query bound once a valid sorted order or precomputed index is available. Include preprocessing cost separately.

## Alternative patterns

Binary search exploits ordering to beat a linear query bound. Direct access exploits an already-known index. They solve stronger-contract versions of the lookup task.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/binary-search.md).

## Related patterns

[Related reasoning guide](upper-bound-analysis.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
