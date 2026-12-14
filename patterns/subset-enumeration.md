# Subset enumeration makes one include-or-skip decision per item

## Central idea

Build a subset by deciding whether to keep each input item. The decision path identifies one subset, so the search explores choices rather than guessing complete answers.

## Why it works

Every subset has one unique include-or-skip vector. At index i, the two branches cover disjoint possibilities for that item. Reaching index n completes exactly one vector.

## Recognition clues

The problem asks for all subsets of a small distinct set, or an independent yes/no decision can be made for every item.

## Preconditions

This implementation checks that values are distinct. It returns materialised lists, and therefore cannot promise small memory for large n. Position-based subsets of duplicate values are a different contract.

## Typical problem types

Power sets, small subset search and a baseline for later pruning or meet-in-the-middle methods.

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

For [2,5], the decisions skip/skip, skip/include, include/skip and include/include produce [], [5], [2] and [2,5]. This order follows the code, not a sorted-output requirement.

## Step-by-step dry run

Start with an empty path at index 0. Explore skipping 2 and then both choices for 5. Return, append 2, explore both choices for 5 again, then remove 2 to restore the parent state.

## Pattern-specific diagram

![Diagram: subset enumeration](diagrams/subset-enumeration.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Decide whether to include 2"] --> B["Skip 2<br/>skip 5: empty subset<br/>include 5: subset 5"]
 A --> C["Include 2<br/>skip 5: subset 2<br/>include 5: subset 2,5"]
```

</details>

[Editable source](diagrams/subset-enumeration.mmd).

## Complexity

There are 2^n leaves and 2^(n+1)-1 recursive calls. Copying the paths into output stores n*2^(n-1) values for n>=1, so materialised runtime and output space are Theta(n*2^n). Extra stack and working-path space are O(n), excluding output.

## Common variants

Bitmasks enumerate the same decision vectors. A callback can process each path without retaining every answer, but inspecting or copying each complete answer still costs its length.

## Common mistakes

Adding the same mutable path object to the result, forgetting the undo step, or calling the complete list-producing algorithm O(2^n) without accounting for output copies.

## Failure conditions

The output itself becomes too large quickly. Duplicate input values would create duplicate value-subsets unless a different multiset-aware strategy is used; this API rejects them.

## Alternative patterns

Use dynamic programming for an aggregate such as attainable sums when listing is unnecessary. Use pruning only with a proof that excluded branches cannot contain required answers.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/subsets.md).

## Related patterns

[Related reasoning guide](recursive-branching.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
