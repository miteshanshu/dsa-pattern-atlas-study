# KMP Border Search

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Recognition and central idea

I want exact single-pattern matching with a deterministic linear bound, especially when a pattern has repeated prefixes. KMP uses information from failed partial matches rather than comparing their shared overlap again. A border is a proper prefix that is also a suffix. It is about ordered equality, not a count or sorted order.

For `ababac`, the prefix function is `[0,0,1,2,3,0]`. At pattern position 4 the prefix `ababa` has longest proper border `aba`, length 3. After matching five units then failing, the next plausible matched length is 3, not 4 and not necessarily zero.

![Diagram: KMP Border Search](../05-strings/diagrams/substring-kmp-borders.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Matched prefix ababa has length five] --> B[Next text b differs from pattern c]
 B --> C[Longest proper border is aba of length three]
 C --> D[Keep text position and retry pattern position three]
 D --> E[Text b now matches pattern b]
 E --> F[Matched length becomes four]

```

</details>

[Editable source](../05-strings/diagrams/substring-kmp-borders.mmd).

## Build the prefix table

At i, begin with j=pi[i-1]. The prefix of length j already equals the suffix ending at i-1. If pattern[i] equals pattern[j], extend it. Otherwise a new candidate border must itself be a border of the existing length-j prefix, so use pi[j-1]. Repeat until a candidate extends or j becomes zero. The stored pi[i] is the longest extending candidate because the chain visits valid borders from longest to shortest. `pi[0]=0` excludes the whole one-unit prefix.

## Template implementation

```java
    public static int[] prefixFunction(String pattern) {
        Objects.requireNonNull(pattern, "pattern");
        int[] pi = new int[pattern.length()];
        for (int i = 1; i < pattern.length(); i++) {
            int j = pi[i - 1];
            while (j > 0 && pattern.charAt(i) != pattern.charAt(j)) j = pi[j - 1];
            if (pattern.charAt(i) == pattern.charAt(j)) j++;
            pi[i] = j;
        }
        return pi;
    }
```

## Search invariant and proof

Before reading the next text unit, `matched` pattern units equal the suffix of the already consumed text. On mismatch, only border lengths of that matched prefix can remain, because any surviving alignment must equate a pattern prefix with the matched block's suffix. The prefix-table chain enumerates those lengths. It skips no viable alignment and does not consume the mismatching text unit until retries finish.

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

A complete match ending at i begins at i-m+1. Scanning text left to right means no later discovered match has an earlier end; fixed m makes the first success earliest. The method returns immediately at matched=m, so the next iteration cannot read pattern[m]. An all-occurrences variant must instead report and set matched=pi[m-1], preserving overlaps. Do not copy the immediate-return method into that variant without this change.

## Trace and complexity

For `abababac` against `ababac`, the first five text units grow matched to 5. At i=5, b mismatches c. Fallback changes matched from 5 to pi[4]=3; b now matches pattern[3], so matched becomes 4. The next a makes 5 and final c makes 6, returning 2. The [trace page](../worked-examples/substring-border-and-hash-trace.md) lists every state.

In prefix construction j increases at most once per input position. Every fallback strictly decreases j, so total decreases cannot exceed prior increases. The same accounting applies to the search's matched length. Total time is O(m+n), not O(nm) despite the nested while loops. The prefix table costs O(m), with O(1) remaining search state. No text copy is made. Empty and longer patterns return before allocation.

## Variants, mistakes and practice

A preprocessed pattern can search many texts by retaining its prefix table, unlike this stateless convenience API that recomputes it each call. Streaming search can retain matched and a running text offset across chunks, but this library does not expose that API. Unicode normalization and grapheme matching require another representation before KMP.

Do not use pi[j] during fallback: j is a length, and pi[j-1] describes the matched prefix. Do not advance the text cursor on every mismatch or reset j to zero unnecessarily. Both discard useful overlap. Do not claim a prefix sum table is the prefix function, their meanings are unrelated.

Practise Easy 28, Medium 686 and Hard 214 through their original reductions on the [practice page](../problem-sets/substring-search-practice.md). Compare [Z boxes](z-box-substring-search.md) when the problem naturally asks about prefix agreement at every position. Be able to prove which alignments a fallback rejects, not just memorize the table loop.
