# Replacement window practice

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Verified contract

Official [424. Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) is Medium. Its statement and Java signature were checked on 24 November 2026. It asks for a length, accepts uppercase English text of length 1 through 100000, and permits at most k changes, with 0 <= k <= n. The ordinary judge signature is `int characterReplacement(String s, int k)`.

No Easy or Hard exercise is invented to complete a difficulty list. The source row's teaching is broader than reprinting a problem: it derives the edit cost and compares exact live witnesses with a historical length bound. The explanation and code here are original; local checks are not online acceptance.

![Diagram: Replacement window practice](../05-strings/diagrams/replacement-window-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[424 asks for length] --> B[Uppercase English unit edits]
 B --> C[Derive width minus mode count]
 C --> D[Choose exact or historical state]
 D --> E[Check both official examples]
 E --> F[Local checks are not acceptance]
```

</details>

[Editable source](../05-strings/diagrams/replacement-window-practice.mmd).

## Hints, from a clue to an implementation

First ask what all positions should become inside one fixed candidate range. Next choose the most frequent letter, because every other position costs one change. That gives minimum edits equal to width minus its count. Now ask how this cost changes under extension and removal; this supplies the monotone validity argument.

For the straightforward optimized solution, keep 26 counts, add right and shrink left until the exact cost is affordable. For length only, a historical high is an alternative, but it needs the [record-growth argument](../patterns/replacement-frequency-window.md), not a claim that the live range is valid.

## Original solution and examples

The tested library method below uses the historical length-only version. The [separate ordinary judge assembly](../05-strings/judge/longest-repeating-character-replacement/Solution.java) uses the required instance signature and assumes official inputs. The reusable library validates all units and supports explicit empty/large-budget extensions separately.

```java
    public static int historicalLength(String text, int budget) {
        validate(text, budget);
        int[] counts = new int[26];
        int left = 0, high = 0, best = 0;
        for (int right = 0; right < text.length(); right++) {
            high = Math.max(high, ++counts[text.charAt(right) - 'A']);
            if (right - left + 1 - high > budget) {
                counts[text.charAt(left++) - 'A']--;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
```

For `ABAB`, k=2, keep either A or B and change the other two units. Width four is achievable, and no candidate can exceed the input length. For `AABABBA`, k=1, `AABA` has three A units and one B, so width four is achievable. The [complete trace](../worked-examples/replacement-stale-maximum-trace.md) checks every step and explains the stale final state. Both official outputs are four and both are checked locally in a separately compiled ordinary Java assembly.

The scan takes O(n) time and O(26) extra space. Every iteration adds one unit and removes at most one; high does not need recomputation. The fixed alphabet and length-only result are conditions of this argument. If a caller needs positions or an actual replacement plan, use the [exact template](../templates/replacement-window-template.md).

## Verification and revision

The repository tests compare against independent target-letter mismatch enumeration for all 3280 ternary strings through length seven and all budgets zero through n+1, plus 1200 seeded random full-alphabet cases. They verify exact witness validity, earliest ties, zero budget, whole-input budgets, invalid inputs and 100000-unit stress cases. Tests do not prove correctness outside the uppercase unit-cost contract.

Explain why mode frequency, not distinct count, measures the needed edits. Derive both bounds in the historical proof. Give a final live range that would be an invalid witness even though the returned length is right. Read the [exact-versus-historical comparison](../comparisons/exact-vs-historical-window-maximum.md) before reusing this solution for positions.
