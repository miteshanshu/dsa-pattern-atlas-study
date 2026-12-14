# 438, Find All Anagrams in a String

[Chapter](../README.md) | [Repository](../../README.md)

[Official problem](https://leetcode.com/problems/find-all-anagrams-in-a-string/)

## Current native contract

The verified Medium problem supplies nonempty lowercase text s and pattern p, each length 1..30,000. Return `List<Integer>` from `findAnagrams(String s, String p)`. Any output order is permitted. Text may be shorter than the pattern, in which case there are no starts. Official examples are cbaebabacd/abc giving [0, 6], and abab/ab giving [0, 1, 2].

## Count all 26 exact matches

Keep required and current-window histograms. Let equal be the number of all 26 bins whose counts agree. Zero-equals-zero bins count too, so initialization includes every letter absent from the pattern. Before changing a bin, remove its old equality contribution. Change its count. Then add its new equality contribution. Use the same rule for incoming and outgoing symbols.

The complete-window histogram proof is unchanged from the main lesson. By the scalar invariant, equal == 26 if and only if all character counts agree. Query only after the complete slide and only at full pattern width. Each match appends its original start. The forward scan emits ascending starts, a stronger property than the native problem requires. Overlap is preserved because the loop does not jump after a match.

For abab/ab the first full window is ab. The next slide adds a and removes a, restoring the same frequency state although the new order is ba. Both updates must restore equal exactly. A half-slide query would describe three letters, not the next width-two candidate.

Time is O(n+m+26), working storage O(26), and the returned mutable native list uses O(z) output storage. The strict core uses an immutable detached list by its own contract; do not assume that stronger output promise for this native adapter.

## Complete original native Java

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> answer = new ArrayList<>();
        int width = p.length();
        if (width > s.length()) return answer;
        int[] need = new int[26];
        int[] have = new int[26];
        for (int i = 0; i < width; i++) need[p.charAt(i) - 'a']++;
        int equal = 0;
        for (int c = 0; c < 26; c++) if (need[c] == 0) equal++;
        for (int right = 0; right < s.length(); right++) {
            int incoming = s.charAt(right) - 'a';
            if (have[incoming] == need[incoming]) equal--;
            have[incoming]++;
            if (have[incoming] == need[incoming]) equal++;
            if (right >= width) {
                int outgoing = s.charAt(right - width) - 'a';
                if (have[outgoing] == need[outgoing]) equal--;
                have[outgoing]--;
                if (have[outgoing] == need[outgoing]) equal++;
            }
            if (right >= width - 1 && equal == 26) answer.add(right - width + 1);
        }
        return answer;
    }
}
```

## Checks and revision

Every verified official example is tested. The packaged adapter changes only package and class naming. Independent native compilation and independent per-start sorting or token-multiset removal provide separate evidence. Local execution is not an online verdict. Explain the represented window and counter before reusing the code. Return to the [progressive hints](../problem-sets/count-anagrams-practice.md) when solving from scratch.

## Visual explanation

![Diagram: 438, Find All Anagrams in a String](../diagrams/find-anagrams-438.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["need a1 b1 c1"] --> B
 B["cba at start zero: equal 26"] --> C
 C["bae: c missing and e surplus"] --> D
 D["bac at start six: equal 26"] --> E
 E["Return original starts zero and six"]
```

</details>

[Editable source](../diagrams/find-anagrams-438.mmd) | [SVG](../diagrams/find-anagrams-438.svg)
