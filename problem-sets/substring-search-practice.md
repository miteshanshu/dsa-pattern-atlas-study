# Substring Search Practice

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Three verified problems, three distinct questions

The official problem statements and Java signatures were checked on 24 November 2026. The hints, reductions, proofs and implementations here are original. The native problem bodies are retained in research evidence. Local compilation and official-example checks are not online acceptance claims or personal solve claims.

### Easy 28, Find the Index of the First Occurrence in a String

[Official problem](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/) asks for the first exact occurrence or minus one. Both inputs are nonempty lowercase strings of length at most 10000. Start with direct comparison, then identify repeated-prefix comparisons and use KMP. All four search approaches in the [source note](../05-strings/notes/12-substring-search.md) solve this same contract.

Hints in order: first enumerate every valid start. Then keep the length already matched. Finally use the pattern's proper-border chain to retry a mismatching unit without moving the text cursor backward.

The [KMP proof](../patterns/kmp-border-search.md) and [trace](../worked-examples/substring-border-and-hash-trace.md) explain the solution. The compiled [judge adapter](../05-strings/src/main/java/atlas/strings/SubstringSearchJudge.java) delegates to the actual tested implementation. `sadbutsad`,`sad` returns 0 and `leetcode`,`leeto` returns minus one. Library empty and UTF-16 extensions are not official 28 constraints.

### Medium 686, Repeated String Match

[Official problem](https://leetcode.com/problems/repeated-string-match/) asks for the minimum copies of a nonempty lowercase string a that contain nonempty b. Each length is at most 10000. A frequency test cannot detect where b crosses copy boundaries.

Hints in order: imagine the infinite repetition of a. Any first match start has an equivalent start in the first copy of a. Search only enough virtual units to finish a pattern beginning at its final possible first-copy offset.

A start modulo |a| lies in [0,|a|). Such a match of length |b| finishes after at most |a|+|b|-1 virtual units have been consumed. Scan exactly that many units at most, with unit i read from a[i modulo |a|]. KMP works unchanged on this virtual stream. If the first complete match ends at virtual offset i, the minimum copies covering it are ceil((i+1)/|a|). Earlier ends cannot need more copies than later ones, so first-match return minimizes copies. If no match is found by the bound, every possible starting residue has been ruled out.

![Diagram: Substring Search Practice](../05-strings/diagrams/substring-periodic-reduction.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Repeat abcd as a virtual stream] --> B[Look for cdabcdab starting in first four offsets]
 B --> C[Match begins at offset two]
 C --> D[Eight units finish at offset nine]
 D --> E[Ten consumed units need three copies]
 E --> F[No repeated text allocation is required]

```

</details>

[Editable source](../05-strings/diagrams/substring-periodic-reduction.mmd).

```java
    public static int repeatedStringMatch(String a, String b) {
        lowercase(a); lowercase(b);
        if (a.isEmpty() || b.isEmpty()) throw new IllegalArgumentException("nonempty inputs required");
        int[] pi = SubstringSearch.prefixFunction(b);
        int matched = 0;
        long limit = (long)a.length() + b.length() - 1;
        for (long i = 0; i < limit; i++) {
            char c = a.charAt((int)(i % a.length()));
            while (matched > 0 && c != b.charAt(matched)) matched = pi[matched - 1];
            if (c == b.charAt(matched)) matched++;
            if (matched == b.length()) return Math.toIntExact((i + 1 + a.length() - 1) / a.length());
        }
        return -1;
    }
```

For a=`abcd`, b=`cdabcdab`, the match begins at virtual offset 2 and ends at 9. Ten consumed units require ceil(10/4)=3 copies. For a=`a`, b=`aa`, two copies suffice. The method validates lowercase input and rejects empty inputs to keep the official nonempty contract. Long cursor arithmetic prevents |a|+|b| from overflowing an int. The result is checked before narrowing.

Validation costs O(|a|+|b|), the virtual scan costs O(|a|+|b|), and the prefix table uses O(|b|) space. It does not allocate repeated copies. A materialized baseline repeatedly appends a and calls direct search up to ceil(|b|/|a|)+1 copies. The independent tests use small materialized strings and `contains`, not the same virtual KMP loop.

### Hard 214, Shortest Palindrome

[Official problem](https://leetcode.com/problems/shortest-palindrome/) allows adding characters only at the front. Input is lowercase and may be empty, with length at most 50000. The objective is not the longest palindrome anywhere in the string.

Hints in order: preserve the longest palindromic prefix. Reverse only the suffix after that prefix and prepend it. Find that prefix length by matching the original prefix against the end of the reversed input.

Let the longest palindromic prefix have length L, so s=P+Q with palindrome P. Prepending reverse(Q) gives reverse(Q)+P+Q, a palindrome. To show minimality, suppose k<n characters are prepended. Symmetry forces the first n-k original units to be a palindrome, so n-k<=L and k>=n-L. A construction requiring n-L additions therefore meets the lower bound. Adding at least n is never better than this construction.

Process reverse(s) as virtual text with s as the KMP pattern. The final matched length is the longest original prefix equal to a suffix of reverse(s), which is reverse of that same-length original prefix. It is therefore exactly the longest palindromic prefix. A full length-n match can only occur at the final virtual unit, so this first-prefix-state loop cannot read pattern[n] on another iteration. This argument depends on scanning exactly n units, unlike arbitrary continued matching after a full match.

```java
    public static String shortestPalindrome(String s) {
        lowercase(s);
        if (s.isEmpty()) return s;
        int[] pi = SubstringSearch.prefixFunction(s);
        int matched = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            char c = s.charAt(i);
            while (matched > 0 && c != s.charAt(matched)) matched = pi[matched - 1];
            if (c == s.charAt(matched)) matched++;
        }
        int size = Math.addExact(s.length(), s.length() - matched);
        StringBuilder out = new StringBuilder(size);
        for (int i = s.length() - 1; i >= matched; i--) out.append(s.charAt(i));
        return out.append(s).toString();
    }
```

For `aacecaaa`, the longest palindromic prefix is `aacecaa`, length 7; reverse the final a and prepend it, giving `aaacecaaa`. For `abcd`, L=1, so prepend `dcb`, giving `dcbabcd`. Empty input returns empty. Lowercase validation deliberately rejects surrogate/nonletter input, avoiding any implied code-point palindrome contract.

Prefix construction, reverse-stream scan and output construction each cost O(n). The prefix table and output use O(n) space. Checked output capacity arithmetic prevents silent integer wrapping, though allocation can still fail. A direct reference tests every candidate prefix for palindromicity from longest downward, O(n²) worst case, then reverses the remaining suffix. Tests use that direct reference for all binary strings through length twelve.

## Run and review

Both reductions are in [SubstringReductions.java](../05-strings/src/main/java/atlas/strings/SubstringReductions.java), with [independent exhaustive tests](../05-strings/src/test/java/atlas/strings/SubstringReductionsTest.java). The search [tests](../05-strings/src/test/java/atlas/strings/SubstringSearchTest.java) separately cover all four exact-search methods and hash collisions. Ordinary judge assemblies are separate delivery checks, not copied editorial code.

Before coding, explain why only |a| starting residues matter in 686. Then distinguish 214's longest palindromic prefix from an arbitrary longest palindromic substring. Why is adding at the end not permitted? Why must a continued KMP stream reset after a full match, while the n-unit palindrome reduction does not? Work the small examples before reading the [comparison](../comparisons/substring-search-choices.md).
