# Longest Common Prefix

[Strings](../README.md) | [Repository root](../../README.md)

## Keep the beginning that every string shares

`flower`, `flow` and `flight` all begin with `fl`. They do not all begin with `flo`. That first disagreement settles the answer. I am looking for a prefix, so I cannot skip the disagreeing position and continue later. The earlier [LCS lesson](14-longest-common-subsequence.md) allows gaps. This problem does not. A common substring can start elsewhere, which is also a different question.

The source maps this row to Vertical Scanning, Sorting and Trie. Each approach gets a [scanning guide](../../patterns/common-prefix-vertical-scanning.md), [sorted-extremes guide](../../patterns/common-prefix-sorted-extremes.md) and [trie guide](../../patterns/common-prefix-trie-chain.md). The [comparison](../../comparisons/common-prefix-scan-sort-trie.md) explains why a trie is usually extra work for one answer, even though it is a valid way to solve the problem.

## Prerequisites and input contract

Read [string traversal](01-string-traversal.md), the [sorting and hashing learning map](../../README.md). The trie guide introduces its nodes here, without assuming the later Trie topic is complete.

[CommonPrefixes](../src/main/java/atlas/strings/CommonPrefixes.java) takes a non-null `String[]` whose elements are non-null. An empty array returns the empty string by our library convention. One string returns that whole string. An empty word forces an empty answer. Null elements throw NullPointerException even if another word is empty or a mismatch could be found earlier. All words are validated first. The array and strings are not changed.

The library compares Java UTF-16 code units exactly. It does not ignore case, normalize accents or group visible characters. Two emoji may share a high surrogate but differ in the low surrogate, so a returned prefix can end in an isolated surrogate. This is the stated code-unit contract, not a promise of a display-safe result. Official Easy 14 uses lowercase English letters and avoids that distinction.

## Baseline and a smaller repeated question

A direct baseline tries every prefix of the first word and tests `startsWith` against every word. A length-k candidate can take O(k) comparisons per word. Trying all lengths through L gives O(N(L+1)²) worst-case time including empty-input checks, plus the work of copying candidates. It is correct because every possible answer is one of those prefixes. Tests use this deliberately different candidate oracle only on small inputs.

Horizontal scanning is a simpler improvement. Keep a length limit into the first string. Compare each next word only up to that limit and shrink the limit to the matching part. After each word, the retained prefix is exactly the common prefix of everything processed so far. Once the limit is zero, no later word can make it longer. Validation still checks every input element before this early exit. The implementation does not repeatedly allocate and trim substrings.

```java
    public static String horizontal(String[] words) {
        validate(words);
        if (words.length == 0) return "";
        String first = words[0];
        int limit = first.length();
        for (int row = 1; row < words.length && limit != 0; row++) {
            limit = Math.min(limit, words[row].length());
            int common = 0;
            while (common < limit && first.charAt(common) == words[row].charAt(common)) common++;
            limit = common;
        }
        return first.substring(0, limit);
    }
```

## Scan columns when a mismatch should stop all work

For each column in the first word, check that every other word has the column and contains the same unit. If all agree, extend the accepted prefix by one. If any word ends or disagrees, stop. Every earlier column has already passed every word; this column fails, so no longer prefix is possible.

![Diagram: Longest Common Prefix](../diagrams/15-longest-common-prefix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["flower, flow, flight"] --> B["Column 0: f in all words"]
 B --> C["Column 1: l in all words"]
 C --> D["Column 2: o, o, i"]
 D --> E["First mismatch ends the common prefix"]
 E --> F["Return fl; later matches cannot repair column 2"]
```

</details>

[Editable source](../diagrams/15-longest-common-prefix.mmd).

```java
    public static String vertical(String[] words) {
        validate(words);
        if (words.length == 0) return "";
        String first = words[0];
        for (int column = 0; column < first.length(); column++) {
            char expected = first.charAt(column);
            for (int row = 1; row < words.length; row++)
                if (column == words[row].length() || words[row].charAt(column) != expected)
                    return first.substring(0, column);
        }
        return first;
    }
```

For the example, f passes three words, then l passes three words. At column 2, the first two words have o and `flight` has i. Return `first.substring(0,2)`, which is `fl`. See the [complete trace](../../worked-examples/common-prefix-three-approaches.md) for the same data under sorting and trie construction.

## Choose a representation for the actual workload

Sorting a copy puts all words between a lexical minimum and maximum. Their common prefix is shared by everything in between. Compare those extremes after sorting. Sorting the original array would change caller order, so this implementation clones it. It uses Java's exact String ordering, consistent with the code units being compared.

A trie stores an edge for each next unit. Insert every whole word and mark its terminal node. Walk from the root while there is exactly one child and the current node is not terminal. A branch means words disagree. A terminal means some word already ends. Both conditions stop extension. Duplicates do not create branches, but terminal markers are still required.

## Cost and limits

Let N be the number of words, L the maximum length, S their total length, p the returned prefix length and k the first word's length. Validation takes O(N). Horizontal scanning uses O(N + S) time and O(1) working storage beyond the returned O(p) string. Vertical scanning takes O(N(k+1)) as a simple bound, and O(N + S) is also an upper bound on actual checks: each visited code unit is in an input word. Both can stop early after validation. One long word still makes the vertical version scan its k units; horizontal returns it without comparisons after validation.

Sorting has O(N log N) comparisons in the worst case for N >= 2. Each String comparison may read O(L) units. A safe overall bound is O(N + N L log N + L), with O(N) reference storage for the copy and sort workspace, plus O(p) output. It does not become O(N log N) character work merely because sorting counts comparisons.

Trie construction has expected O(N + S) time with hash-map children. Walking the answer takes O(p); nodes and edges need O(S + 1) storage, and the output needs O(p). The expected qualifier comes from map operations. This is not a hard constant-time guarantee for every hash-table state. Empty strings cost no edges but still cost validation and a terminal mark. Every method can be limited by available memory for large inputs.

## Mistakes, practice and revision

Do not confuse prefix with subsequence. Check length before `charAt`. A trie must stop at terminals, even with one child. Sorting must use a clone if original order matters. Do not lowercase inputs without a requirement. Checking the first two original words is insufficient; the extremes argument requires an ordering covering every word.

[Practice](../../problem-sets/longest-common-prefix-practice.md) verifies Easy 14 and includes original hints, solution and an isolated ordinary judge. No Medium or Hard problem is attached just to fill a difficulty label. The harder follow-up is to design a reusable dictionary index with insertions and removals; that is not claimed as implemented here.

Revision check: accepted positions must match every word, a missing position is a mismatch, sorting needs lexical extremes, and trie walking needs both the single-child and nonterminal conditions. For an interview, explain why a mismatch cannot be repaired later. The answer is that a prefix contains every earlier position, so it cannot jump over that mismatch. If asked whether sorting helps one query, I would compare its extra order and storage work with a direct scan first.
