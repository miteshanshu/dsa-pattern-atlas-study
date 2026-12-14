# 854 K-Similar Strings

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

The input is two words of at most twenty lower case letters that are arrangements of each other. The answer is the fewest swaps of two letters that turn the first word into the second.

![Diagram: Fix the leftmost wrong slot](../diagrams/unique-permutations-solution-854.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start from the first word"] --> B["Find the leftmost wrong slot"]
 B --> C["Try the letters that belong there"]
 C --> D["Keep only swaps that help"]
 D --> E["Walk level by level"] --> F
 F["First level that matches is the answer"]
```

</details>

## Approach

The search walks the words that are one swap away from the start, level by level, so the first level that holds the second word is the fewest swaps. The pruning is what keeps it small: at every word, the leftmost position that still differs must be fixed by the next swap, so only the letters that belong in that position are candidates, and only those that are themselves in the wrong place. A word that has already been reached is not walked again.

```java
class Solution { public int kSimilarity(String s1, String s2) { if (s1.equals(s2)) { return 0; } java.util.Set<String> seen = new java.util.HashSet<>(); java.util.ArrayDeque<String> open = new java.util.ArrayDeque<>(); open.add(s1); seen.add(s1); int swaps = 0; while (!open.isEmpty()) { int width = open.size(); swaps++; for (int round = 0; round < width; round++) { String state = open.poll(); int first = 0; while (first < state.length() && state.charAt(first) == s2.charAt(first)) { first++; } for (int other = first + 1; other < state.length(); other++) { if (state.charAt(other) != s2.charAt(first) || state.charAt(other) == s2.charAt(other)) { continue; } char[] letters = state.toCharArray(); char held = letters[first]; letters[first] = letters[other]; letters[other] = held; String next = new String(letters); if (next.equals(s2)) { return swaps; } if (seen.add(next)) { open.add(next); } } } } return -1; } }
```

## Cost

The work is the number of words the search reaches, and the fixing rule keeps that far below every swap of every word. The memory is the reached words, which is why the class also carries a slow walk over every swap for short words, to show the difference the rule makes.

## What the tests check

The official cases of ab against ba, abc against bca and aabc against abca, the case where the words agree, a rejected pair of different lengths, a rejected pair that are not anagrams, 150 random anagram pairs of up to six letters against the slow walk over every swap, and one twelve letter case checked to stay inside its bounds. The practice page says the fixing rule is the same idea as the row's skip.
