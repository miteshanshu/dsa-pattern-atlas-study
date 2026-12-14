# String Duplicates Removal

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Verified problem

Easy, [String Duplicates Removal on GeeksforGeeks](https://www.geeksforgeeks.org/problems/remove-all-duplicates-from-a-given-string4321/1). The current official page supplies this title, Easy difficulty, mixed uppercase/lowercase statement, output-order requirement and two examples. The slug uses an older wording; the title above is the current page title. Checked 24 November 2026. This is not labelled as a LeetCode problem.

Keep the first occurrence of every case-sensitive input value and preserve the remaining original order. Official examples are `geEksforGEeks` becoming `geEksforG` and `HaPpyNewYear` becoming `HaPpyNewYr`. The retrieved current Java template is `class Solution` with package-private `String removeDuplicates(String s)`. Its driver supplies test cases. The [ordinary judge assembly](../05-strings/judge/string-duplicates-removal/Solution.java) needs no repository package or helper. Local checks are not an online acceptance claim.

## Recognition

The statement explicitly asks for the same remaining input order. A prefix membership structure answers whether a representative already exists. Scanning original positions handles the order without relying on HashSet iteration. Full integer counts and a second selection pass are unnecessary because repeated values still survive once.

The source row maps HashSet and Boolean Frequency Array. The [main note](../05-strings/notes/09-remove-duplicate-characters.md) teaches both. For this mixed-case practice, the adapter uses a generic unit HashSet. The restricted lowercase template rejects valid uppercase input, so it is intentionally not used here.

![Diagram: string duplicates practice](../05-strings/diagrams/string-duplicates-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Mixed case input] --> B{Unread unit remains?}
 B -->|No| H[Return constructed string]
 B -->|Yes| C[Read next unit and add to set]
 C --> D{New insertion?}
 D -->|Yes| E[Append current unit]
 D -->|No| F[Append nothing]
 E --> B
 F --> B
```

</details>

[Editable source](../05-strings/diagrams/string-duplicates-practice.mmd).

## Hints in increasing detail

1. Compare the current value only with earlier input, not with its next neighbor. What would `abacb` keep?
2. Store whether each value has already contributed to output. The state needs presence, not count.
3. When `seen.add(current)` succeeds, append current immediately. On failure, append nothing. Return the builder after the scan, not a traversal of the set.

## Original solution and correctness

The packaged [StableDistinctJudge](../05-strings/src/main/java/atlas/strings/StableDistinctJudge.java) calls the tested library. The standalone assembly repeats the small membership loop so an ordinary judge can compile it without repository imports. It is original code, not copied editorial text.

Before each read, seen contains exactly the values already encountered and result contains their first occurrences in original order. On a new value, appending is necessary because it has no representative. On a repeated value, skipping is necessary because its first representative is already present. Reading left to right makes output order increasing first position. Every read advances, so the scan terminates.

Expected time is O(n) under ordinary HashSet dispersion and O(d) membership storage, plus O(d) output storage for d distinct UTF-16 units. StringBuilder avoids repeated immutable concatenation. Java String input is not mutated. Empty input is supported by the library even if an external judge constrains input to non-empty text. Null is rejected by the library; no claimed official null behavior is invented.

## Dry run and local checks

On `geEksforGEeks`, append g, e, E, k, s, f, o, r and G in that order. The later E, e, k and s fail membership insertion. Output is `geEksforG`. For `HaPpyNewYear`, P and p remain separate, and the second e and a are skipped. Output is `HaPpyNewYr`.

The ordinary assembly is compiled with Java 17 and called on both current official examples. Library tests also cover exhaustive short strings, the full char domain, repeated calls, all-equal input, case, whitespace, zero units, surrogate boundaries and large repetitions. No judge submission or acceptance is claimed. Run `mvn -pl 05-strings -am test` from the repository root for tests.

## Common mistakes and questions

Using 26 flags here rejects uppercase input. Iterating a HashSet to make the answer loses guaranteed order. Returning only globally unique characters drops values that should survive once. Adjacent-pair cancellation is another task entirely. Sorting before output changes the objective.

**Why not a LinkedHashSet?** It can preserve insertion order, but it is unnecessary when the builder already appends during the original scan. **Why not counts?** Multiplicity above zero does not change this decision. **Why is the output not in place?** Java String is immutable; this implementation allocates a builder and returned string.

This page records an Easy exact-contract problem. It does not invent medium or hard versions. Use [the comparison](../comparisons/duplicate-removal-contracts.md) to explain why stricter-looking duplicate problems can need different patterns. Related: [worked trace](../worked-examples/stable-distinct-trace.md), [Boolean Frequency Array](../patterns/boolean-frequency-array.md), [HashSet](../patterns/hash-set-membership.md), [source note](../05-strings/notes/09-remove-duplicate-characters.md).
