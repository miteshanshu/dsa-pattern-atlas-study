# String Segmentation

[Strings chapter](../README.md) | [Repository root](../../README.md)

![Diagram: Boundary graph for abcd and the greedy trap](../../05-strings/diagrams/23-string-segmentation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["abcd: start at boundary 0"] -->|abc| B["Boundary 3: remaining d fails"]
 A -->|ab| C["Boundary 2: remaining cd"]
 C -->|cd| D["Boundary 4: complete"]
 B --> E["Greedy first choice is not a proof"]
```

</details>

## Ask where a word can end

String segmentation means cutting a string into consecutive pieces that belong to a dictionary. Every character must be covered for Word Break. Words may be reused. Their order in the dictionary does not matter, but their order in the source does. This is not subsequence matching, anagram checking or a search for a single substring.

I start by putting a boundary before the first character and after every character. A dictionary match `s[from..to)` becomes a forward edge from boundary `from` to boundary `to`. The question is whether boundary zero can reach boundary `n`. This turns a sentence-like question into a finite state problem. Empty dictionary words are excluded, so every edge moves forward.

Read [Substring Search](12-substring-search.md) for exact matching, [Subsequence Checking](13-subsequence-checking.md) for order with gaps, and [String Transformation](22-string-transformation.md) for operation-specific contracts. The [DP pattern](../../patterns/word-break-boundary-dp.md) and [Trie pattern](../../patterns/segmentation-trie-edges.md) explain the two exact source mappings separately. This row does not complete the later Edit Distance row or a later general Trie entry.

## Why local word choices fail

Take `abcd` with dictionary `abc, ab, cd`. Choosing the longest first gives `abc`, then gets stuck at `d`. The valid split is `ab | cd`. Choosing the shortest is not a fix. With `a, ab, cd`, taking `a` gets stuck at `b`, while the same valid split still exists. A prefix match tells me that one edge exists. It does not prove that its destination reaches the end.

The direct search tries every matching word at each current boundary. If any resulting suffix succeeds, that call succeeds. The empty suffix is success. Since words are nonempty, remaining length decreases. This proves termination, but the same failed suffix can be searched many times. With several all-`a` words and a final unmatched `b`, no early successful answer saves the repeated work.

The library keeps this baseline as `canBreakBrute`, limited to 16 source characters. After dictionary deduplication, a path corresponds to increasing cut positions. There are at most `2^(n-1)` complete cut arrangements for nonempty input. A deliberately loose bound is `O(2^n D L)` time for scanning up to `D` words of maximum length `L` at each visited state. Stack depth is at most `n+1`. The bound of 16 limits educational work. It is not a portable statement about Java stack capacity.

## Word Break DP keeps reachable prefixes

Let `reachable[i]` mean that the first `i` characters can be segmented completely. Set `reachable[0]=true`. From each reachable boundary, try every dictionary word. A matching word of length `k` makes `reachable[i+k]=true`. Unreachable boundaries cannot start a valid next word and are skipped.

For `leetcode` with `leet, code`, the reachable boundaries begin as just `{0}`. Matching `leet` at zero adds four. Boundary four matches `code` and adds eight. No other boundary needs to be reachable. Checking only the last word would miss the requirement that everything before it is already covered.

The invariant is that every marked boundary has a valid path from zero. Initially the empty path proves it. A transition appends one whole matching word, so it preserves validity. Conversely, any valid segmentation has a last word beginning at a smaller boundary. That boundary is processed first, and its transition marks this endpoint. Induction on the endpoint gives completeness. Returning `reachable[n]` therefore answers exactly the original question.

`canBreakWords` uses `startsWith(word, from)`. It does not allocate a new substring for each test. If the word does not fit in the remaining source, that test is false. For `n` source units, `D` dictionary entries and maximum word length `L`, worst-case matching work is `O(n D L)`. Duplicate words repeat tests but do not change the answer. The reachable table costs `O(n)` space, and the validated dictionary snapshot costs `O(D)` references. Validation also reads every input character.

## Trie generates the same edges differently

A Trie shares dictionary prefixes. Starting at one reachable source boundary, follow source characters down the Trie. A missing child means no longer word can match that source prefix. Stop that walk. A terminal node means a word ends here, so record its endpoint as reachable. Then keep walking. A terminal may also have children.

With `a, ab, cd`, the node for `a` is terminal and has child `b`. Stopping at the first terminal would miss `ab` and incorrectly reject `abcd`. Equally, finding a Trie path for `ab` is not enough if only `abc` is a dictionary word. The ending node must be terminal.

The implementation records one predecessor per reachable boundary. `previous[0]=0` marks the empty path. Every other entry starts at `-1`. A terminal match from a reachable `from` stores that boundary only if the destination has no predecessor yet. Boolean reachability does not require replacing an earlier valid path. Following predecessors from `n` to zero produces one split. Reverse its word list to recover source order. Since every stored edge advances, reconstruction cannot cycle.

This witness is not promised to use the fewest words or be lexicographically first. Those are different objectives. For the empty source, it returns `possible=true` with no words. For an impossible source it returns `possible=false` with no words. The flag distinguishes these cases, and the returned list is immutable.

## A different objective changes the recurrence

[Extra Characters in a String](https://leetcode.com/problems/extra-characters-in-a-string/) permits uncovered characters and asks for the minimum count. Boolean reachability cannot express that cost. Let `best[i]` be the fewest extra characters in suffix `s[i..n)`, with `best[n]=0`.

At `i`, either skip one character, costing `1+best[i+1]`, or take any dictionary word ending at boundary `j`, costing `best[j]`. Take the minimum. Fill indices from right to left so every needed suffix answer already exists. Trie walks still generate word edges, but no Boolean reachable-prefix check belongs here. Every suffix has a feasible fallback through skips.

For `leetscode`, consuming `leet` reaches boundary four. Skipping its `s` costs one. Consuming `code` then costs zero more. Taking no words is always feasible with cost `n`, so the answer lies between zero and `n`. A zero minimum is equivalent to Word Break success under the same input contract. The tests check that relationship against independent partition enumeration.

## Runnable Java and its boundaries

[StringSegmentation](../src/main/java/atlas/strings/StringSegmentation.java) contains the bounded baseline, dictionary-scanning DP, Trie reachability, witness reconstruction and minimum-extra DP. [Checked problem adapters](../src/main/java/atlas/strings/StringSegmentationJudge.java) apply the separate official limits. [Demo](../src/main/java/atlas/strings/StringSegmentationDemo.java) and [tests](../src/test/java/atlas/strings/StringSegmentationTest.java) are compiled sources, separate from these notes.

The general library accepts only lowercase ASCII `a..z`, source length `0..1000`, at most 1000 dictionary entries, and word lengths `1..100`. An empty dictionary is allowed. Duplicates are allowed. Nulls fail with `NullPointerException`; unsupported characters, empty words and size violations fail with `IllegalArgumentException`. It validates every dictionary entry before returning an early answer, including for an empty source. Caller inputs are not changed.

These limits make the fixed 26-child Trie and work budget explicit. This is not arbitrary Unicode tokenisation. A code-point Trie or language-aware segmenter needs a different contract. The official 139 adapter accepts source `1..300`, dictionary `1..1000`, distinct words `1..20`. The official 2707 adapter accepts source `1..50`, dictionary `1..50`, distinct words `1..50`. Both official problems require lowercase English letters.

Run `mvn -pl 05-strings -am test`, then `java -cp 05-strings/target/classes atlas.strings.StringSegmentationDemo`. Ordinary online-judge solutions for [139](../judge/segmentation-word-break/Solution.java) and [2707](../judge/segmentation-extra-characters/Solution.java) have no project dependency and are compiled separately during validation.

## Count the actual work

Let `S` be the total dictionary length and `L` its longest word. A fixed-alphabet Trie has at most `S+1` nodes. Construction costs `O(S+D)` time and `O(S+D)` storage including the dictionary snapshot. Each source start follows at most `min(L,n-from)` characters. A terminal records a match; only a missing child or source end stops the walk. Both Trie DP methods therefore cost `O(n min(L,n)+S+D+n)` time and `O(S+D+n)` auxiliary space. The `n` term matters when the dictionary is empty. Witness strings together copy at most `n` characters; the returned result also occupies `O(n)` space.

A missing root edge can make a particular walk constant time. It does not remove the worst case. For strings and dictionaries with long shared prefixes, many starts walk the full permitted length. The [comparison](../../comparisons/segmentation-dp-vs-trie.md) separates this edge-generation cost from the DP state count. A Trie does not replace dynamic programming here.

## Edges, mistakes and revision

Empty input succeeds for the library's zero-word segmentation, but is outside both official problems. A nonempty source and empty dictionary fail Word Break and leave every source character extra. Reusing `apple` in `applepenapple` is allowed; removing it from the dictionary after one match changes the problem. Words are matched in source order, not sorted into any preferred order.

Common bugs are treating an unmarked prefix as usable, accepting every Trie prefix as a word, stopping at the first terminal, using a greedy word choice, allowing empty words in recursive search, or using the minimum-extra recurrence while claiming full coverage. A HashSet approach is valid too, but allocating and hashing every substring has character-processing cost. Do not call it quadratic without accounting for those operations.

The [boundary trace](../../worked-examples/segmentation-boundary-trace.md) follows both a greedy failure and a successful reconstruction. [Practice](../../problem-sets/string-segmentation-practice.md) gives verified statements, increasing hints and separate original solutions. For revision, I should be able to explain the meaning of boundary zero, why only marked prefixes generate reachability edges, why a terminal can still continue, and why a witness does not optimise word count.

## Interview checks

**Why is position enough as state?** The dictionary is reusable and does not change. Once a prefix is covered, future choices depend only on the remaining suffix, not the words used before it. A bounded-use dictionary would require more state.

**Does a Trie solve Word Break by itself?** No. It identifies matching dictionary words from a chosen start. Reachability still decides which starts belong to a valid complete prefix.

**How would I count segmentations?** Replace Boolean reachability with a count and add counts along every word edge, with one empty-prefix way. Decide duplicate-word semantics and overflow policy first. This lesson does not implement that different API.

**Can a sliding window solve this directly?** General dictionary concatenation does not give a simple monotone frequency constraint. Extending a prefix can create or destroy a dictionary match. Boundary DP fits the reusable suffix states; an ordinary shrink-until-valid window does not prove full segmentation.
