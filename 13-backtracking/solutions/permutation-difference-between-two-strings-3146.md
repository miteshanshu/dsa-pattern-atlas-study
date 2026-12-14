# 3146 Permutation Difference between Two Strings

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

The input is two strings of at most twenty six lower case letters, each letter appears once in the first, and the second is an arrangement of the first. The answer is the sum, over every letter, of the distance between its position in the first string and its position in the second.

![Diagram: Where each letter sits](../diagrams/unique-permutations-solution-3146.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the second string"] --> B["Record each letter position"]
 B --> C["Read the first string"]
 C --> D["Add the distance"] --> E
 E["Sum over all letters"]
```

</details>

## Approach

One pass over the second string records the position of every letter in an array of twenty six slots. One pass over the first string adds the absolute difference between the position the letter has there and the position it has in the second string. The two arrangements are the same letters, so every lookup finds a position and no letter is missed.

```java
class Solution { public int findPermutationDifference(String s, String t) { int[] at = new int[26]; for (int i = 0; i < t.length(); i++) { at[t.charAt(i) - 'a'] = i; } int total = 0; for (int i = 0; i < s.length(); i++) { total += Math.abs(i - at[s.charAt(i) - 'a']); } return total; } }
```

## Cost

Two passes over the strings, so the work is linear in the length, and the memory is twenty six positions. At twenty six letters the pass is trivial.

## What the tests check

The official case of abc against bac, the case where both strings agree, a four letter case, a single letter, a rejected null and a rejected pair of different lengths, and 200 random arrangements compared with a search that looks up each position in the other string. The practice page says the whole method is two passes over positions.
