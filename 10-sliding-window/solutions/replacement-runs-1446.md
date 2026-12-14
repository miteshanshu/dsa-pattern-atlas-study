# Consecutive Characters, equal runs without edits

[Sliding Window](../README.md) | [Repository root](../../README.md)

## The zero-edit state is local adjacency

[Official Easy 1446](https://leetcode.com/problems/consecutive-characters/) defines power as the length of the longest nonempty substring with one unique character. Input is lowercase English letters, length 1 through 500. It does not permit replacements. The [practice guide](../problem-sets/replacement-frontier-practice.md) gives increasing hints before this solution.

If the letter at i equals the previous letter, it extends the equal run ending at i-1. Otherwise no equal run can cross that unequal adjacent pair, so the longest run ending here has length 1. Save the largest such suffix length across all i. This is enough state; a mode and an edit budget solve a more general problem than the contract asks.

![Diagram: Consecutive Characters, equal runs without edits](../diagrams/replacement-runs-1446.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Read the next lowercase letter] --> B[Compare with previous letter]
 B --> C[If equal extend the current run]
 C --> D[Otherwise reset the run to one]
 D --> E[Save the maximum after either update]
 E --> F[Return saved best not the final run]
```

</details>

[Editable diagram](../diagrams/replacement-runs-1446.mmd).

## Straight enumeration and the saved run

A direct reference enumerates every substring and checks every letter against its first. That can take O(n³) time with O(1) extra space. Extending each start until equality breaks reduces repeated checks to O(n²), but many starts inside the same run still repeat work. The running suffix length removes those overlapping checks entirely.

The invariant is that run equals the longest all-equal suffix ending at the current index. On equality, appending the same letter extends exactly that suffix. On mismatch, every longer suffix includes the unequal pair and is invalid. Length 1 is feasible, so assigning 1 is both sound and complete. Best is the maximum of these exact suffix answers and therefore covers every possible final position.

## Full standalone implementation

```java
/** Standalone solution under the official nonempty English-letter contract. */
public final class ConsecutiveRuns {
    public int maxPower(String s) {
        int best = 0, run = 0;
        for (int i = 0; i < s.length(); i++) {
            run = i > 0 && s.charAt(i) == s.charAt(i - 1) ? run + 1 : 1;
            if (run > best) best = run;
        }
        return best;
    }
}

```

The [native file](../native/replacement-runs-1446/ConsecutiveRuns.java) is self-contained. The [judge adapter](../judge/replacement-runs-1446/Solution.java) changes only the class name to Solution. The ordinary signature is `int maxPower(String s)`. This native relies on the official nonnull nonempty lowercase contract. It does not claim the checked replacement library's broader validation or range output.

## Trace leetcode

The first letter, l, starts run=1, best=1. The first e differs, so run stays 1. The second e matches, so run becomes 2 and best becomes 2. Every later adjacent pair differs, so each run resets to 1 while best stays 2. Returning run instead of best would give 1 and lose the middle ee range.

For abbcccddddeeeeedcba, successive maximal runs have lengths 1, 2, 3, 4, 5, 1, 1, 1, 1. The answer is 5 from eeeee, not the final a. A one-letter input returns 1. Five hundred equal letters return 500. These cases exercise initialization, resets and saved history.

## Costs, limits and common mistakes

One pass does constant work per letter, so time is O(n) and extra space O(1). No new string or count array is needed. Best and run never exceed input length, so the official bound fits int. The method does not modify the String.

Do not reset run to zero on a mismatch; the incoming letter already forms a one-letter substring. Do not compare only to the first character of the whole input. Do not merge separated equal-letter runs across a different letter. That would create a subsequence, not a substring.

The independent validator checks 30000 direct-range cases and the length-500 limit. JUnit includes both official examples. Local checks are not an online acceptance claim. For a budget that allows changing other letters, continue to [424](replacement-uniform-424.md); adjacency alone then becomes insufficient. For a supplied multiset to cover, use [76](replacement-cover-76.md), whose objective and counts differ.

Revision question: why can every candidate be represented by a suffix at some iteration? Every substring has an ending index, and the longest equal suffix there is at least as long as every equal substring ending there. Taking the maximum across ends is complete.
