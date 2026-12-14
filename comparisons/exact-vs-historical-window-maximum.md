# Exact versus historical window maximum

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Same length objective, different state promises

Both implementations solve uppercase unit-cost replacement. They keep the same live frequency array and move boundaries only forward. Their maximum state does not mean the same thing. The exact method recomputes the largest count inside the current range. The historical method keeps the highest count attained earlier and can overestimate the live maximum after removals.

![Diagram: Exact versus historical window maximum](../05-strings/diagrams/exact-vs-historical-window-maximum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[What must the caller receive] --> B[Positions need a valid live range]
 B --> C[Recompute the exact maximum]
 C --> D[Length alone permits historical high]
 D --> E[Prove each growth had a witness]
 E --> F[Never return stale live positions]
```

</details>

[Editable source](../05-strings/diagrams/exact-vs-historical-window-maximum.mmd).

## Exact state

After every removal, scan all 26 counts again. At a score point, `width - liveMaximum <= k` is an actual validity statement about that range. Store original half-open positions when length strictly improves. This returns an earliest longest witness and lets a caller count its actual edits independently. Complexity is O(26n) time and O(26) auxiliary space, including alphabet validation's O(n) scan.

For `AABABBA`, k=1, `[0,4)` is valid. The method does not keep pretending that `[3,7)`, `ABBA`, costs one; its live maximum is two, so that width costs two and must shrink. Updating a maximum by simply subtracting one when a maximum letter leaves is not enough: other letters may tie, and the array needs to be examined or a different maximum structure proved.

## Historical state

Keep high nondecreasing. On relaxed overflow remove one left unit. Retained width never decreases, and a new record width has a valid witness somewhere in the scan. That historical witness proof, not exact current validity, makes the length correct. The [pattern guide](../patterns/replacement-frequency-window.md) proves record growth and completeness separately.

At the end of `AABABBA`, k=1, the historical live range can be `ABBA` with high=3 even though the live maximum is two. Its width four equals the optimum, but the positions are not an answer witness. Do not use this live range to print a replacement plan. Complexity is O(n) time, O(26) extra space, with the same upfront validation.

## Decide from the required output

For positions, use exactRange. For just length, historicalLength is an available alternative with more delicate reasoning. The constant-factor saving is bounded by 26 in this domain. A simpler correctness argument can be worth more than avoiding that scan. If the alphabet becomes arbitrary or costs become weighted, revisit the cost formula and maximum structure rather than changing an array to a map and preserving all claims.

Brute force over each target letter is useful as an independent test oracle, not a large-input replacement. Sorting a candidate can expose a mode but destroys order if used as the working string and repeats work across candidates. No-repeat windows and occurrence-cover windows have different validity rules despite sharing the same pointer shape.

Revision questions: can exact maximum ever exceed historical high? No. Does that inequality prove the final relaxed range valid? No; it only makes the relaxed cost smaller. What supplies soundness for length? Every growth record had a real witness. Why does the exact version use a while loop? It must restore actual validity, not merely nondecreasing candidate width. See the [worked trace](../worked-examples/replacement-stale-maximum-trace.md) and [practice](../problem-sets/replacement-window-practice.md).
