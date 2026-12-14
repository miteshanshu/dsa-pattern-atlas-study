# Minimum Window Substring, count missing occurrences

[Sliding Window](../README.md) | [Repository root](../../README.md)

## The target is supplied, not chosen

[Official Hard 76](https://leetcode.com/problems/minimum-window-substring/) asks for the shortest substring of s that contains every occurrence required by t, including duplicates. Uppercase and lowercase letters are distinct. Both lengths are between 1 and 100000. If no cover exists, return empty. The official tests guarantee a unique answer.

This is not a uniformization problem. No position can be edited. A mode does not measure whether A, B and C are all present. The useful state is each target letter's remaining balance and the total number of missing target occurrences. This is why the same frequency-array tool leads to a different loop direction.

![Diagram: Minimum Window Substring, count missing occurrences](../diagrams/replacement-cover-76.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Initialize target multiplicities] --> B[Add source occurrence]
 B --> C[Reduce needed only for a positive old balance]
 C --> D{Needed equals zero}
 D -->|Yes| E[Score shortest candidate before removing left]
 E --> F[Positive new balance means coverage lost]
 F --> D
 D -->|No| B
```

</details>

[Editable diagram](../diagrams/replacement-cover-76.mmd).

## A direct reference before retained state

Enumerate every source range, recount its occurrences and compare against target multiplicities. That is a simple independent oracle but can take O(m²(m+n)) time if both recounting and target checking are repeated for every candidate. It needs a fixed count array and stores the best positions. Returning a copied substring also has output cost. The new implementation avoids rebuilding balances for overlapping ranges.

Initialize missing[c] to how many copies t requires. Positive balance means shortfall, zero means exactly enough, and negative means surplus source copies. Initialize needed=t.length(), the total missing occurrences rather than the number of distinct required letters. When adding c, if its balance was positive, one required occurrence has arrived, so decrement needed. Always decrement its balance to remember surplus too.

When needed becomes zero, the range covers t. Score before removing left. On removing c, increment its balance; only a positive result means a required occurrence was lost, so increment needed then. Continue shrinking while still covered. Unlike the replacement maximization loop, this one scores during validity and stops shrinking when validity breaks.

## Full standalone implementation

```java
/** Standalone solution under the official nonempty English-letter contract. */
public final class OccurrenceCover {
    public String minWindow(String s, String t) {
        int[] missing = new int[128];
        for (int i = 0; i < t.length(); i++) missing[t.charAt(i)]++;
        int needed = t.length(), left = 0, bestStart = 0, bestLength = Integer.MAX_VALUE;
        for (int right = 0; right < s.length(); right++) {
            char in = s.charAt(right);
            if (missing[in] > 0) needed--;
            missing[in]--;
            while (needed == 0) {
                int length = right + 1 - left;
                if (length < bestLength) { bestStart = left; bestLength = length; }
                char out = s.charAt(left++);
                if (++missing[out] > 0) needed++;
            }
        }
        return bestLength == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLength);
    }
}

```

The [native file](../native/replacement-cover-76/OccurrenceCover.java) and [Solution adapter](../judge/replacement-cover-76/Solution.java) differ only in class name. The official signature is `String minWindow(String s, String t)`. The 128 counter slots cover the official English-letter code units. This is not an arbitrary-Unicode array index contract. The official nonempty t precondition matters: an empty target would need a separate defined policy, not this shrink loop unchanged.

## Trace multiplicity and surplus

For ADOBECODEBANC and ABC, needed begins 3. A, D, O, B, E, C finally provide A, B, C by exclusive end 6. The range ADOBEC covers the target. Score it, then remove A; its balance becomes positive and needed rises to 1, ending repair. Extra D, O and E occurrences are retained as negative balances rather than incorrectly increasing shortfall.

Later A at index 10 restores coverage. Shrinking can discard surplus letters until a required occurrence would be lost. At C index 12, the scan reaches BANC at `[9,13)`, length 4. Removing its B breaks coverage. Best remains BANC. It is not enough to return the last temporarily covered prefix without comparing lengths.

For s=a, t=aa, the initial needed is 2. Adding one a reduces it to 1, so the loop never scores a cover and returns empty. A set-based distinct requirement would incorrectly report success here. For s=BAAC, t=AA, the range AA is valid because both copies are present; removing either required A makes needed positive.

## Correctness and cost

Balances equal required multiplicity minus live source multiplicity. The update order preserves that invariant on both boundaries. Needed equals the sum of positive balances over required letters. Therefore needed == 0 is exactly coverage. Each scored candidate is valid. For each right end, the while loop visits shrinking starts until the first invalid one, so it considers the shortest feasible range ending there. Once a valid earlier start is discarded after scoring, extending it later cannot make it shorter than its already scored form. No globally shortest cover is lost.

Source positions enter and leave at most once. Target initialization takes O(n), source scanning O(m), and the fixed 128 array is constant live space. Constructing the winning substring takes O(answerLength) time and output space. This does not change O(m+n) time because answerLength<=m. Use bestLength==Integer.MAX_VALUE for absence so a valid one-letter result is not confused with no answer. Addition of bestStart+bestLength happens only for an actual source range.

The local comparator updates only on strictly shorter lengths, so equal-length candidates keep the earliest one. That deterministic extension is harmless under the official unique-answer guarantee. The independent direct-range oracle also tests tie cases outside that guarantee to check stable behavior.

All three official examples, duplicate targets, and length-100000 possible/impossible bounds are tested. Another 30000 direct-occurrence cases independently recount candidates. These are local checks, not an online verdict. Review question: why test the old balance before an addition but the new balance after a removal? Addition fills a need only if a deficit existed; removal creates a need only if the resulting balance is positive.
