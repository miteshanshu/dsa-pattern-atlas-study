# Sorting Copies for Anagram Equality

[Anagram lesson](../05-strings/notes/05-anagram-checking.md) | [Root](../README.md)

## Central idea and recognition

Sorting supplies a canonical sequence when order is irrelevant. Equal multisets become the same ordered list. The question asks whether two complete sequences contain the same values equally often, with no positional requirement.

## Preconditions and proof

Every sort preserves the input multiset. Sorted arrays are equal exactly when every value occupies the same run with the same multiplicity. Therefore equality of sorted copies proves anagrams, and any different sorted position disproves them.

![Diagram: anagram sort](../05-strings/diagrams/anagram-sort.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Copy both sequences in the same equality unit"] --> B["Sort copies into numeric order"]
 B --> C["aab becomes aab; aba becomes aab"]
 C --> D["Compare every sorted position"]
 D --> E["Equal sequences have identical value counts"]
 E --> F["Count both copies in auxiliary space"]
```

</details>

[Editable source](../05-strings/diagrams/anagram-sort.mmd).

## Runnable template and dry run

Use `Anagrams.unitSorting` in [the compiled class](../05-strings/src/main/java/atlas/strings/Anagrams.java). Its full source and run commands are in the main lesson, not a disconnected pseudocode variant. Null rejects; empty/empty returns true. Neither input String changes.

For aab and aba: Both copied arrays sort to aab. For aab and abb the second sorted positions differ, so the result is false.

The following method is copied exactly from the separately compiled class. Its helper methods are in that linked class; this excerpt is not a standalone file. The main lesson shows the complete runnable class.

## Template implementation

```java
    public static boolean unitSorting(String first, String second) {
        requireBoth(first, second);
        if (first.length() != second.length()) return false;
        char[] a = first.toCharArray();
        char[] b = second.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }
```

## Cost, variants and alternatives

O(n log n) time for equal-length primitive copies under Java 17 API notes; O(n+m) auxiliary storage for copies and sorting work. Prefer counting when linear time and a suitable alphabet fit. Sorting is not valid for palindrome, subsequence or original-position constraints. Raw char sorting is not code-point sorting.

## Common mistakes and failure conditions

Do not sort only one input, compare array references with == or omit copied arrays from the space cost. Equality unit and preprocessing policy must be fixed before applying the template. A matching fingerprint is not a proof unless it preserves all multiplicities without collisions.

## Practice and related patterns

[242 practice](../problem-sets/anagram-checking.md) supplies hints, an original ordinary solution and the Unicode follow-up. Compare [frequency arrays](anagram-frequency-array.md), [map counts](anagram-hashmap-counts.md) and [sorted copies](anagram-sorted-copies.md). [Worked states](../worked-examples/anagram-balances.md) separate temporary signed differences from final missing counts.
