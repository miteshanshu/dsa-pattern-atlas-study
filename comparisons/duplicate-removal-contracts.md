# Duplicate removal starts with the output contract

[Strings](../05-strings/README.md) | [Repository root](../README.md)

The word "duplicates" is not enough to select an algorithm. I first write a small input and the required output. Several different tasks all remove repeated data but need different state. This page compares their decision requirements. It does not claim to implement later source rows.

![Diagram: duplicate removal contracts](../05-strings/diagrams/duplicate-removal-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Write the required output] --> B[First copy: prefix membership]
 B --> C[Singleton: complete counts]
 C --> D[Adjacent cancellation: stack]
 D --> E[Smallest subsequence: greedy]
 E --> F[Future copies must allow removal]
```

</details>

[Editable source](../05-strings/diagrams/duplicate-removal-contracts.mmd).

## Stable first occurrence

For `cbacdcbc`, stable deduplication returns `cbad`. Each value survives at its first position, including values that repeat later. A consumed-prefix HashSet or [boolean membership array](../patterns/boolean-frequency-array.md) is enough. Append while scanning input. Never sort the output afterward. Expected set time is O(n) with O(d) membership storage; direct flags take O(n + A) time with O(A) membership storage. Both also build output.

The [main implementation](../05-strings/src/main/java/atlas/strings/StableDistinct.java) teaches this case. Its brute-force prefix scan works because an occurrence survives exactly when its original prefix contains no equal value. That test depends only on the past, so the append decision is final.

## Global singleton selection

For `banana`, stable first occurrence is `ban`, but the globally singleton values contain only `b`. For `abac`, the first non-repeating value is `b` at offset one, while stable distinct output starts with `a`. A boolean seen flag cannot distinguish one occurrence from three. [First Non-Repeating Character](../05-strings/notes/08-first-non-repeating-character.md) needs full counts and an original-order selection pass. Under expected map costs this is O(n) time with O(d) count entries, but it cannot finalize the first prefix singleton before seeing the rest of the input.

## Adjacent-pair cancellation

For `abbaca`, stable first occurrence is `abc`. Repeatedly cancelling equal adjacent pairs instead leaves `ca`: cancel bb to obtain aaca, then cancel aa. A value removed from the current result may become adjacent to a newly read equal value. A global membership set has no record of the current result's last value or its cancellation history. A stack is the relevant state, typically O(n) time and O(n) worst-case storage. Merely dropping a value because it appeared anywhere earlier is a different operation.

## Lexicographically smallest distinct subsequence

For `cbacdcbc`, `cbad` is stable first occurrence, but a lexicographically smallest subsequence with each distinct letter once is `acdb`. Achieving that order may require discarding an earlier representative only when a later copy can restore it. Prefix membership alone cannot justify the discard. A greedy stack needs future availability or last positions plus current membership. Sorting into `abcd` is not a valid replacement, because it is not a subsequence of this input. These contracts share membership but not its full decision state.

## First occurrence versus last occurrence

For `abacb`, first occurrences give `abc`. Retaining the last occurrence of every value in their original order gives `acb`. The first-read decision cannot know whether another copy will come later. A right-to-left membership scan followed by reversal, or a last-position map followed by a forward scan, can express that different requirement. Do not change traversal direction without also checking the final output order.

## Comparison of selection state

| Need | State that matters | Output rule |
| --- | --- | --- |
| first copy | prefix membership | append on first read |
| global singleton | complete counts | select count one |
| adjacent cancellation | current result stack | remove matching top |
| smallest distinct subsequence | membership and future copies | preserve feasible smallest prefix |
| last copy | last positions or suffix membership | select final occurrence |

All of these still need an equality contract. UTF-16 unit equality, decoded value equality, case-insensitive equality and normalized text equality are different questions. A correct container cannot repair the wrong definition of equality.

## How I choose

I ask whether a later occurrence can make an earlier output decision wrong. For stable first occurrence the answer is no, so seen membership is enough. For singleton selection and last occurrence the answer is yes, so future information matters. For cancellation the current output boundary matters. For the smallest subsequence the ordering objective and future feasibility both matter. This test is more useful than choosing by a problem title.

**Interview check:** Why is sorting wrong for `cabca`? Stable output is `cab`; sorting distinct values gives `abc`. Why is a set insufficient for `abbaca` cancellation? It remembers existence, not adjacency after removals. Why do first and last occurrence differ for `abacb`? Their chosen original positions differ even though their value sets agree.

Practice the verified [Easy stable-removal problem](../problem-sets/string-duplicates-removal.md), then explain these counterexamples without coding. Related: [worked trace](../worked-examples/stable-distinct-trace.md), [HashSet](../patterns/hash-set-membership.md), [Boolean Frequency Array](../patterns/boolean-frequency-array.md), [main note](../05-strings/notes/09-remove-duplicate-characters.md).
