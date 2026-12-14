# Puzzle 1178: A Different Canonical Relation

[Hashing](../README.md) | [Repository root](../../README.md)

![Diagram: Puzzle 1178: A Different Canonical Relation](../diagrams/puzzle-signatures-1178.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Word letters become presence mask"] --> B["Accumulate frequency of each mask"]
 B --> C["Puzzle: required first letter plus six optional letters"]
 C --> D["Enumerate all 64 optional subsets, including zero"]
 D --> E["Lookup subset OR required mask"]
 E --> F["Sum stored word frequencies"]
```

</details>

## Statement and recognition

[Number of Valid Words for Each Puzzle 1178](https://leetcode.com/problems/number-of-valid-words-for-each-puzzle/) is Hard. A word is valid if it contains the puzzle's first letter and every letter of the word appears in the puzzle. There are up to 100000 words, each length 4 through 50, and up to 10000 puzzles, each with seven distinct lowercase letters. The exact current statement and Java starter were checked.

This is not anagram grouping. `aaab` and `abbb` differ as anagrams but have the same validity for every allowed-letter puzzle. Here it is correct to discard multiplicity inside a word. It is still wrong to discard duplicate word occurrences across the input.

## Direct baseline

For each puzzle and word, test whether the required letter occurs, then test every word character for membership in the puzzle's seven letters. This is a clear independent oracle. With W words, P puzzles and maximum word length L, it takes `O(PWL)` time because seven is fixed. It uses constant temporary membership work apart from the `O(P)` answers. At the largest constraints, repeated word scans are the work to remove.

## Compression theorem

Map each word to its 26-bit letter-presence mask. Two words with the same mask contain exactly the same letters, so they have identical validity for every puzzle. Their frequencies can share one map entry. Equal presence masks do not imply anagrams, and no such claim is needed. Retain the number of original occurrences at that mask.

A word with more than seven distinct letters cannot fit any seven-distinct-letter puzzle. Skipping it is safe. The frequency map therefore contains only masks with at most seven set bits. A mask repeated by two identical words or two different same-presence words increases its frequency twice.

## Query theorem and termination

Fix the required first-letter bit. The other six distinct puzzle letters form the optional mask. Every valid word mask contains the required bit and a subset of those six optional bits. Conversely, every mask formed as `optionalSubset | required` contains the required letter and no outside letter, so any stored word at that mask is valid.

The loop visits all 64 optional subsets exactly once using `(subset-1)&optional`, starting at the full optional mask. It processes zero before stopping. Subsets descend strictly when nonzero, so the loop terminates. Fixing the required bit makes the subset-to-word-mask mapping injective, so no frequency is counted twice. The two directions prove completeness and soundness.

## Dry run and count preservation

In the official first example, puzzle actresz has required a. The valid words are aaaa, asas, actt and access, giving 4. Their presence masks are all subsets of the puzzle and include a. The word actor contains o that is outside this puzzle, so it is not counted. The complete official output is `[1,1,3,2,4,0]`.

For words aaaa, aaaa, aaab, abbb, bbbb, abcdefgh and cccc, puzzle abcdefg counts the first four occurrences. Duplicate aaaa occurrences both count. `abcdefgh` is dropped for eight distinct letters. Puzzle bcdefgh counts only bbbb: aaab and abbb contain an outside a. This concrete distinction is checked against the direct character oracle.

## Complexity and numeric bounds

Let T be total word characters, D the number of distinct retained presence masks and P the number of puzzles. Expected time is `O(T+P*(7+64))`: each word builds its mask once, each puzzle builds its optional mask and makes 64 map lookups. Auxiliary map storage is `O(D)` and answer storage is `O(P)`. D cannot exceed W or the number of 26-bit masks with at most seven ones. Do not call it a fixed 26-entry frequency array.

The answer cannot exceed 100000, so int counts are safe under the official constraints. Letter shifts are 0 through 25. All mask arithmetic is positive and within int width. The native method assumes nonnull lowercase words and seven distinct puzzle letters; it does not promise validation or general Unicode behavior.

## Edge cases and separate scope

Process the empty optional subset to count words containing only the required letter. Keep repeated words. Test every possible required-letter position, words missing that required letter, letters outside the puzzle, all 7-letter masks, ignored 8-letter masks and repeated calls. Frequency counts must not be replaced by a Set. A per-letter count vector would preserve information irrelevant to this predicate and would not directly support the 64 subset query.

The implementation is original for this Atlas checkpoint, with a package/class-only compiled adapter. It is not imported from the independent Handbook history. This applied practice explanation does not mark a later dedicated bitmask or subset-enumeration source row complete. There is no online acceptance or personal solved claim. Return to the [comparison](../comparisons/canonical-key-and-hash-code.md) to explain exactly why a presence summary is valid here but invalid for anagrams.

## Compiled Java

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<Integer> findNumOfValidWords(String[] words, String[] puzzles) {
        Map<Integer, Integer> frequency = new HashMap<>();
        for (String word : words) {
            int mask = 0;
            for (int i = 0; i < word.length(); i++) mask |= 1 << (word.charAt(i) - 'a');
            if (Integer.bitCount(mask) <= 7) frequency.merge(mask, 1, Integer::sum);
        }
        List<Integer> answer = new ArrayList<>();
        for (String puzzle : puzzles) {
            int required = 1 << (puzzle.charAt(0) - 'a');
            int optional = 0;
            for (int i = 1; i < puzzle.length(); i++) optional |= 1 << (puzzle.charAt(i) - 'a');
            int count = 0;
            int subset = optional;
            while (true) {
                count += frequency.getOrDefault(subset | required, 0);
                if (subset == 0) break;
                subset = (subset - 1) & optional;
            }
            answer.add(count);
        }
        return answer;
    }
}
```
