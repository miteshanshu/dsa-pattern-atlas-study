# Substring Border and Hash Trace

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## One repeated-prefix example

Text is `abababac`, pattern is `ababac`, m=6. The correct first offset is 2. All positions below are zero-based UTF-16 units. The pattern prefix table is `[0,0,1,2,3,0]`.

1. At text offset 0, a matches pattern[0]. Matched length changes from 0 to 1.
2. At offset 1, b matches pattern[1]. Matched changes from 1 to 2.
3. At offset 2, a matches pattern[2]. Matched changes from 2 to 3.
4. At offset 3, b matches pattern[3]. Matched changes from 3 to 4.
5. At offset 4, a matches pattern[4]. Matched changes from 4 to 5.
6. At offset 5, b mismatches pattern[5], c. Fall from 5 to pi[4]=3. Retry the same b against pattern[3], b. Matched becomes 4.
7. At offset 6, a matches pattern[4]. Matched changes from 4 to 5.
8. At offset 7, c matches pattern[5]. Matched changes from 5 to 6.

A full match ends at 7. Its start is 7-6+1=2. The mismatch at offset 5 is processed twice against different pattern positions, but the text offset never moves backward. The retained `aba` suffix is already known to match, so rereading it would waste work.

![Diagram: Substring Border and Hash Trace](../05-strings/diagrams/substring-fallback-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Read ababa and matched becomes five] --> B[Next b mismatches c]
 B --> C[Retain suffix aba using border length three]
 C --> D[Retry same b and matched becomes four]
 D --> E[Read a then c and matched becomes six]
 E --> F[End seven minus length six plus one gives start two]

```

</details>

[Editable source](../05-strings/diagrams/substring-fallback-trace.mmd).

## Derive the table rather than memorize it

At ending offsets 0 and 1 there is no nonempty proper border. The prefixes `aba`, `abab` and `ababa` have longest borders a, ab and aba. At final c, the length-three border candidate expects b, fails, falls to length one, still expects b, then zero expects a and fails. Thus pi[5]=0. A chain can drop several times during one iteration while total drops across construction stay linear.

Z for the pattern alone is `[0,0,3,0,1,0]`. The match starting at 2 covers `aba`, so the Z box becomes [2,5). Inside it at position 4, only one a is guaranteed before the boundary. Trying to copy three would wrongly cross the known interval. For search, apply Z to pattern plus integer minus one plus text, not the standalone pattern table; only the joined text section answers occurrence queries.

## Hash trace with values I can inspect

Use the test modulus two, base 65537. Encoded a is 98 and encoded c is 100, both even. Target `cc` has hash zero. Text window `aa` also has hash zero but fails the first actual comparison. In `aacc`, window `ac` also has hash zero and is rejected; window `cc` finally verifies and returns 2. This intentionally terrible modulus demonstrates why correctness comes from verification. The public method uses a larger modulus but retains that check.

The [library](../05-strings/src/main/java/atlas/strings/SubstringSearch.java), [tests](../05-strings/src/test/java/atlas/strings/SubstringSearchTest.java) and [demo](../05-strings/src/main/java/atlas/strings/SubstringSearchDemo.java) make these values reproducible. Four search methods print 2 before the prefix and Z tables. No online judge acceptance is implied by this local demo.

## Revision checks

If the text were `abababa` and pattern `aba`, first search returns zero. An all-occurrences KMP variant must report 0,2,4 by resetting matched to the full match's proper border after each report. Starting the next search at previousStart+m would miss overlaps. That variant is explanatory, not a separate library method here.

Explain why the retained overlap at offset 5 has length three. Why does KMP then finish the iteration at four? Which Z value comes from the standalone pattern rather than joined search? Why can every tiny-modulus window be a candidate while the returned answer stays exact? Rework the trace before reading the [choice guide](../comparisons/substring-search-choices.md) and [practice](../problem-sets/substring-search-practice.md).
