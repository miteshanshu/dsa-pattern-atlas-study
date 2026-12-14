# GFG, Count Occurences of Anagrams

[Chapter](../README.md) | [Repository](../../README.md)

[Official problem](https://www.geeksforgeeks.org/problems/count-occurences-of-anagrams5839/1)

## Current native contract

The verified Medium problem asks for the number of text substrings that are anagrams of a pattern. Both strings contain lowercase English letters, 1<= pattern length <= text length <= 100,000. Native Java uses instance `int search(String pat, String txt)` in Solution. The driver reads text first but calls pattern first. Do not swap them.

Official examples: text forxxorfxdofr with pattern for gives 3. Text aabaabaa with pattern aaba gives 4. The four windows begin 0, 1, 3, 4. The literal values are aaba and abaa, not four identical strings. Repeated values and overlaps remain separate occurrences.

## From direct recount to rolling difference

A direct implementation rebuilds a histogram at each legal start. This costs O(n times m) in the coarse bound. Preserve that approach as an independent check. The native implementation counts the pattern once and maintains difference=pattern-window. Add the right text letter with a decrement. If the candidate would exceed the pattern width, remove its old left letter with an increment. Only query complete windows, and require all 26 differences to be zero.

The first complete query represents indices 0..m-1. Each next query drops one original position and adds the next one, so the histogram invariant holds inductively. Equal multiplicities are necessary and sufficient for an anagram. Every legal right endpoint is visited once, so every matching start contributes exactly once. The answer is bounded by text length and fits int under the verified domain.

Time is O(m+26 times n), which is O(n + m) for lowercase 26. Working storage is 26 int bins and scalar state. No substring list is allocated. These native files rely on nonempty lowercase judge input; the stricter repository core validates its own broader empty-text/no-fit extension separately.

## Complete original native Java

```java
class Solution {
    int search(String pat, String txt) {
        int width = pat.length();
        int[] delta = new int[26];
        for (int i = 0; i < width; i++) delta[pat.charAt(i) - 'a']++;
        int answer = 0;
        for (int right = 0; right < txt.length(); right++) {
            delta[txt.charAt(right) - 'a']--;
            if (right >= width) delta[txt.charAt(right - width) - 'a']++;
            if (right >= width - 1) {
                boolean equal = true;
                for (int bin : delta) if (bin != 0) { equal = false; break; }
                if (equal) answer++;
            }
        }
        return answer;
    }
}
```

## Checks and revision

Every verified official example is tested. The packaged adapter changes only package and class naming. Independent native compilation and independent per-start sorting or token-multiset removal provide separate evidence. Local execution is not an online verdict. Explain the represented window and counter before reusing the code. Return to the [progressive hints](../problem-sets/count-anagrams-practice.md) when solving from scratch.

## Visual explanation

![Diagram: GFG, Count Occurences of Anagrams](../diagrams/count-anagrams-gfg.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["pattern for: f1 o1 r1"] --> B
 B["for: all bins zero, count one"] --> C
 C["Shift through nonmatching windows"] --> D
 D["orf: all bins zero, count two"] --> E
 E["ofr: all bins zero, count three"]
```

</details>

[Editable source](../diagrams/count-anagrams-gfg.mmd) | [SVG](../diagrams/count-anagrams-gfg.svg)
