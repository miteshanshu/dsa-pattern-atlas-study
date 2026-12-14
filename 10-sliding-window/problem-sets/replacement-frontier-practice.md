# Replacement-window practice and a cover contrast

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Build the state from the operation

These three verified contracts move from an equal run to a replacement budget and then to a different frequency objective. The native classes are original implementations under each official contract. Their packaged copies are exercised by JUnit, exact judge adapters compile separately, and independent direct-range oracles test behavior. No online acceptance or personal solve history is claimed.

The checked [ReplacementFrontier library](../src/main/java/atlas/window/ReplacementFrontier.java) has a broader interface than the official problems: empty text and oversized budgets are accepted there. The native solutions below rely on their official nonempty alphabet constraints and do not claim that same validation contract.

![Diagram: Replacement-window practice and a cover contrast](../diagrams/replacement-frontier-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[1446 has no allowed edits] --> B[Track adjacent equal run length]
 B --> C[424 allows independent unit edits]
 C --> D[Track width minus exact modal count]
 D --> E[76 supplies required occurrences]
 E --> F[Track missing multiplicity and minimize cover]
```

</details>

[Editable diagram](../diagrams/replacement-frontier-practice.mmd).

## Easy 1446, Consecutive Characters

[Official problem](https://leetcode.com/problems/consecutive-characters/) asks for the maximum length of a nonempty substring containing one unique character. Input is lowercase English text of length 1 through 500. Examples are leetcode returning 2 and abbcccddddeeeeedcba returning 5. There is no replacement budget.

Recognition comes from adjacent equality. A maximal equal-letter run is enough; a 26-count array would obscure the simpler state. This is the zero-edit shape of uniformity, but the alphabet differs from the uppercase checked library. Do not pass lowercase text into that library and call a rejection a failed official solution.

<details><summary>Hint 1, what can extend a run?</summary>

Only a letter equal to the immediately previous letter keeps every position in the current run equal. A different letter ends that run.

</details>

<details><summary>Hint 2, what state survives a change?</summary>

Keep the run ending here and a separate best. On a mismatch, the new run has length 1, not zero.

</details>

<details><summary>Hint 3, pin down the update</summary>

If i>0 and s[i]==s[i-1], increment run; otherwise set run=1. Update best after that assignment. The first letter is a one-letter run.

</details>

Read the [run explanation and full native class](../solutions/replacement-runs-1446.md). Complexity is O(n) time and O(1) extra space.

## Medium 424, Longest Repeating Character Replacement

[Official problem](https://leetcode.com/problems/longest-repeating-character-replacement/) permits at most k independent changes to uppercase English letters. Input length is 1 through 100000 and 0<=k<=n. ABAB with k=2 returns 4; AABABBA with k=1 returns 4. The official output is length, not positions or an edit list.

Frequency Counting + Window fits because the minimum edits inside a range are width minus its maximum occurrence count. Exact live counts make every scored range feasible. A historical high is an alternative only after its separate length proof; it is not needed to meet the fixed-alphabet linear-time target.

<details><summary>Hint 1, choose the final letter</summary>

For one range, replacing letters already equal to the target wastes work. Which target leaves the most positions unchanged?

</details>

<details><summary>Hint 2, turn that into an exact cost</summary>

If width is w and a mode occurs f times, w-f positions need changing. Prove extension cannot lower that number before retiring a start.

</details>

<details><summary>Hint 3, keep the mode exact</summary>

Add the incoming count. While width-liveMaximum exceeds k, remove the outgoing count and rescan all 26 counters. Then score the current width into a separate best.

</details>

Read the [full original exact-mode solution](../solutions/replacement-uniform-424.md). It uses O(26 n) time and O(26) extra space under the official alphabet. That is O(n) with a fixed factor of 26, not quadratic.

## Hard 76, Minimum Window Substring

[Official problem](https://leetcode.com/problems/minimum-window-substring/) asks for the shortest source substring containing every target occurrence, including duplicates. Source and target contain uppercase and lowercase English letters, each length 1 through 100000. The contract guarantees a unique answer. If no cover exists, return the empty string. ADOBECODEBANC with ABC returns BANC; a with a returns a; a with aa returns empty.

This is a contrast, not a replacement operation. There is a supplied multiset, no editing budget, and the objective is minimum rather than maximum. Track total missing target occurrences. Add right to reach a cover, then score and remove left while still covered. Copying the replacement loop's condition would reverse the useful movement.

<details><summary>Hint 1, keep multiplicity</summary>

Target aa needs two source a occurrences. A set of required letters loses that fact. Uppercase A and lowercase a are different.

</details>

<details><summary>Hint 2, interpret negative balances</summary>

Initialize missing[c] to target multiplicity. Adding c reduces needed only when its balance was positive. Decrement the balance even when it becomes negative, so surplus occurrences are remembered.

</details>

<details><summary>Hint 3, shrink at the right moment</summary>

While needed==0, save a shorter candidate before removing left. Increment the outgoing balance; if it becomes positive, one required occurrence was lost. Continue expanding right after that.

</details>

Read the [cover solution and its separate invariant](../solutions/replacement-cover-76.md). Time is O(m+n) plus construction of the returned substring, and the fixed ASCII count array is constant live space under the official English-letter domain. The returned string itself can use O(m) output space.

## What the independent checks cover

Each native class passes 30000 independently generated direct-range cases and its official maximum lengths. The 424 oracle enumerates ranges and all target letters rather than calling the same sliding loop. The 76 oracle recounts every candidate's multiplicities from scratch; the local implementation keeps earliest ties even though official test answers are unique. Examples and extreme budgets are explicit JUnit cases. These are local results, not judge verdicts.

The full library and exact standalone also pass 27884 exhaustive small three-letter/budget cases and 30000 random inputs, including empty text and Integer.MAX_VALUE budgets. Their stronger range, plan and capped-trace checks are additional evidence, not a replacement for the individual native contracts.

Revision task: explain what is counted in each problem without drawing pointers first. For 1446 it is the current equal run. For 424 it is the mode deficit. For 76 it is the target-occurrence shortfall. Only after that choice should the boundary rule become obvious.
