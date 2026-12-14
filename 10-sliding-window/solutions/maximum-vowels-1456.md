# 1456: maximize an additive vowel indicator

[Chapter](../README.md) | [Repository](../../README.md)

## Verified task and recognition

[1456, Maximum Number of Vowels in a Substring of Given Length](https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/) is Medium. The official input is a nonempty lowercase English string of length at most 10^5 with 1 <= k <= n. Vowels are a, e, i, o and u. Return the maximum vowel count in a substring of exactly k characters.

Each character contributes either one or zero. A substring's score is therefore a sum of k indicators. No count needs to be associated with a specific vowel: the objective asks for total vowel positions, not which letters match another multiset. Sorting the text would destroy candidate adjacency.

## Start with recomputation

For each of n-k+1 starts, inspect its k characters, count vowels and keep the largest count. This O((n-k+1)k)-time, constant-state baseline is complete because it checks every candidate. The independent tests use this baseline rather than a second rolling implementation.

Keep the first count, then subtract the outgoing character's indicator and add the incoming indicator. Compare only after the full transition. Initialization counts the first substring exactly. The transition preserves the count of the next width-k substring. Every legal start occurs once, so the retained maximum is correct. The loop never needs the identity or frequency of a particular vowel.

## Original native implementation

```java
class Solution {
    public int maxVowels(String s, int k) {
        int count = 0;
        for (int i = 0; i < k; i++) count += vowel(s.charAt(i));
        int best = count;
        for (int right = k; right < s.length(); right++) {
            count -= vowel(s.charAt(right - k));
            count += vowel(s.charAt(right));
            if (count > best) best = count;
        }
        return best;
    }

    private int vowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ? 1 : 0;
    }
}
```

## Detailed trace

For abciiidef with k=3, abc contains one vowel. Expire a and add i to get bci, still one. Expire b and add i to get cii, count two. Expire c and add i to get iii, count three. Later windows cannot beat three because a width-three substring contains only three positions. The implementation still scans all starts to keep one simple worst-case O(n) loop.

For aeiou with k=2, every candidate has count two. For leetcode with k=3, the maximum is two. For bcdf with k=4, zero is a valid complete candidate count, unlike the fake zero used for an all-negative numeric maximum. For a single a and k=1, the result is one.

## Costs, limits and mistakes

The algorithm takes O(n) time and O(1) auxiliary storage. It evaluates outgoing and incoming predicates directly, without allocating a transformed array. Counts are bounded by k <= 10^5 and fit int. The native method relies on the official lowercase/fitting-width preconditions; it is not an arbitrary Unicode vowel classifier or the core's Optional API.

A frequency array is unnecessary when only the total number of vowel positions matters. Do not decrement just because a character leaves; decrement only if it contributes one. Do not compare between removal and insertion. The independent nested scans in the [practice tests](../src/test/java/atlas/window/MaximumSumKPracticeTest.java) check random strings and all official examples.

Read the [rolling pattern](../patterns/maximum-sum-k-rolling.md) for the invariant and the [practice route](../problem-sets/maximum-sum-k-practice.md) for hints. This local solution does not complete the later source rows about anagrams or permutation matching.

## Visual explanation

![Diagram: 1456: maximize an additive vowel indicator](../diagrams/maximum-sum-k-maximum-vowels-1456.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Character] --> B{Lowercase vowel?}
 B -- Yes --> C[Contribution 1]
 B -- No --> D[Contribution 0]
 C --> E[Fixed width indicator sum]
 D --> E
 E --> F[Expire indicator and add indicator]
 F --> G[Keep largest complete count]
```

</details>
