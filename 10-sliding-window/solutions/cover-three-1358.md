# Medium 1358 counts every valid start

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Verified contract

[Official statement](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/) supplies only a,b,c, length 3 through 50000. Count all contiguous substrings containing every one at least once. Official examples abcabc,aaacb,abc return 10,3,1.

The three count slots express the complete required alphabet. formed counts positive slots. This is not the number of tokens, and the answer is not a best length.

## Derivation, proof and dry run

After adding a right token, remove left tokens while formed is three. The loop stops at the first invalid retained suffix. Every start before left has been removed only after a covering range existed. Extending that earlier range to the current right keeps coverage. Every start at or after left is a subset of the invalid retained range and cannot cover all three. Thus exactly left starts qualify at this right endpoint. Add left.

For abcabc, per-end contributions are 0,0,1,2,3,4, summing 10. At right 2, removing a makes retained bc invalid, leaving left 1. Start 0 is valid. At right 3, adding a restores coverage, and removing b leaves left 2; starts 0 and 1 qualify.

A baseline enumerates every range and checks its three frequencies. It costs O(n squared) with incremental counts. The window takes O(n), because both boundaries advance at most n times, and O(3) storage. Counts fit int under n<=50000: even the number of all nonempty ranges is at most 1,250,025,000, below Integer.MAX_VALUE. A wider unrestricted API should use long rather than inherit that bound silently.

## Complete native Java

```java
class Solution {
    public int numberOfSubstrings(String s) {
        int[] counts = new int[3];
        int formed = 0, left = 0, total = 0;
        for (int right = 0; right < s.length(); right++) {
            if (counts[s.charAt(right) - 'a']++ == 0) formed++;
            while (formed == 3) {
                if (--counts[s.charAt(left++) - 'a'] == 0) formed--;
            }
            total += left;
        }
        return total;
    }
}
```

The [separately compiled native](../native/cover-three-1358/Solution.java) and [exact packaged adapter](../src/main/java/atlas/window/practice/cover/CoverThree1358.java) differ only in package/class declaration. [Practice tests](../src/test/java/atlas/window/MinimumCoverPracticeTest.java) cover official examples and seeded direct oracles.

## Mistakes, edge cases and revision

Do not add right-left+1 after shrinking, because that retained range is deliberately invalid. Do not add just one when all three first appear. A missing character produces zero for all contributions. Repeated a copies are allowed; removing surplus a cannot reduce formed until its count reaches zero. Independent tests enumerate all ranges and include the 50000-length cyclic upper-domain case. No online verdict is claimed.

Before reading this solution again, try the [increasing hints](../problem-sets/cover-counter-practice.md). Explain which counter crossing makes a range invalid and why its output differs from the other practice objectives.

## Visual explanation

![Diagram: Medium 1358 counts every valid start](../diagrams/cover-three-1358.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Add right a b or c] --> B[Update positive count slots]
 B --> C[Shrink while all three present]
 C --> D[Retained suffix now misses a type]
 D --> E[Every earlier start is valid]
 E --> F[Add left to total]
```

</details>

[Diagram source](../diagrams/cover-three-1358.mmd) | [Sliding Window](../README.md) | [Repository root](../../README.md)
