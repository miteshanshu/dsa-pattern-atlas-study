# Solution: Count Vowel Substrings of a String (2062)

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 2062: a vowel substring is a non-empty substring made only of the vowels `a`, `e`, `i`, `o`, `u` that contains all five of them. Return the number of vowel substrings of `word`. Official limits: `1 <= word.length <= 100` and `word` has only lowercase English letters.

![Diagram: Solution: Count Vowel Substrings of a String (2062)](../diagrams/at-most-difference-solution-2062.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Split the word into vowel runs"] --> B
 B["All substrings of a run: n times n plus 1 over 2"] --> C
 C["Count those with at most 4 distinct vowels"] --> D
 D["Subtract: all 5 vowels present"]
```

</details>

[Editable diagram](../diagrams/at-most-difference-solution-2062.mmd).

## Approach

A consonant ends every candidate, so split the word into maximal runs of vowels and solve each run alone. Inside a run of length `len`, every one of the `len(len+1)/2` substrings is made only of vowels. The ones that fail are the ones with at most four distinct vowels, and "at most four distinct" is a monotone rule: removing a letter from the left never adds a distinct vowel. So the same window counts them. For each right end, move `left` while the window holds five distinct vowels, then add `right - left + 1`. The answer for the run is all substrings minus those with at most four distinct vowels. Here the first count is not a window at all, it is the count of every substring, which is the "at most 5 distinct" count. So the answer is the difference of two at-most counts, with budgets 5 and 4.

## Native code

```java
/** Standalone solution: count substrings made only of vowels that hold all five vowels. */
public final class VowelSubstringsWindow {
    private static boolean vowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }

    /** Substrings of word[from, to) that use at most four distinct vowels. */
    private int atMostFour(String word, int from, int to) {
        int[] freq = new int[26];
        int distinct = 0, left = from, total = 0;
        for (int right = from; right < to; right++) {
            if (freq[word.charAt(right) - 'a']++ == 0) distinct++;
            while (distinct > 4) {
                if (--freq[word.charAt(left++) - 'a'] == 0) distinct--;
            }
            total += right - left + 1;
        }
        return total;
    }

    public int countVowelSubstrings(String word) {
        int total = 0, n = word.length(), i = 0;
        while (i < n) {
            if (!vowel(word.charAt(i))) { i++; continue; }
            int j = i;
            while (j < n && vowel(word.charAt(j))) j++;
            int len = j - i;
            total += len * (len + 1) / 2 - atMostFour(word, i, j);
            i = j;
        }
        return total;
    }
}
```

## Complexity

Time O(n) for a word of length `n`, since the count of all substrings of a run is a formula and the window scans each run once with both edges moving forward. Space O(1), a table of 26 counters. The limit is 100, so a check of every substring would also pass. I keep the linear scan because it is the lesson, and because the tests compare it with the quadratic check.

## What was tested

The native class returns 2, 0 and 7 on the three official examples. It matches a direct count over every substring on 2000 random strings of length 1 to 30 over the letters `aeioub` or `aeiou`, in the JUnit class `AtMostDifferencePracticeTest`. A separate harness compares the standalone native with its own oracle on 30000 random cases (seed 1018) and printed `ok 30000 seed 1018`.

## Mistakes to avoid

Counting substrings that contain all five vowels without cutting at consonants. A consonant inside the substring makes it invalid, so the word must be split first. Letting the window carry its state across a consonant. Using the longest vowel run instead of counting every substring. Forgetting that equal substrings at different positions count separately.

## A dry run on aeiouu

Official example 1 answers 2. The whole word is one vowel run of length 6, so there are `6 * 7 / 2 = 21` substrings. Now count the ones with at most four distinct vowels.

- **right 0, a.** One distinct vowel. Left 0. Added 1. Total 1.
- **right 1, e.** Two distinct. Added 2. Total 3.
- **right 2, i.** Three distinct. Added 3. Total 6.
- **right 3, o.** Four distinct. Added 4. Total 10.
- **right 4, u.** Five distinct, which is above four. Remove index 0, an `a`. Left 1. Four distinct. Added 4. Total 14.
- **right 5, u.** The `u` count rises to 2 and the distinct count stays 4. Added 5. Total 19.

The substrings with all five vowels number `21 - 19 = 2`: `aeiouu` and `aeiou`. For `cuaieuouac` the run `uaieuoua` has length 8, so 36 substrings, 29 with at most four distinct vowels, and `36 - 29 = 7`, matching the official answer.

## Why the difference counts exactly the full-vowel substrings

Inside one run every substring has between one and five distinct vowels. The substrings with at most five distinct vowels are all of them. The substrings with at most four are the ones the window counts. So the substrings with exactly five distinct vowels, which are the ones with all five, are all minus at-most-four. For the word `unicornarihan` every run has fewer than five distinct vowels, so the window counts every substring of each run and the difference is 0.
