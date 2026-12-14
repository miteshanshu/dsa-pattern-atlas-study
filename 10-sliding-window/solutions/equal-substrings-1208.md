# Solution: Get Equal Substrings Within Budget (1208)

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 1208: given two strings `s` and `t` of the same length and an integer `maxCost`, changing the i-th character of `s` to the i-th character of `t` costs `|s[i] - t[i]|`, the absolute difference of the ASCII values. Return the maximum length of a substring of `s` that can be changed to the matching substring of `t` with a total cost of at most `maxCost`. If no substring can be changed, return 0. Official limits: `1 <= s.length <= 10^5`, `t.length == s.length`, `0 <= maxCost <= 10^6`, and both strings have only lowercase English letters.

![Diagram: Solution: Get Equal Substrings Within Budget (1208)](../diagrams/window-feasibility-solution-1208.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Cost of position i: absolute gap of letters"] --> B
 B["Prefix sums of the costs"] --> C
 C["Guess a length, scan every start"] --> D
 D["Yes: longer. No: shorter"]
```

</details>

[Editable diagram](../diagrams/window-feasibility-solution-1208.mmd).

## Approach

Turn the two strings into one array of costs, where the cost at `i` is the absolute gap between `s[i]` and `t[i]`. The question is then the longest run of costs that adds up to at most `maxCost`. Costs are never negative, so if a window of length `L` fits, a window of length `L - 1` fits too, and the search over the length applies. Build prefix sums, so the cost of the window that starts at `start` with length `mid` is `pre[start + mid] - pre[start]`. Ask about the upper middle of `lo` and `hi`: if some start fits, `lo = mid`, else `hi = mid - 1`. A single pass with two moving edges also solves this problem in O(n), and I note it openly. I use the search here because it is the form this lesson teaches.

## Native code

```java
/** Standalone solution: the longest substring that can be changed within the budget, by binary search on the length. */
public final class EqualSubstringsBudget {
    public int equalSubstring(String s, String t, int maxCost) {
        int n = s.length();
        int[] pre = new int[n + 1];
        for (int i = 0; i < n; i++) pre[i + 1] = pre[i] + Math.abs(s.charAt(i) - t.charAt(i));
        int lo = 0, hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo + 1) / 2;
            boolean fits = false;
            for (int start = 0; start + mid <= n && !fits; start++) fits = pre[start + mid] - pre[start] <= maxCost;
            if (fits) lo = mid; else hi = mid - 1;
        }
        return lo;
    }
}
```

## Complexity

Time O(n log n) for a string of length `n`, with at most 17 questions of O(n) each for `n = 100000`. Space O(n) for the prefix sums. The largest sum is 25 per position over 100000 positions, which is 2.5 million, so an `int` is enough.

## What was tested

The native class returns 3, 1 and 1 on the three official examples. It matches a direct count over every window on 2000 random pairs of strings of length 1 to 14 over 3 or 26 letters with `maxCost` below 40, in the JUnit class `WindowFeasibilityPracticeTest`. The same file runs 100000 letters `a` against 100000 letters `z` with `maxCost` 1000000, where each position costs 25 and the answer is 40000. A separate harness compares the standalone native with its own oracle on 30000 random cases (seed 1020), which printed `ok 30000 seed 1020`. The saved official data has no Java method template, so the method name `equalSubstring` follows the problem title and was not run against an online judge.

## Mistakes to avoid

Searching the answer between 1 and `n` when 0 is a valid answer. Here the search starts from 0, which always fits. Scanning for one length with an inner loop that adds up the window again. Prefix sums make each window one subtraction. Using the signed difference `s[i] - t[i]` instead of the absolute difference. Rounding the middle down when the loop keeps `lo = mid`, which loops forever. Answering 0 for example 3, where `maxCost` is 0: the first position has matching letters and costs 0, so the answer is 1.

## A dry run on abcd, bcdf and maxCost = 3

Official example 1 answers 3. The costs are `|a-b|, |b-c|, |c-d|, |d-f|`, which are 1, 1, 1 and 2. The prefix sums are `0 1 2 3 5`. The range is 0 to 4.

- **Ask 2.** The upper middle of 0 and 4 is 2. The windows of length 2 cost 2, 2 and 3. The first is at most 3, so the answer is yes and `lo` becomes 2.
- **Ask 3.** The upper middle of 2 and 4 is 3. The windows of length 3 cost 3 and 4. The first is at most 3, so the answer is yes and `lo` becomes 3.
- **Ask 4.** The upper middle of 3 and 4 is 4. The only window costs 5, which is above 3, so the answer is no and `hi` becomes 3.

The range is now 3 to 3 and the answer is 3, the substring `abc`. For example 2, `abcd` and `cdef`, every position costs 2 and `maxCost` is 3. Length 2 costs 4 for every window, so it fails, and length 1 costs 2 and fits. The answer is 1.

## Why the search is allowed

The cost of a window is a sum of non-negative numbers. Drop the last position of a window that fits and the sum cannot grow, so the shorter window fits. So the answers to the questions are yes up to some length and no after it, and the search finds that length. The proof page gives the loop invariant. If a cost could be negative, the search could skip the answer, and this problem never has one.
