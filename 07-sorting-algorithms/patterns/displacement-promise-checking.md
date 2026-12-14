# Checking a promise is separate work

[Sorting chapter](../README.md) | [Repository root](../../README.md)

## A fast algorithm can rely on a stronger input contract

The displacement sort trusts k. It cannot inspect only k+1 candidates and also certify that no unseen smaller value lies much later. If the caller needs a check, make that work visible rather than hiding a general sort inside an allegedly O(n log k) method.

![Diagram: displacement-promise-checking](../diagrams/displacement-promise-checking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 2, 1, 1<br/>Original indices 0, 1, 2"] --> B["Sort indices by value, then index<br/>Stable rank order: 1, 2, 0"]
 B --> C["Compare original index with rank<br/>Distances: 1, 1, 2"]
 C --> D["k = 1 fails, k = 2 passes<br/>Checker uses a general sort"]
 D --> E["Separate O(n log n) validation<br/>Not hidden inside the fast sorter"]
```

</details>

## Duplicate ranks need a convention

The checker sorts original indices by `(value, originalIndex)`. Rank r gives that occurrence's stable sorted destination. Compare the original index with r using long arithmetic. If any distance exceeds k, return false. Equal occurrences preserve their original order, so their rank is not chosen arbitrarily by a heap tie.

For `[2, 1, 1]`, sorted original indices are `[1, 2, 0]`; distances are `[1, 1, 2]`. Bound 1 fails, bound 2 passes. The duplicate ones are not interchangeable records in this checker: their occurrence order defines the matching. The int sort's output cannot expose which equal occurrence moved.

## Exact compiled checker template

```java
    public static boolean hasStableDisplacementAtMost(int[] input, int k) {
        check(input, k);
        Integer[] originalIndices = new Integer[input.length];
        for (int i = 0; i < input.length; i++) originalIndices[i] = i;
        Arrays.sort(originalIndices, Comparator.comparingInt((Integer i) -> input[i])
                .thenComparingInt(Integer::intValue));
        for (int rank = 0; rank < originalIndices.length; rank++)
            if (Math.abs((long) originalIndices[rank] - rank) > k) return false;
        return true;
    }
```

The [source method](../src/main/java/atlas/sorting/DisplacementHeap.java) rejects negative k and null consistently with the sorter. Empty input passes every nonnegative k. A huge nonnegative k passes because no index distance can exceed the array length minus one. No k+1 allocation is attempted by this checker.

## Why the result means what it says

Sorting `(value,index)` determines every stable target rank exactly once. The scan checks the distance for every occurrence. All distances within k are sufficient for this stable-rank definition; a single larger distance disproves it. This is a full certificate for that definition, not a heuristic based on adjacent inversions.

Time is O(n log n), auxiliary storage O(n) for boxed indices and sorting workspace. It does not preserve the smaller-k complexity of the trusted sorter if called first. It leaves the input unchanged. The method is useful in tests, teaching and callers that explicitly pay for validation. On production inputs with a trustworthy promise, the check can be unnecessary overhead.

The [main note](../notes/12-sort-nearly-sorted-array.md) explains the trusted path; [the comparison](../comparisons/displacement-versus-run-frontiers.md) distinguishes this rank promise from sorted-run structure. [Practice](../problem-sets/nearly-sorted-practice.md) uses official valid-input assumptions without pretending every native method is a defensive library.
