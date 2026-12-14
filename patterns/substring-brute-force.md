# Direct Substring Comparison

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Recognition and conditions

One fixed pattern must match consecutive text units in order. If inputs are short, a direct scan is often the clearest solution. There is no sorted-input condition and repeated letters are allowed. Subsequence matching is a different problem because it permits gaps.

At start s, the inner loop invariant is that pattern positions before j equal text positions s through s+j-1. A mismatch rules out this start only. Advancing to s+1 is safe because all starts are eventually checked. A full inner loop proves a match, and increasing starts prove earliest occurrence.

![Diagram: Direct Substring Comparison](../05-strings/diagrams/substring-direct-candidates.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Text abababac and pattern ababac] --> B[Start zero matches ababa then fails]
 B --> C[Start one fails at its first unit]
 C --> D[Start two matches all six units]
 D --> E[Return two as earliest start]

```

</details>

[Editable source](../05-strings/diagrams/substring-direct-candidates.mmd).

## Template implementation

```java
    public static int bruteForce(String text, String pattern) {
        validate(text, pattern);
        if (pattern.isEmpty()) return 0;
        for (int start = 0; start <= text.length() - pattern.length(); start++)
            if (equalAt(text, pattern, start)) return start;
        return -1;
    }
```

```java
    private static boolean equalAt(String text, String pattern, int start) {
        for (int j = 0; j < pattern.length(); j++)
            if (text.charAt(start + j) != pattern.charAt(j)) return false;
        return true;
    }
```

## Actual working

For text `abababac`, pattern `ababac`, start 0 matches `ababa`, then text offset 5 is b while pattern offset 5 is c. Start 1 fails immediately, b against a. Start 2 matches all six positions and returns 2. Earlier partial matches do not permit skipping a start without another argument.

The code is in [SubstringSearch](../05-strings/src/main/java/atlas/strings/SubstringSearch.java). `validate` rejects nulls before checking empty pattern. If m>n, n-m is negative and no candidate loop runs. The empty pattern returns zero without reading either string.

## Cost and alternatives

There are at most n-m+1 candidates and at most m unit comparisons each, giving O((n-m+1)m) worst-case time for 1<=m<=n and O(1) auxiliary space. If every candidate fails at its first unit, candidate scanning is O(n-m+1). Empty pattern returns in O(1). A pattern longer than text returns in O(1). No substring objects are allocated by this loop.

A text of many a units and a pattern of many a units followed by b repeats nearly m comparisons at each start. [KMP](kmp-border-search.md) removes this repeated comparison cost using borders. [Z](z-box-substring-search.md) reuses a prefix interval. [Verified hashes](verified-rabin-karp.md) filter candidates but do not guarantee linear worst-case time.

## Variants, failure modes and practice

To return all matches, record a successful start and keep scanning at the next start, not start+m, when overlaps matter. To search backward, visit starts in reverse order. Neither variant is the first-offset contract here. A direct scan does not implement wildcard, edit-distance or normalized text matching.

The common bound `start < n-m` misses the final candidate. Comparing sorted characters answers an anagram question instead. Indexing pattern[0] before the empty case is another avoidable bug. Independent [tests](../05-strings/src/test/java/atlas/strings/SubstringSearchTest.java) check final starts, overlaps, empty strings, arbitrary UTF-16 units and every short binary pair.

Use Easy 28 on the [practice page](../problem-sets/substring-search-practice.md) to establish this baseline before optimizing. Explain the inner-loop invariant and why returning the first success is correct. Then identify exactly which comparisons repeat in the adversarial family.
