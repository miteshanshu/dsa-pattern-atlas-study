# Longest Repeating Character Replacement, exact live mode

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Match the official length contract

[Official Medium 424](https://leetcode.com/problems/longest-repeating-character-replacement/) gives uppercase English text of length 1 through 100000 and budget 0<=k<=n. One operation changes any position to another uppercase letter. Return the longest possible uniform substring length after at most k operations. ABAB with k=2 returns 4; AABABBA with k=1 returns 4.

The original solution here intentionally recomputes the live mode. It does not need the more delicate historical-high invariant to achieve linear time under a fixed 26-letter alphabet. The [checked library](../src/main/java/atlas/window/ReplacementFrontier.java) separately adds positions, plans, empty-input extensions and diagnostics. This judge method returns only the requested int.

![Diagram: Longest Repeating Character Replacement, exact live mode](../diagrams/replacement-uniform-424.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Add incoming occurrence] --> B[Recompute the exact live maximum]
 B --> C[While deficit exceeds budget remove left]
 C --> D[Recompute maximum after every removal]
 D --> E[Stop only when exact deficit fits]
 E --> F[Score the repaired width into saved best]
```

</details>

[Editable diagram](../diagrams/replacement-uniform-424.mmd).

## Derive the cost and discarded starts

For width w and target count f, changing every non-target letter costs w-f operations and no fewer can work. Choose a target of maximum live count to minimize that cost. Enumerating ranges and all targets provides an independent direct reference. A running histogram for each start reduces the reference to O(n²+26 n), but still repeats overlapping ranges.

Appending one letter increases width by 1 and maximum by at most 1, so cost cannot fall. Removing one letter decreases width by 1 and maximum by at most 1, so cost cannot rise. Once a start is invalid, future right extensions cannot rescue it. Therefore the left boundary only moves forward. After all repairs, the retained range is feasible and every earlier start is invalid for this end. Score its width into a separate best.

## Full standalone implementation

```java
/** Standalone solution under the official nonempty English-letter contract. */
public final class UniformReplacements {
    public int characterReplacement(String s, int k) {
        int[] counts = new int[26];
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            counts[s.charAt(right) - 'A']++;
            int maximum = maximum(counts);
            while (right + 1 - left - maximum > k) {
                counts[s.charAt(left++) - 'A']--;
                maximum = maximum(counts);
            }
            int length = right + 1 - left;
            if (length > best) best = length;
        }
        return best;
    }

    private static int maximum(int[] counts) {
        int result = 0;
        for (int count : counts) if (count > result) result = count;
        return result;
    }
}

```

The [native file](../native/replacement-uniform-424/UniformReplacements.java) uses only the standard language. The [Solution adapter](../judge/replacement-uniform-424/Solution.java) preserves its method and helper bytes. The official signature is `int characterReplacement(String s, int k)`. Native preconditions are the official uppercase nonempty domain and valid budget, not arbitrary strings.

## Why rescanning after a removal matters

For AABABBA, k=1, after AABA the saved best is 4. Adding B makes AABAB with deficit 2. Removing the first A gives ABAB, whose live maximum is 2 and deficit is still 2. Recompute and remove another A to get BAB, deficit 1. At the end, exact repair leaves BBA, width 3, while best remains 4. The [complete ledger](../worked-examples/replacement-frontier-ledger.md) gives every post-repair count.

A wrong scalar update can claim ABAB costs one by retaining the old high 3. Historical high can solve length with a different proof, but it is not the meaning of maximum in this implementation. The while loop restores actual feasibility, and the best variable preserves earlier larger ranges.

## Correctness and complexity

Soundness follows from the exact deficit check before scoring. For completeness, take any optimal `[a,b)`. The scanner cannot pass a by end b because retiring a requires that prefix to be invalid, and extensions cannot lower its cost. Thus at end b the retained range is at least as long as the optimum. Since it is feasible, it cannot be longer. Best over all ends is correct.

Each of n positions enters once and leaves at most once. Each maximum call scans exactly 26 counters. Time is O(26 n), which is O(n) for the stated alphabet, and auxiliary space is O(26). No substring is constructed and no input is changed. All counts and widths fit int under n<=100000. The budget is compared by subtraction rather than potentially overflowing `maximum+k`.

At k=0, the result is the longest equal run. With enough budget, the whole string can be made uniform. All-equal input works without shrinking. One character returns 1. The native is not a validation wrapper for null, lowercase, surrogates or negative k; use the checked library when that contract is needed.

The independent validator enumerates each candidate and all target letters in 30000 cases, plus length-100000 bounds. Official examples and local library cross-checks are JUnit cases. No judge verdict is claimed. Revision question: why is O(26 n) still preferable to casually using a map and claiming the same fixed bound? The alphabet restriction justifies both the array and its constant scan cost; an arbitrary alphabet needs a new analysis.
