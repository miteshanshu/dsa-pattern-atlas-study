# Solution: Compare Strings by Frequency of the Smallest Character (1170)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1170](../diagrams/prefix-count-solution-1170.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["f of each word, 1 to 10"] --> B
 B["Bucket the words by f"] --> C
 C["Running sum from the top"] --> D
 D["Read the answer at the query f"]
```

</details>

## Problem and contract

[Problem 1170](https://leetcode.com/problems/compare-strings-by-frequency-of-the-smallest-character/) defines `f(s)` as the frequency of the lexicographically smallest character of a non-empty string, and asks for each query how many words have `f(query) < f(word)`. Official examples: `queries = ["cbd"]` with `words = ["zaaaz"]` gives `[1]`, and `queries = ["bbb", "cc"]` with `words = ["a", "aa", "aaa", "aaaa"]` gives `[1, 2]`. Official constraints: `1 <= queries.length <= 2000`, `1 <= words.length <= 2000`, `1 <= queries[i].length, words[i].length <= 10`, and all strings consist of lowercase English letters.

## Approach

Every `f` is between `1` and `10`, because a word has at most ten characters. The solution puts each word into the bucket of its `f`, then runs a sum from the top so that `greater[v]` is the number of words with a strictly larger `f`. A query reads `greater` at its own `f`. The categories here are frequency values, and the sum runs over them, not over positions of a string, so this is the counting side of the technique.

## Native code

```java
/** Standalone solution: count words by smallest-letter frequency, then suffix sums answer each query. */
public final class CompareFrequencies {
    private static int smallestFrequency(String w) {
        int[] freq = new int[26];
        for (int i = 0; i < w.length(); i++) freq[w.charAt(i) - 'a']++;
        for (int c = 0; c < 26; c++) if (freq[c] > 0) return freq[c];
        throw new IllegalArgumentException("empty word");
    }

    public int[] numSmallerByFrequency(String[] queries, String[] words) {
        int[] byFrequency = new int[12];
        for (String w : words) byFrequency[smallestFrequency(w)]++;
        int[] greater = new int[12];
        for (int f = 10; f >= 0; f--) greater[f] = greater[f + 1] + byFrequency[f + 1];
        int[] answer = new int[queries.length];
        for (int q = 0; q < queries.length; q++) answer[q] = greater[smallestFrequency(queries[q])];
        return answer;
    }
}
```

## Complexity

O((Q + W) * L) time for Q queries and W words of length at most L, plus O(1) for the twelve buckets, and O(1) extra space.

## What was tested

The official examples above, a full-limit input of 2000 queries and 2000 words of length ten, and 1000 random inputs of up to six queries and six words over `a` to `c` against a direct comparison of every query with every word, in the module tests, plus 30000 random cases from a separate harness.

## Mistakes to avoid

- Counting words with a frequency at least as large: the comparison is strict, so the sum starts one bucket above the query's value.
- Taking the frequency of the first character instead of the smallest one.
- Sizing the buckets to ten: the sum reads one bucket above, so the arrays have twelve cells.
