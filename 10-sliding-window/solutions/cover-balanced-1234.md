# Medium 1234 covers the excess outside the quota

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Verified contract

[Official statement](https://leetcode.com/problems/replace-the-substring-for-balanced-string/) gives QWER only and n divisible by four,4<=n<=100000. One contiguous substring may be replaced with any equal-length string. The final count of each type must be n/4. Return minimum replaced length, zero if already balanced.

This is not a request to permute the whole string or delete excess copies. Length and untouched outside positions are fixed.

## Derivation, proof and dry run

Let total(c) be its complete count and quota=n/4. If the chosen range contains inside(c), then outside(c)=total(c)-inside(c). Replacement is possible only if outside(c)<=quota for every type, equivalently inside(c)>=max(0,total(c)-quota). Use those positive excess counts as the minimum-cover target.

This condition is sufficient too. For each type, fill quota-outside(c) copies inside the range. Those deficits are nonnegative. Their sum is n minus total outside positions, exactly the replaced length. Thus every available slot can be filled to hit all quotas, with no further positional constraint on the replacement.

If no type is excessive, return zero before searching. Otherwise the full source covers every excess requirement, so a solution exists. Use the same formed-type equality thresholds to find its shortest cover. For QQWE, only Q exceeds quota by one; replace one Q with R. For QQQW, Q exceeds quota by two; replacing QQ with ER gives length two.

A baseline enumerates replaced ranges and recomputes all outside counts. Our independent oracle does exactly that. An incremental outside-count baseline costs O(n squared) for the four-letter domain; the direct recomputation oracle is slower but small and independent. The optimized method takes O(n+128) time and O(128) storage. It derives the target once, then moves each boundary at most n times.

## Complete native Java

```java
class Solution {
    public int balancedString(String s) {
        int[] need = new int[128], have = new int[128];
        for (int i = 0; i < s.length(); i++) need[s.charAt(i)]++;
        int required = 0, quota = s.length() / 4;
        for (int c = 0; c < need.length; c++) {
            need[c] = Math.max(0, need[c] - quota);
            if (need[c] > 0) required++;
        }
        if (required == 0) return 0;
        int formed = 0, left = 0, best = s.length();
        for (int right = 0; right < s.length(); right++) {
            int c = s.charAt(right);
            if (++have[c] == need[c]) formed++;
            while (formed == required) {
                best = Math.min(best, right + 1 - left);
                c = s.charAt(left++);
                if (have[c]-- == need[c]) formed--;
            }
        }
        return best;
    }
}
```

The [separately compiled native](../native/balanced-replacement-1234/Solution.java) and [exact packaged adapter](../src/main/java/atlas/window/practice/cover/CoverBalanced1234.java) differ only in package/class declaration. [Practice tests](../src/test/java/atlas/window/MinimumCoverPracticeTest.java) cover official examples and seeded direct oracles.

## Mistakes, edge cases and revision

Cover excess, not every original occurrence. A balanced QWER needs zero, not a four-character cover. The replacement is arbitrary but equal length, so simple removal is not the same operation. Do not count how many excessive types exist and forget how many copies each needs. Native assumptions are the official QWER/divisibility bounds; no general malformed-input API is claimed. No online verdict is claimed.

Before reading this solution again, try the [increasing hints](../problem-sets/cover-counter-practice.md). Explain which counter crossing makes a range invalid and why its output differs from the other practice objectives.

## Visual explanation

![Diagram: Medium 1234 covers the excess outside the quota](../diagrams/cover-balanced-1234.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Count global QWER] --> B[Clamp total minus quota at zero]
 B --> C[If no excess return zero]
 C --> D[Otherwise cover every excess copy]
 D --> E[Find shortest covering range]
 E --> F[All outside counts at most quota]
 F --> G[Fill inside with quota deficits]
```

</details>

[Diagram source](../diagrams/cover-balanced-1234.mmd) | [Sliding Window](../README.md) | [Repository root](../../README.md)
