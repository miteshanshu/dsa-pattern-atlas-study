# 890. Find and Replace Pattern

[Hashing](../README.md) | [Repository root](../../README.md)

## Match structure, not literal letters

[Official problem](https://leetcode.com/problems/find-and-replace-pattern/), Medium. Return the words matching a permutation of lowercase letters applied to the pattern. There are at most 50 words, each with the same length as the pattern, between 1 and 20. Any result order is allowed; this implementation preserves candidate order, including duplicate accepted occurrences.

![Diagram: 890. Find and Replace Pattern](../diagrams/pattern-890.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["pattern abb<br/>previous positions 0 0 2"] --> B["mee has 0 0 2<br/>accept candidate"]
 A --> C["ccc has 0 1 2<br/>reject at position 1"]
 B --> D["Fresh tables for next word"]
 C --> D
```

</details>

[Editable source](../diagrams/pattern-890.mmd).

Two inverse maps per candidate are a direct expected-linear solution. A pairwise equality baseline compares all position pairs in each word, using O(mn²) time for m words of length n and constant auxiliary state. Because the alphabet is explicitly lowercase English, fixed previous-position arrays avoid maps without guessing a general Unicode bound.

## Previous index plus one

The arrays store the most recent aligned index plus one. Zero means unseen. At a position, the previous indices for the word character and pattern character must be equal. If both are zero, both symbols are new. Otherwise their last occurrences must have been at the same aligned position. The [signature proof](../patterns/isomorphic-previous-occurrence.md) shows by induction that this exactly preserves the repeated-position partition.

For pattern abb, the checked prior values are 0,0,2. For mee, they are also 0,0,2, so it matches. For ccc, the second character was already seen at index 0, encoded as 1, while pattern b is new, encoded as 0. Reject at that point. Reset both arrays for every candidate, otherwise one word's symbol names would leak into another's independent bijection.

## Ordinary Java 17

```java
import java.util.ArrayList;
import java.util.List;
class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        List<String> answer = new ArrayList<>();
        for (String word : words) if (matches(word, pattern)) answer.add(word);
        return answer;
    }
    private boolean matches(String word, String pattern) {
        int[] wordLast = new int[26], patternLast = new int[26];
        for (int i = 0; i < word.length(); i++) {
            int a = word.charAt(i) - 'a', b = pattern.charAt(i) - 'a';
            if (wordLast[a] != patternLast[b]) return false;
            wordLast[a] = i + 1;
            patternLast[b] = i + 1;
        }
        return true;
    }
}
```

[Native source](../native/pattern-890/Solution.java) and [compiled adapter](../src/main/java/atlas/hashing/Pattern890.java) have identical bodies. Output references existing immutable Strings in a fresh List; the words array is not reordered or changed. The native method assumes the official same-length and lowercase contracts rather than quietly inventing invalid-input behavior.

## Costs and mistakes

Each candidate initializes two 26-entry arrays and scans n characters. Total time is O(m(n+26)), which is O(mn) under this fixed alphabet and nonempty-word contract. Auxiliary working space is O(26), plus O(r) output references for r matches. There is no need to construct all 26! permutations. Any bijection between equally sized observed subsets can extend to the unused letters, because equally many alphabet symbols remain unused on each side.

Tests include both official examples, 20000 independently checked random candidate lists, repeated matches and the maximum 50 words of length 20. The oracle compares every pair of positions, not the same last-position algorithm. Arrays with zero as a real previous index would be wrong without the plus-one convention. A table reused across candidates would also be wrong. See the [practice hints](../problem-sets/isomorphic-mapping-practice.md) before reading the full method.
