# 76: forward boundaries need coverage counts, not an output-prefix rule

[Two pointers chapter](../README.md) | [Repository](../../README.md)

[Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) is Hard 76. Find the shortest substring of s containing every character of t with its full multiplicity. If none exists, return the empty string. The official strings have lengths 1 through 100000 and contain uppercase/lowercase English letters. The answer is unique. The method returns a String and does not mutate either input.

This is a transfer exercise for same-direction boundaries. It is not read-write compaction: the region between left and right is a live candidate, not inspected scratch. Its own validity proof matters. Working through this exercise does not complete the later source row on sliding two pointers.

## Baseline and recognition

Enumerate each start, extend each end, and keep counts for that candidate. Check whether every required count is present. With a fixed 128-cellalphabet, this is O(n squared+m) time and O(128) auxiliary space. Recounting every substring from scratch would cost another factor of n. To avoid repeated extensions, use one right boundary across all starts and update the candidate as left leaves.

The useful monotonicity is coverage: adding a character cannot remove a required occurrence. Once a candidate covers t, we can remove from its left while tracking whether coverage remains. Negative values and sum thresholds are irrelevant here; this is a count-based proof, not the positive-sum window rule.

## Deficit invariant

Initialize deficit[c]to the count in t. For the current window, deficit[c]=required[c]-present[c]. It may be negative when a character is surplus. missing is the sum of positive deficits, that is, the number of required character occurrences still absent. It is not the number of distinct missing letters.

On adding c, if its old deficit is positive, missing decreases. Then decrement deficit[c]. While missing==0, the candidate is valid. Record its length before removing left. Increment the leaving character's deficit. If the new deficit is positive, a required occurrence has become missing, so increase missing and stop shrinking. Surplus removals keep the candidate valid and allow another shorter test.

For a fixed right, shrinking visits every still-valid start until coverage first fails. Each removed valid candidate is no better than the shortest one just recorded for that right. A start discarded earlier cannot give a shorter future candidate because future right positions only increase its length. Thus no unrecorded better window is lost. Both boundaries move forward at most n times, so all shrink iterations across the whole loop total at most n, not n per expansion.

## Dry run and duplicate counts

For ADOBECODEBANC and ABC, missing starts 3. Adding A, D, O, B, E, C reaches valid ADOBEC at right 5. Record length 6, then removing A breaks coverage. Later A at index10 restores coverage. Surplus D, O, B, E are removed while counts allow. When C arrives at 12, the remaining valid candidate shrinks to BANC, then removing B makes it invalid. Return BANC.

For source a, target aa, adding one a lowers missing 2 to 1, but never reaches 0. Return empty. A distinct-letter-only counter would wrongly accept it. For a, a, return a. Those are the other two official examples. Repeated surplus characters can make deficits negative; do not clamp them to 0 or left-removal updates lose information.

The code below updates a best result only for a strictly shorter window. On extended inputs with tied minima, it returns the earliest one encountered. The official unique-answer promise avoids this tie. Empty target returns empty as a local extension; official t is nonempty. Both strings must satisfy the declared ASCII domain. The 128-cellarray is justified by the official English alphabet, not arbitrary Java String input. UTF-16 code-unit support would need a wider table or a map and its own cost discussion.

## Cost and validation

Initialize counts in O(m), scan/contract in O(n), and allocate the returned substring of length L. Time is O(n+m+L), which is O(n+m), and auxiliary counting storage is O(128)=O(1). The returned String uses O(L) output storage. Do not call total allocation O(1)while returning a copied substring. The input Strings remain immutable. The early source-shorter-than-target check returns empty without scanning counts.

The native class passes 30000 independent enumerated-substring queries, all three official examples, case sensitivity, repeated demand and large-source boundaries. JUnit adapters repeat independent checks. Local tests are not online acceptance. Avoid shrinking only once, shrinking while invalid with this minimum-cover invariant, recording after removing a necessary character, or tracking only set membership.

## Revision

State the meaning of a negative deficit. Why is missing occurrence-based? Why record before removal? Why can each left index be discarded permanently? Which promise supports the 128-celltable? Where is output allocation counted? Compare the [forward-state guide](../comparisons/forward-state-contracts.md), then return to the [practice route](../problem-sets/forward-practice.md).

## Visual contract

![Diagram: window-76](../diagrams/window-76.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Add next right character] --> B[Update deficit and missing count]
 B --> C{All occurrences covered?}
 C -->|No| G{More right characters?}
 C -->|Yes| D[Record current candidate first]
 D --> E[Remove left character]
 E --> F{Coverage still valid?}
 F -->|Yes| D
 F -->|No| G
 G -->|Yes| A
 G -->|No| H[Return shortest recorded substring]
```

</details>

[Editable diagram file](../diagrams/window-76.mmd)

## Exact native Java 17 class

```java
class Solution {
    public String minWindow(String s, String t) {
        if (t.isEmpty() || s.length() < t.length()) return "";
        int[] deficit = new int[128];
        for (int i = 0; i < t.length(); i++) deficit[t.charAt(i)]++;
        int missing = t.length(), left = 0, bestStart = 0, bestLength = Integer.MAX_VALUE;
        for (int right = 0; right < s.length(); right++) {
            if (deficit[s.charAt(right)]-- > 0) missing--;
            while (missing == 0) {
                int length = right - left + 1;
                if (length < bestLength) { bestStart = left; bestLength = length; }
                if (++deficit[s.charAt(left++)] > 0) missing++;
            }
        }
        return bestLength == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLength);
    }
}
```
