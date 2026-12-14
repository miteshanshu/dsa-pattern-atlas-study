# Common-prefix Vertical Scanning

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## One position must satisfy every input

Use this pattern when all outputs must begin at index zero and share the same unit at every accepted position. Instead of finding separate prefixes and merging them, test a whole column. The first failed column gives a global stopping point. [Longest Common Prefix](../05-strings/notes/15-longest-common-prefix.md) supplies the full contract, baseline and runnable project.

Before column c, the invariant is that every word starts with `first[0,c)`. If every word has the same next unit, the invariant extends to c+1. If a word is shorter or differs, every candidate longer than c includes a failed position. Therefore c is maximal. Reaching the first word's end is also final because an answer cannot be longer than any input word.

![Diagram: Common-prefix Vertical Scanning](../05-strings/diagrams/common-prefix-vertical-scanning.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Validate every word"] --> B["Choose column c"]
 B --> C["Check word lengths before reading c"]
 C --> D{"All words contain the same unit?"}
 D -->|yes| E["Accept c and advance"]
 E --> B
 D -->|no| F["Return first prefix ending before c"]
```

</details>

[Editable source](../05-strings/diagrams/common-prefix-vertical-scanning.mmd).

## Template implementation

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

The method belongs to [CommonPrefixes](../05-strings/src/main/java/atlas/strings/CommonPrefixes.java), which owns validation. Empty arrays and words are handled there. The null prepass means early disagreement never hides a later null element.

For `interview`, `internet`, `internal`, columns 0 through 4 spell `inter`. At column 5, v differs from n, so return `inter`. Do not continue just because two later columns happen to match. In `ab` and `a`, column 1 is missing from the shorter word. Checking its length first avoids an out-of-bounds read.

With N words and maximum length L, a simple worst-case bound is O(N(L+1)) time including validation. Total inspected input units are at most S, so O(N+S) is another bound. Auxiliary storage is constant excluding the O(p) result. A single word causes this version to scan the entire word, while [horizontal scanning](../comparisons/common-prefix-scan-sort-trie.md) can keep its whole initial limit immediately.

Typical clues are 'all strings', 'common beginning' and one answer for the whole collection. A fixed target prefix can be checked directly instead. A prefix only among a selected subset is a different problem. Case-insensitive or Unicode-normalized matching needs a specified transformation and index contract before using this template.

Revision questions: Why is there no left pointer? Because the start is fixed at zero. Why not use LCS? Because skipping units is forbidden. Why validate all words before stopping? Because this library promises to reject every null-bearing input. [Practice and tests](../problem-sets/longest-common-prefix-practice.md) include empty strings, short words and surrogate boundaries.
