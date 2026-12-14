# Hard 76 returns the shortest original substring

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Verified contract

[Official statement](https://leetcode.com/problems/minimum-window-substring/) requires every target copy in one contiguous source range, using upper/lowercase English letters and nonempty lengths through 100000. The official answer is unique. If absent, return an empty string. The exact Java signature is String minWindow(String s,String t).

The fixed 128 arrays are valid for these English-letter inputs, not arbitrary code points. This native class does not advertise the reusable library's null, empty-target or Unicode extensions. The earlier Strings 76 adapter remains unchanged.

## Derivation, proof and dry run

Build target counts and the number of distinct required types. On entry, increment have and increase formed only at equality. While all types are satisfied, record a shorter candidate before removing left. Removal loses a type only when its old count exactly met need.

For ADOBECODEBANC/ABC, the first cover is ADOBEC. Later A permits dropping earlier unnecessary tokens. The final C permits shrinking through ODE, leaving BANC. A discarded start already had a valid candidate; future extension from it is longer. The first invalid retained suffix and every later suffix lack a requirement, so no shorter current answer is skipped.

A direct baseline restarts counts per source start and checks all required letters after every extension. Fixed-alphabet cost is O(m squared+n). The optimized pointers each advance at most m positions. Arrays cost O(128), time O(m+n+128), and the one returned substring adds output length work/storage. No substring is built per candidate.

## Complete native Java

```java
class Solution {
    public String minWindow(String s, String t) {
        int[] need = new int[128], have = new int[128];
        int required = 0;
        for (int i = 0; i < t.length(); i++) if (need[t.charAt(i)]++ == 0) required++;
        int formed = 0, left = 0, bestStart = -1, bestLength = Integer.MAX_VALUE;
        for (int right = 0; right < s.length(); right++) {
            int c = s.charAt(right);
            if (++have[c] == need[c]) formed++;
            while (formed == required) {
                if (right + 1 - left < bestLength) { bestStart = left; bestLength = right + 1 - left; }
                c = s.charAt(left++);
                if (have[c]-- == need[c]) formed--;
            }
        }
        return bestStart < 0 ? "" : s.substring(bestStart, bestStart + bestLength);
    }
}
```

The [separately compiled native](../native/minimum-cover-76/Solution.java) and [exact packaged adapter](../src/main/java/atlas/window/practice/cover/CoverMinimum76.java) differ only in package/class declaration. [Practice tests](../src/test/java/atlas/window/MinimumCoverPracticeTest.java) cover official examples and seeded direct oracles.

## Mistakes, edge cases and revision

For a/a return a. For a/aa return empty. Source AA with target AB must not be accepted merely because two target-related characters were counted. Surplus is not another satisfied type. Recording only after decrement can miss the last valid range. Taking substring on every improvement can add repeated copying. No online verdict is claimed.

Before reading this solution again, try the [increasing hints](../problem-sets/cover-counter-practice.md). Explain which counter crossing makes a range invalid and why its output differs from the other practice objectives.

## Visual explanation

![Diagram: Hard 76 returns the shortest original substring](../diagrams/cover-minimum-76.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Count required English letters] --> B[Expand right and update formed]
 B --> C[If covered record shorter indices]
 C --> D[Remove left while still covered]
 D --> E[Stop shrinking after losing a type]
 E --> F[Continue scanning later ends]
 F --> G[Slice final best answer once]
```

</details>

[Diagram source](../diagrams/cover-minimum-76.mmd) | [Sliding Window](../README.md) | [Repository root](../../README.md)
