# Solution: Count of Substrings Containing Every Vowel and K Consonants II (3306)

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 3306: given a string `word` and a non-negative integer `k`, return the number of substrings of `word` that contain every vowel (`a`, `e`, `i`, `o`, `u`) at least once and exactly `k` consonants. Official limits: `5 <= word.length <= 2 * 10^5`, `word` has only lowercase English letters and `0 <= k <= word.length - 5`.

![Diagram: Solution: Count of Substrings Containing Every Vowel and K Consonants II (3306)](../diagrams/at-most-difference-solution-3306.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["atLeast m: all 5 vowels, m or more consonants"] --> B
 B["Valid window? Move left, count the starts"] --> C
 C["Each right adds left valid starts"] --> D
 D["Exactly k is atLeast k minus atLeast k plus 1"]
```

</details>

[Editable diagram](../diagrams/at-most-difference-solution-3306.mmd).

## Approach

The rule has two parts, all five vowels and a consonant count. Both only grow when a letter is added on the right, so a window that is valid stays valid when it is extended to the right and when it is extended to the left. That is the mirror of the at-most form. Let `atLeast(m)` be the number of substrings with all five vowels and at least `m` consonants. A substring with exactly `k` consonants is counted in `atLeast(k)` and not in `atLeast(k + 1)`, so the answer is `atLeast(k) - atLeast(k + 1)`. For `atLeast(m)`, keep vowel counts and a consonant count for `[left, right]`. After adding `right`, while the window is valid, remove `word[left]` and move `left`. When the loop stops, the starts `0` to `left - 1` all give valid substrings ending at `right`, so the loop adds `left`. It is the same difference as in the lesson, with the inequality turned around.

## Native code

```java
/** Standalone solution: count substrings with all five vowels and exactly k consonants as atLeast(k) minus atLeast(k + 1). */
public final class VowelConsonantWindow {
    private static int slot(char c) {
        switch (c) {
            case 'a': return 0;
            case 'e': return 1;
            case 'i': return 2;
            case 'o': return 3;
            case 'u': return 4;
            default: return -1;
        }
    }

    /** Substrings with every vowel and at least m consonants: each right end adds the number of valid starts. */
    private long atLeast(String word, int m) {
        int[] vowels = new int[5];
        int have = 0, consonants = 0, left = 0;
        long total = 0;
        for (int right = 0; right < word.length(); right++) {
            int s = slot(word.charAt(right));
            if (s < 0) consonants++; else if (vowels[s]++ == 0) have++;
            while (have == 5 && consonants >= m) {
                int t = slot(word.charAt(left++));
                if (t < 0) consonants--; else if (--vowels[t] == 0) have--;
            }
            total += left;
        }
        return total;
    }

    public long countOfSubstrings(String word, int k) {
        return atLeast(word, k) - atLeast(word, k + 1);
    }
}
```

## Complexity

Time O(n) for a word of length `n`, since `left` and `right` only move forward in each of the two calls. Space O(1), five vowel counters. The answer can reach about `n squared / 2`, which is about 20 billion for `n = 200000`, so the total is a `long`. The test `largeInputsUseLongAndStayLinear` checks 200000 letters of repeating `aeiou` with `k = 0`, whose exact answer is `(n - 4)(n - 3) / 2` and is above the `int` range.

## What was tested

The native class returns 0, 1 and 3 on the three official examples. It matches a direct count over every substring on 2000 random strings of length 5 to 30 over `aeioub` or `aeioubc`, with a random valid `k` each round, in `AtMostDifferencePracticeTest`. The separate harness (seed 1018, 30000 cases) also uses `aeioubcd` and printed `ok 30000 seed 1018`.

## Mistakes to avoid

Adding `right - left + 1` as in the at-most form. For the at-least form the loop adds `left`, the number of starts that are valid. Using an `int` total. Counting vowels as copies when only presence matters, or counting consonants as types. Calling `atLeast(k + 1)` with a different loop from `atLeast(k)`. Treating an empty window as valid. With five vowels required, an empty window has none, so the loop cannot run past `right`.

## A dry run on aeiou with k = 0

Official example 2 answers 1.

**atLeast(0).** All five vowels, zero or more consonants.

- **right 0 to 3.** Fewer than five vowels. Nothing is valid. Left stays 0. Added 0.
- **right 4, u.** All five vowels, 0 consonants, which is at least 0. Remove index 0, an `a`, and the window has four vowels, so it is no longer valid. Left is 1. Added 1. Total 1.

**atLeast(1).** The word has no consonant, so no window ever has one. The total is 0.

The answer is `1 - 0 = 1`. For example 3, `ieaouqqieaouqq` with `k = 1`, `atLeast(1)` is 39 and `atLeast(2)` is 36, and the answer is 3, the three substrings the official page lists.

## Why the loop adds left

Fix `right`. If `[s, right]` is valid, then `[t, right]` is valid for every `t < s`, because the extra letters on the left add vowels or consonants and remove none. So the valid starts form a run `0` to `s`. The loop removes from the left while the window is valid, so it stops at the first start that is not valid. That start is `left`, and the valid starts are `0` to `left - 1`, which is `left` of them. If no start is valid, `left` stays 0 and nothing is added. For `atLeast(0)` on `aeiou` this adds 1 at the last letter and 0 before it.
