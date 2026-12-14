# Substring Search

[Strings](../../05-strings/README.md) | [Repository root](../../README.md)

## Find a contiguous match, not a subsequence

I have a text and a pattern. I need the first position where every pattern unit appears consecutively in the text. In `abababac`, the pattern `ababac` begins at offset 2. The earlier start matches five units before failing, which is exactly the repeated work worth examining.

The PDF maps this row to Brute Force, KMP, Z Algorithm and Rabin-Karp. These are four different ways to reuse or filter comparisons. They are not four names for a variable-size window. A matching prefix may contain repeated letters and nothing about frequency equality proves order.

Read [character frequency](07-character-frequency.md), [string reversal](02-string-reversal.md) and [the Strings index](../README.md) first. Frequency is a useful contrast, not a prerequisite algorithm. The [comparison](../../comparisons/substring-search-choices.md) explains which search to choose.

## Contract before algorithm

All four `SubstringSearch` methods accept Java strings and return the earliest UTF-16 code-unit offset, zero for an empty pattern and minus one when absent. Null text or pattern throws `NullPointerException`, even when the other value is empty. A pattern longer than text cannot match. Input strings are immutable. The library does not normalize Unicode, ignore case, count code points or preserve grapheme boundaries. A match can begin at a low surrogate, just like a code-unit search.

Official Easy 28 limits both nonempty inputs to lowercase English letters. Empty input, arbitrary UTF-16 units and null behaviour are explicit library extensions, not invented official requirements. Medium 686 and Hard 214 reductions use a separate lowercase-only API with their own contracts.

![Diagram: Substring Search](../../05-strings/diagrams/12-substring-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Need the first exact contiguous occurrence] --> B[Direct scan compares each start]
 B --> C[KMP instead retains pattern borders]
 C --> D[Z instead retains an equal prefix box]
 D --> E[Rabin Karp instead filters with rolling hash]
 E --> F[Hash candidates need exact verification]

```

</details>

[Editable source](../../05-strings/diagrams/12-substring-search.mmd).

## Start with direct comparisons

At each start from zero through n-m, compare the whole pattern until a mismatch or completion. Every possible match start is considered in increasing order, so the first complete match is the earliest. This is easy to debug and works well as a small-input reference. It can repeat almost m comparisons at each of n-m+1 starts. The [brute-force guide](../../patterns/substring-brute-force.md) includes the exact code and a worst-case family.

## KMP remembers a matched border

A mismatch after several matches does not erase that knowledge. The prefix function tells me the longest proper prefix that is also a suffix of the matched pattern prefix. Only such a border can remain matched at a later start. I follow these border lengths without moving the text cursor backward. This gives deterministic O(n+m) time with O(m) auxiliary space. The [KMP guide](../../patterns/kmp-border-search.md) proves both the fallback and the amortized bound.

```java
    public static int kmp(String text, String pattern) {
        validate(text, pattern);
        if (pattern.isEmpty()) return 0;
        if (pattern.length() > text.length()) return -1;
        int[] pi = prefixFunction(pattern);
        int matched = 0;
        for (int i = 0; i < text.length(); i++) {
            while (matched > 0 && text.charAt(i) != pattern.charAt(matched))
                matched = pi[matched - 1];
            if (text.charAt(i) == pattern.charAt(matched)) matched++;
            if (matched == pattern.length()) return i - matched + 1;
        }
        return -1;
    }
```

The complete [library](../src/main/java/atlas/strings/SubstringSearch.java) contains validation, prefix construction and all four approaches. The [adapter](../src/main/java/atlas/strings/SubstringSearchJudge.java) exposes `strStr`; it does not contain an uncompiled second algorithm.

## Z remembers an equal prefix interval

Build an integer sequence consisting of the pattern, a minus-one separator and the text. A Z value at a text position counts agreement with the start of the joined sequence. A value at least m proves a match. Minus one cannot be any UTF-16 char, so input containing `#`, zero or any other delimiter is safe. The code uses checked length arithmetic before allocation. Even a valid length can exceed available memory. The [Z guide](../../patterns/z-box-substring-search.md) shows the half-open box invariant and why copied values must be capped.

## Rabin-Karp filters, then verifies

A rolling polynomial hash updates a fixed-width candidate using its outgoing and incoming units. Different strings can have equal hashes, so this implementation compares actual units before returning. Its answer is exact, but its worst-case runtime is not guaranteed linear. With c equal-hash candidates, time is O(n+m+cm), O(nm) in the worst case. It needs O(1) auxiliary search space. The [hash guide](../../patterns/verified-rabin-karp.md) includes a forced collision that must be rejected.

## Trace, test and practise

The [worked trace](../../worked-examples/substring-border-and-hash-trace.md) follows KMP fallback and contrasts Z and rolling hashes on concrete input. The [practice page](../../problem-sets/substring-search-practice.md) has verified Easy 28, Medium 686 and Hard 214, with increasing hints and original solutions. No personal solve or online acceptance is claimed.

Run `mvn -pl 05-strings -am test` and `java -cp 05-strings/target/classes atlas.strings.SubstringSearchDemo`. The demo prints four lines containing `2`, then `[0, 0, 1, 2, 3, 0]` and `[0, 0, 3, 0, 1, 0]`. Tests compare search methods with Java `indexOf`, while independent direct loops check prefix and Z definitions. A tiny modulus forces hash collisions rather than merely hoping random input finds one.

## Edges, mistakes and interview checks

An empty pattern needs a decision before indexing it. Check n-m rather than adding start+m in a loop bound. Do not reset KMP to zero after every mismatch, use a real border. Do not use an arbitrary character separator for unrestricted char input. Do not report a hash match as a string match. Do not promise O(1) space for the joined Z construction or O(n) worst-case exact verified Rabin-Karp.

Why can a frequency window accept `ab` against `ba` incorrectly? It ignores order. Why does KMP not miss a start between fallback positions? Such a start would require a border the prefix chain enumerates. What does Z's right endpoint mean? The first excluded unit. Does a fixed large modulus eliminate collisions? No. Which method would I use for a single short pattern? Often the simplest direct/library search unless I need the linear-time guarantee or am studying the pattern. Which methods suit many patterns? These single-pattern implementations do not replace a multi-pattern trie/automaton.

Only source row 05.12 is covered here. Later substring, subsequence and advanced string rows remain separate unfinished inventory entries.
