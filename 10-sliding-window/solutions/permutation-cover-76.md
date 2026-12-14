# 76, shrink a cover instead of fixing its width

[Chapter](../README.md) | [Repository](../../README.md)

## Contract and why it is a contrast

[Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) is Hard. Current Java signature is `String minWindow(String s, String t)`, text first. Both strings contain uppercase and lowercase English letters, each length is at most 100,000, and both are nonempty. The judge guarantees a unique answer. Return an empty string if no cover exists.

The answer contains every target copy, but may include extra letters. For s `aXb` and t `ab`, the answer is the entire text, width three. A fixed width-two permutation scan correctly finds no permutation, but does not answer this cover question. This distinction is the purpose of the practice contrast, not coverage for the later variable-window source row.

## Maintain missing copies

Deficit begins with target counts. Positive entries mean copies still missing; negative entries mean surplus. Inserting a character fills a missing copy only if its old deficit was positive. Decrement its deficit regardless. Once missing is zero, every target quota is met.

While valid, record the range if shorter than the current best, then remove its left character. Increment that character's deficit. If it becomes positive, the cover has lost a required copy, so missing increases and shrinking stops. Extras may leave without invalidating the cover. Uppercase and lowercase have different slots. A 128-slot array is sufficient for the verified English-letter domain, not all Java char values.

## Why the best cover is not skipped

Both boundaries move only forward. For a fixed right endpoint, shrinking while valid visits valid left boundaries until the next removal loses a quota. Wider candidates with that right endpoint cannot improve on the shortest valid one just visited. A start discarded as valid already produced a cover no longer than any future extension with that same start, so retaining it cannot create a better minimum. Every recorded candidate is valid because recording happens before the removal that may break validity.

For `ADOBECODEBANC` and `ABC`, expanding first obtains a valid larger cover. Later B, A and C occurrences allow shrinking to `BANC`, whose width is four. Target `aa` with text `a` never reaches missing zero. `a` and `A` remain different.

## Cost and implementation

Each boundary advances at most n times, so nested shrinking still costs O(n+m), not O(n squared). Working counters use O(128) space, constant under the stated domain. The algorithm stores only the best start/width and creates one final substring, which uses O(best width) output storage. It does not allocate a new candidate substring every time the best changes. Equal-length ties retain the earlier recorded range; the judge's unique-answer promise avoids ambiguity.

[Native source](../native/permutation-cover-76/Solution.java) | [Direct test adapter](../src/main/java/atlas/window/adapters/PermutationCover76.java). The complete native class follows. The independent local oracle enumerates all possible ranges and checks every required copy.

```java
class Solution {
    public String minWindow(String s, String t) {
        if (t.length() > s.length()) return "";
        int[] deficit = new int[128];
        for (int i = 0; i < t.length(); i++) deficit[t.charAt(i)]++;
        int missing = t.length();
        int left = 0;
        int bestStart = -1;
        int bestWidth = Integer.MAX_VALUE;
        for (int right = 0; right < s.length(); right++) {
            char added = s.charAt(right);
            if (deficit[added] > 0) missing--;
            deficit[added]--;
            while (missing == 0) {
                int width = right - left + 1;
                if (width < bestWidth) {
                    bestWidth = width;
                    bestStart = left;
                }
                char removed = s.charAt(left++);
                deficit[removed]++;
                if (deficit[removed] > 0) missing++;
            }
        }
        return bestStart < 0 ? "" : s.substring(bestStart, bestStart + bestWidth);
    }
}
```

## Visual explanation

![Diagram: 76, shrink a cover instead of fixing its width](../diagrams/permutation-cover-76.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Expand right and update deficits"] --> N1
 N1["If a required copy is missing, keep expanding"] --> N2
 N2["Once covered, record the current range"] --> N3
 N3["Remove the left occurrence"] --> N4
 N4["If still covered, record and shrink again"] --> N5
 N5["If a quota is lost, stop shrinking"] --> N6
 N6["Resume expansion to find later covers"]
```

</details>

[Editable source](../diagrams/permutation-cover-76.mmd) | [SVG](../diagrams/permutation-cover-76.svg)
