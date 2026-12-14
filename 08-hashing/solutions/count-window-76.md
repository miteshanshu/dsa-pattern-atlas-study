# Minimum Window Substring

[Official problem](https://leetcode.com/problems/minimum-window-substring/) | [Hashing](../README.md) | [Practice](../problem-sets/frequency-counting-practice.md)

This is an original explanation and implementation against the verified official contract. No online acceptance or personal solve claim is made.

## Signed deficits keep duplicate demand visible

Define deficit[c] as required copies of c minus copies in the current window. Positive means still needed, zero means exact coverage and negative means surplus. Missing is the sum of positive deficits, measured in occurrences. The window covers the target exactly when missing is zero.

When a character enters, reduce missing only if its old deficit was positive, then decrement its deficit. When the left character leaves, increment its deficit and raise missing only if the new deficit is positive. This ordering handles surplus copies. A set would incorrectly accept one A for a target needing two.

For source `AAAB` and target `AAB`, the first two A values satisfy the A demand. The third A is surplus. B makes missing zero. Removing the first A consumes surplus and preserves coverage. Removing the next A loses a required copy. The shortest valid window is `AAB` starting at index one.

For each right endpoint, shrink while covered. Every left boundary visited before the next coverage failure is considered. Earlier boundaries for the same right endpoint are no shorter. Both pointers only advance, so each moves at most m positions. Target counting costs O(n), giving O(m+n) scan time and O(128) auxiliary storage under the official English-letter contract. Returning the substring allocates O(answer length) output.

A brute force baseline checks every substring using fresh target counts and scans its characters. A direct implementation costs O(m squared times (m+n)) time with O(alphabet) count storage. The optimized window avoids rebuilding that state because arrivals and departures update the invariant locally.

Official inputs promise a unique answer. The implementation keeps the first shortest window on extra tied inputs by updating only for a strictly shorter length. Empty target returns empty as an explicit extension. Impossible demand returns empty. The 128-slot char table is safe for English letters, not arbitrary Java text. Signed deficits are deliberately different from the library's nonnegative multiset counts. No later sliding-window row is credited by this practice solution.

![Diagram: count-window-76-invariant](../diagrams/count-window-76-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Source AAAB, target AAB<br/>Missing three occurrences"] --> B["Read AAA<br/>A demand filled, one surplus"]
 B --> C["Read B: fully covered<br/>Window AAAB"]
 C --> D["Remove first A<br/>Still covered: AAB"]
 D --> E["Next A removal loses demand<br/>Best window remains AAB"]
```

</details>

## Native Java

The [standalone class](../native/count-window-76/Solution.java) uses the official Java signature. Its adapter changes only package and class identity for JUnit. Inputs outside the stated alphabet or k range are not a reusable validation promise.

```java
class Solution {
    public String minWindow(String s, String t) {
        if (t.isEmpty()) return "";
        int[] deficit = new int[128];
        for (int i = 0; i < t.length(); i++) deficit[t.charAt(i)]++;
        int missing = t.length();
        int left = 0;
        int bestStart = 0;
        int bestLength = Integer.MAX_VALUE;
        for (int right = 0; right < s.length(); right++) {
            char added = s.charAt(right);
            if (deficit[added] > 0) missing--;
            deficit[added]--;
            while (missing == 0) {
                int length = right - left + 1;
                if (length < bestLength) {
                    bestStart = left;
                    bestLength = length;
                }
                char removed = s.charAt(left++);
                deficit[removed]++;
                if (deficit[removed] > 0) missing++;
            }
        }
        return bestLength == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLength);
    }
}
```

## Independent checks

Run `mvn -pl 08-hashing -am clean verify`. FrequencyPracticeTest contains official examples, randomized comparisons with a different oracle and long or endpoint cases. The original native class also compiles in isolation. Counting and the additional ranking or window invariant are checked separately.
