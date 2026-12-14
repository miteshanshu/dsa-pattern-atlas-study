# Exhaustive search starts with a precise candidate space

## Central idea

Before searching everything, define what everything means. The candidate space for orderings differs from subsets, pairs and strings with repetition.

## Why it works

Completeness requires every legal candidate to be generated. Uniqueness prevents duplicate work or duplicate output. For distinct-value permutations, prefix choices partition the remaining orderings by their next value.

## Recognition clues

Constraints are small, a proof-of-correctness baseline is needed, or the answer must list every feasible configuration.

## Preconditions

Specify whether candidates differ by positions or values and whether order matters. State whether filtering, pruning or returning early is allowed by the output contract.

## Typical problem types

Small ordering problems, brute-force test oracles and checking optimised algorithms against an independently understandable baseline.

## Template implementation

```java
  public static List<List<Integer>> permutations(int[] values) {
    requireDistinct(values);
    List<List<Integer>> result = new ArrayList<>();
    choosePermutation(values, new boolean[values.length], new ArrayList<>(), result);
    return result;
  }
```

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/EnumerationPatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

Three distinct values have six complete orderings. They do not have eight orderings just because each value could be described with a binary flag; that description belongs to subset selection.

## Step-by-step dry run

Fix the first value, enumerate every ordering of the remainder, restore the choice state and repeat for the next first value. At a completed length-n path, save an independent answer.

## Pattern-specific diagram

![Diagram: exhaustive search analysis](diagrams/exhaustive-search-analysis.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["contract asks for all orderings"] --> B["3 choices for position 0"]
 B --> C["2 unused choices for position 1"]
 C --> D["1 unused choice for position 2"]
 D --> E["3 times 2 times 1 = 6 candidates"]
```

</details>

[Editable source](diagrams/exhaustive-search-analysis.mmd).

## Complexity

For this list-producing permutation search, Theta(n*n!) time and output storage are unavoidable for explicit length-n answers. The search state excluding output is O(n). A different candidate space requires its own count.

## Common variants

Decision search may stop at the first witness. Counting can sometimes avoid materialising candidates. Pruning removes only branches proved irrelevant to the requested answer.

## Common mistakes

Saying brute force always means O(n²), confusing output uniqueness with input distinctness, or using the optimised method itself as the only test oracle.

## Failure conditions

Large candidate spaces can make exhaustive search unusable even when checking one candidate is cheap. A tiny path stack does not solve an output-volume problem.

## Alternative patterns

Use dynamic programming when states repeat, meet in the middle when a split reduces independent search, or branch-and-bound when a safe bound can eliminate candidates.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/permutations.md).

## Related patterns

[Related reasoning guide](subset-enumeration.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
