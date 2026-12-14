# Word Break DP at boundaries

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

![Diagram: Prefix reachability transitions](../05-strings/diagrams/segmentation-boundary-dp.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["reachable 0 is true"] --> B["Process source starts left to right"]
 B --> C{"This prefix reachable?"}
 C -->|No| D["Skip this start"]
 C -->|Yes| E["Test every dictionary word"]
 E --> F["Exact match marks its endpoint"]
 F --> G["Answer is reachable n"]
```

</details>

## Recognise reusable suffix decisions

A prompt asks whether a whole string can be cut into dictionary words, with words reusable. After a valid prefix ends, its internal cuts do not affect what words can follow. I can merge all paths that reach the same boundary. This is the repeated work removed from exhaustive search.

The state `reachable[i]` means that `s[0..i)` is covered. It does not mean character `i` belongs to some word somewhere. Boundary `n` is a real state even though there is no source character there. Allocate `n+1` cells. Set boundary zero true, since a first word must be allowed to start before any characters have been covered.

From a marked start, every exact dictionary match creates an edge to its endpoint. Ends are strictly larger because words are nonempty. Processing starts in increasing order is a topological order of the boundary graph. A discovered endpoint has not yet been passed over. This is why one forward pass over starts is sufficient.

## Invariant and proof

Before start `i` is processed, every valid path ending at a boundary at most `i` has been represented. If `i` is unmarked, it cannot begin the next word of a full-prefix segmentation. If it is marked, appending each matching word gives a valid path to its endpoint. No invalid path is introduced because every added edge is a whole dictionary match.

For completeness, take any valid segmentation of a prefix ending at `j`. Its last edge begins at some `i<j`. By induction, `i` is marked before it is processed. The matching last word then marks `j`. This proves both directions without assuming a particular greedy choice of words.

For `abcd` with `abc, ab, cd`, processing zero marks boundaries three and two. Boundary two adds four through `cd`. Boundary three has no outgoing word. The failed `abc` branch cannot cancel the valid branch. Only a Boolean OR combines these choices.

## Template context

The exact helper below is taken from the runnable library. Validation and accepted inputs are in the [main lesson](../05-strings/notes/23-string-segmentation.md).

## Template implementation

```java
    public static boolean canBreakWords(String s, List<String> dictionary) {
        List<String> words = validate(s, dictionary);
        boolean[] reachable = new boolean[s.length() + 1];
        reachable[0] = true;
        for (int from = 0; from < s.length(); from++) {
            if (!reachable[from]) continue;
            for (String word : words)
                if (s.startsWith(word, from)) reachable[from + word.length()] = true;
        }
        return reachable[s.length()];
    }
```

Each `startsWith` comparison can inspect up to `L` characters. With `D` entries, this gives `O(n D L)` matching time and `O(n+D)` auxiliary references/tables after reading all input. It avoids candidate substring allocation, but does not make each word comparison constant time.

The [exhaustive baseline](../05-strings/src/main/java/atlas/strings/StringSegmentation.java) recursively tries matching words and returns at the empty suffix. It repeats equivalent suffix states. Memoising the starting position removes that repetition too, but introduces a call chain. Iterative DP needs no such chain. The provided baseline is limited to length 16 and deduplicates its dictionary first.

## Variants and failure conditions

For one witness, save a predecessor when a boundary is first reached. For minimum number of words, store distances and compare candidate counts. For counting splits, add ways along all edges, with one way at boundary zero. These objectives cannot all use the same update. A first predecessor is valid for feasibility but is not a proof of a minimum-word answer.

This state is insufficient if each dictionary word may be used once, if adjacent words have compatibility rules, or if a cost depends on the previous word. Earlier choices then affect the remaining problem. Add the required information to state or choose a different model. Do not apply this API to space-separated input without deciding whether spaces are characters, separators or removable data.

A [Trie](segmentation-trie-edges.md) improves how matching edges are discovered when many dictionary words share prefixes. A HashSet can test candidates by endpoint, but each candidate must still be constructed or compared somehow. Exact substring search finds one pattern occurrence; it does not enforce complete coverage by a sequence of words.

## Practice and revision

[Word Break](https://leetcode.com/problems/word-break/) practises this exact Boolean state. [Extra Characters in a String](https://leetcode.com/problems/extra-characters-in-a-string/) changes the aggregation to minimum cost with skip edges. Follow the [practice explanations](../problem-sets/string-segmentation-practice.md) before reading the independent judge code.

When debugging, print the marked boundaries rather than individual characters. Check zero, the final boundary, word-length endpoints and an impossible suffix. For an empty source, the library accepts the empty path. For a nonempty source and no words, no edge leaves zero. An empty word would break the strictly forward graph model and is rejected.
