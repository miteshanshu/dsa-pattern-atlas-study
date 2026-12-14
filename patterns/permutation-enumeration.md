# Permutation search chooses the next unused value

## Central idea

A permutation is an ordering, so each position must choose one value that has not been used earlier in the path. Subset include-or-skip logic would solve a different problem.

## Why it works

The first position has n choices, the next n-1 and the final position one. The used array prevents repeats within a path. Backtracking restores availability for the next sibling branch.

## Recognition clues

All orderings of a small distinct set are required, and changing positions changes the answer even when the selected values stay the same.

## Preconditions

Values are distinct and validated. Every answer contains all n values once. This code keeps the input unchanged and uses an auxiliary used array rather than swapping the original array.

## Typical problem types

Ordering tasks, exhaustive schedules on very small inputs and a baseline for more constrained permutation search.

## Template implementation

```java
  private static void choosePermutation(
      int[] values, boolean[] used, List<Integer> path, List<List<Integer>> result) {
    if (path.size() == values.length) {
      result.add(new ArrayList<>(path));
      return;
    }
    for (int i = 0; i < values.length; i++) {
      if (used[i]) continue;
      used[i] = true;
      path.add(values[i]);
      choosePermutation(values, used, path, result);
      path.remove(path.size() - 1);
      used[i] = false;
    }
  }
```

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/EnumerationPatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

For [1,2,3], fixing the first value to 1 leaves [1,2,3] and [1,3,2]. First values 2 and 3 each produce two more, making 3!=6 answers.

## Step-by-step dry run

Choose 1 and mark index 0 used. Choose 2, then 3, and snapshot [1,2,3]. Undo 3, then 2; choose 3 in the second position and then 2. Eventually undo 1 before selecting another first value.

## Pattern-specific diagram

![Diagram: permutation enumeration](diagrams/permutation-enumeration.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Distinct values 1,2,3"] --> B["First value 1<br/>1,2,3 and 1,3,2"]
 B -->|"undo; next first value"| C["First value 2<br/>2,1,3 and 2,3,1"]
 C -->|"undo; next first value"| D["First value 3<br/>3,1,2 and 3,2,1"]
 D --> E["Six independent output snapshots"]
```

</details>

[Editable source](diagrams/permutation-enumeration.mmd).

## Complexity

There are n! output rows of length n, so copying output requires Theta(n * n!) time and storage. This template scans n used flags at each internal state; that work also fits O(n * n!). Auxiliary path, flags and active stack use O(n), excluding output.

## Common variants

Swap-based permutation generation trades the used array for input mutation and undo operations. Multiset permutations need duplicate-aware choices; simply deduplicating final answers wastes work.

## Common mistakes

Forgetting to clear used[i], storing the live path instead of a snapshot, or calling a subset generator a permutation generator because both use recursion.

## Failure conditions

Factorial output growth limits useful input sizes. The API rejects duplicate values rather than silently returning repeated value-orderings.

## Alternative patterns

Use a direct next-permutation step if only the next lexicographic ordering is needed. Use combinatorial counting when the number of orderings, not their contents, is required.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/permutations.md).

## Counting ordered selections is a different output contract

The earlier example returns every full arrangement. A request for the number of ordered selections needs a different result: one exact integer. The source's later Basic Combinatorics row reuses this pattern name for that counting context. It does not replace the earlier enumeration problem.

For n distinct candidates and k roles, there are n choices for the first role, n-1 for the second, and n-k+1 for the last. Multiplying the k factors gives P(n,k). Every prefix counted so far has exactly the same number of unused next choices. The loop invariant is that result counts all distinct ordered prefixes of the processed length.

```java
  public static BigInteger permutations(int n, int k) {
    requireSelection(n, k);
    BigInteger result = BigInteger.ONE;
    for (int i = 0; i < k; i++) result = result.multiply(BigInteger.valueOf(n - i));
    return result;
  }
```

This additional excerpt belongs to [CombinatoricsCounts.java](../03-basic-mathematics/src/main/java/atlas/math/CombinatoricsCounts.java), not EnumerationPatterns. Keep its BigInteger import and requireSelection helper. Its runnable input policy is 0<=n<=1000 and 0<=k<=n. Invalid selection dimensions throw instead of silently adopting another mathematical convention. Empty selection has count one. Run `mvn -pl 03-basic-mathematics -am test` for this implementation; the earlier enumeration command remains unchanged.

For P(5,2), the first step gives five one-person prefixes. The second extends each with one of four unused people, giving twenty. At k=n the result equals n!, but no arrangement list is created. The [search baseline](../03-basic-mathematics/src/main/java/atlas/math/CombinatoricsBaselines.java) counts small ordered selections through unused flags with n<=8, providing a direct comparison without materialising output.

![Diagram: permutation counting](diagrams/permutation-counting.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["5 distinct candidates<br/>Choose 2 ordered roles"] --> B["First role: 5 choices<br/>Prefix count = 5"]
 B --> C["Second role: 4 unused choices<br/>Prefix count = 5 times 4 = 20"]
 C --> D["P(5,2) = 20 ordered selections<br/>This is one number, not 20 lists"]
 D --> E["If order is irrelevant instead:<br/>20 / 2! = 10 committees"]
```

</details>

[Editable counting source](diagrams/permutation-counting.mmd).

The direct count performs k growing-integer multiplications. That is not the Theta(n * n!) materialisation bound of the earlier complete-output method. BigInteger's bit costs still matter. If only an unordered group is required, each k-person group appears k! times in the unrestricted ordered count, so use the [combination count](combination-counting.md). If actual arrangements are required, the count-only method is not a substitute.

The distinctness and no-replacement assumptions remain essential. Repeated labels need duplicate-aware reasoning, and restrictions on individual positions can invalidate the uniform-choice product. See the [comparison](../comparisons/permutations-vs-combinations.md) and [complete combinatorics note](../03-basic-mathematics/notes/14-basic-combinatorics.md).

## Related patterns

[Related reasoning guide](exhaustive-search-analysis.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
