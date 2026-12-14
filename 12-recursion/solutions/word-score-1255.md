# Solution: Maximum Score Words Formed by Letters (1255)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1255](../diagrams/generate-subsequences-solution-1255.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count the letters available"] --> B
 B["A call decides one word"] --> C
 C["Skip: best of the words after it"] --> D
 D["Keep: spend the letters"] --> E
 E["Give the letters back, take the max"]
```

</details>

## Problem and contract

[Problem 1255](https://leetcode.com/problems/maximum-score-words-formed-by-letters/) gives a list of words, a list of single letters that may repeat, and the score of every letter. Return the best score of any valid set of words that the letters can spell, where each word is used at most once and each letter once. Official examples: the words `dog`, `cat`, `dad`, `good` with the letters `a a c d d d g o o` give 23, the words `xxxz`, `ax`, `bx`, `cx` with the letters `z a b c x x x` give 27, and the word `leetcode` with the letters `l e t c o d` gives 0. Official constraints: `1 <= words.length <= 14`, `1 <= words[i].length <= 15`, `1 <= letters.length <= 100`, `score.length == 26`, `0 <= score[i] <= 10`, and lower case letters only.

## Approach

The class counts how many times each letter is available. A call decides one word. The better of two results is returned. The first is leaving the word out, which is the best of the words after it. The second is keeping it, which subtracts the counts of its letters and adds the score of the letters. If any count goes below 0 the word cannot be spelled, so the second result is 0 and the call does not go deeper. When the word can be spelled, the call adds its score to the best of the words after it. Before returning, the call adds the counts back, so the caller sees the letters it gave. At the end of the words the best is 0. The depth is at most 15.

## Native code

```java
/** Standalone solution: one call decides one word, either leaves it out or picks it when the letters left can spell it, and the call returns the best score of the words that are decided from there on. The count of each letter is spent when a word is picked and given back when the call returns. */
public final class WordScore {
    public int maxScoreWords(String[] words, char[] letters, int[] score) {
        int[] left = new int[26];
        for (char c : letters) left[c - 'a']++;
        return best(words, score, left, 0);
    }

    private int best(String[] words, int[] score, int[] left, int index) {
        if (index == words.length) return 0;
        int skip = best(words, score, left, index + 1);
        int gain = 0;
        boolean fits = true;
        for (char c : words[index].toCharArray()) {
            left[c - 'a']--;
            gain += score[c - 'a'];
            if (left[c - 'a'] < 0) fits = false;
        }
        int pick = fits ? gain + best(words, score, left, index + 1) : 0;
        for (char c : words[index].toCharArray()) left[c - 'a']++;
        return Math.max(skip, pick);
    }
}
```

## Complexity

Time O(2^w times L) for `w` words of length up to `L`: at most `2^(w + 1) - 1` calls, which is 32767 for 14 words, and each call that keeps a word walks its letters, at most 15. The examples make 15, 20 and 2 calls. Space O(w) for the calls and 26 counts.

## What was tested

The official examples above, 400 random cases of up to 14 words against a loop over masks of words, and a check that the score array is not changed, in the module tests, plus 10000 random cases from a separate harness (seed 1048). The mask loop shares the idea of choosing a subset of words with the solution, but it is a different method from the recursion, and it spells each set from scratch.

## Mistakes to avoid

- Not giving the letters back, so the second call sees fewer letters.
- Not noticing a count below 0 until the end of the word, and adding the score first.
- Forgetting that a word can be used once only.
