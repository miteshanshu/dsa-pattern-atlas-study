# Solution: Count Vowel Strings in Ranges (2559)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 2559: given a 0-indexed array of strings `words` and a 2D array of integers `queries`, each query `[li, ri]` asks for the number of strings at the indices from `li` to `ri`, both inclusive, that start and end with a vowel. Return an array `ans` where `ans[i]` is the answer to the `i`-th query. The vowels are a, e, i, o and u. Official limits: `1 <= words.length <= 10^5`, `1 <= words[i].length <= 40`, lowercase letters only, the total length of all words is at most `3 * 10^5`, `1 <= queries.length <= 10^5` and `0 <= li <= ri < words.length`.

![Diagram: Solution: Count Vowel Strings in Ranges (2559)](../diagrams/range-sum-solution-2559.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Flag each word: vowel at both ends"] --> B
 B["Prefix counts of the flags"] --> C
 C["Query l to r: count[r + 1] minus count[l]"] --> D
 D["One subtraction per query"]
```

</details>

[Editable diagram](../diagrams/range-sum-solution-2559.mmd).

## Approach

Make a flag for each word: true when its first and last letters are both vowels. Build the prefix counts of the flags, with a leading 0. A query `[l, r]` then has the answer `count[r + 1] - count[l]`, since the flags between `l` and `r` are the ones that add to the count. Each word is read once for its two end letters, so the whole build reads two letters per word.

## Native code

```java
/** Standalone solution: prefix counts of words that start and end with a vowel, one subtraction per query. */
public final class VowelStringRanges {
    public int[] vowelStrings(String[] words, int[][] queries) {
        int[] count = new int[words.length + 1];
        for (int i = 0; i < words.length; i++) {
            String w = words[i];
            boolean ok = "aeiou".indexOf(w.charAt(0)) >= 0 && "aeiou".indexOf(w.charAt(w.length() - 1)) >= 0;
            count[i + 1] = count[i] + (ok ? 1 : 0);
        }
        int[] ans = new int[queries.length];
        for (int q = 0; q < queries.length; q++) ans[q] = count[queries[q][1] + 1] - count[queries[q][0]];
        return ans;
    }
}
```

## Complexity

Time O(w + q) for `w` words and `q` queries. Space O(w) for the counts, plus the answer array. The counts are at most 100000, so `int` is enough.

## What was tested

The native class returns 2, 3, 0 on the first official example and 3, 2, 1 on the second. In `RangeSumPracticeTest` the native class and the main class both match a loop that checks every word in each range on 1500 random word lists of length 1 to 12, with 8 random queries each. The same file runs 100000 one-letter words with one query over all of them and gets 100000. A separate harness (seed 1022, 30000 cases) printed `ok 30000 seed 1022`. The saved official data has no Java method template, so the method name is my own choice and the class was not run against an online judge.

## Mistakes to avoid

Reading `count[r] - count[l]`, which drops the word at `r`. Checking only the first letter. Testing a letter with a long chain of conditions and missing one vowel. Rebuilding the counts for every query. Using a loop over each query range, which is slow with 100000 queries on 100000 words.

## A dry run on aba bcb ece aa e

Official example 1 answers 2, 3 and 0. The flags are yes, no, yes, yes and yes. The prefix counts are 0, 1, 1, 2, 3 and 4.

- Query `[0, 2]`: `count[3] - count[0] = 2 - 0 = 2`.
- Query `[1, 4]`: `count[5] - count[1] = 4 - 1 = 3`.
- Query `[1, 1]`: `count[2] - count[1] = 1 - 1 = 0`.

Example 2, `a e i`, has counts 0, 1, 2 and 3. The queries `[0, 2]`, `[0, 1]` and `[2, 2]` give 3, 2 and 1.

## Why one subtraction is enough

The count at cell `i` is the number of vowel words among the first `i`. The cells at `r + 1` and at `l` differ by the number of vowel words at positions `l` to `r`, and the words before `l` cancel. The [proof page](../explanations/range-sum-proof.md) shows the same step for any flag.
