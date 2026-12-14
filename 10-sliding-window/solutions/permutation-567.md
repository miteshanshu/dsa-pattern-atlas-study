# 567, Permutation in String

[Chapter](../README.md) | [Repository](../../README.md)

[Official problem](https://leetcode.com/problems/permutation-in-string/)

## Current native contract

The verified Medium problem asks whether text `s2` contains any permutation of pattern `s1` as a substring. Java uses `boolean checkInclusion(String s1, String s2)`, pattern first. Both strings are nonempty lowercase, lengths 1..10,000. Official examples ab/eidbaooo gives true and ab/eidboaoo gives false. No list or count is requested.

## Missing occurrences, not exact matching types

Initialize remaining counts from the pattern and missing=pattern length. On arrival, if that symbol still has a positive remaining count, one required occurrence is filled, so decrement missing. Then decrement its remaining count regardless. Negative values preserve surplus copies rather than pretending every additional copy fills a different need.

When an outgoing symbol leaves, increment its remaining count first. If it is now positive, a required occurrence became missing, so increment missing. The scalar is the sum of positive deficits across symbols. This definition makes both threshold tests exact. It is not the number of unequal bins and not the number of distinct target letters.

At full width m, missing == 0 says the window includes all m required occurrences. Since it has exactly m positions, those requirements exhaust it. There is no room for a surplus or unknown symbol, so its multiset is equal to the pattern. Conversely any permutation has no positive deficit. This total-mass argument explains why a missing-only test is sufficient here.

The native method returns immediately at the first complete qualifying window. It does not scan the rest of the text after success. Under its verified lowercase domain, no validation pass is needed. Worst-case time O(n+m), working space O(26), no proportional output. An early success may inspect fewer text symbols, unlike the strict core's deliberately full validation.

Trace aaab with pattern ab. Surplus a entries must stay negative until they expire. Only the final window ab makes missing zero at full width. Test abb against aab to ensure a surplus b cannot replace a missing a. Later Atlas 10.06 remains separate despite this contrast solution.

## Complete original native Java

```java
class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int width = s1.length();
        if (width > s2.length()) return false;
        int[] remaining = new int[26];
        for (int i = 0; i < width; i++) remaining[s1.charAt(i) - 'a']++;
        int missing = width;
        for (int right = 0; right < s2.length(); right++) {
            int incoming = s2.charAt(right) - 'a';
            if (remaining[incoming] > 0) missing--;
            remaining[incoming]--;
            if (right >= width) {
                int outgoing = s2.charAt(right - width) - 'a';
                remaining[outgoing]++;
                if (remaining[outgoing] > 0) missing++;
            }
            if (right >= width - 1 && missing == 0) return true;
        }
        return false;
    }
}
```

## Checks and revision

Every verified official example is tested. The packaged adapter changes only package and class naming. Independent native compilation and independent per-start sorting or token-multiset removal provide separate evidence. Local execution is not an online verdict. Explain the represented window and counter before reusing the code. Return to the [progressive hints](../problem-sets/count-anagrams-practice.md) when solving from scratch.

## Visual explanation

![Diagram: 567, Permutation in String](../diagrams/permutation-567.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["pattern ab: missing two"] --> B
 B["First a fills one occurrence"] --> C
 C["Extra a is surplus, not another need"] --> D
 D["Expire surplus as width advances"] --> E
 E["Final ab has missing zero and width two"]
```

</details>

[Editable source](../diagrams/permutation-567.mmd) | [SVG](../diagrams/permutation-567.svg)
