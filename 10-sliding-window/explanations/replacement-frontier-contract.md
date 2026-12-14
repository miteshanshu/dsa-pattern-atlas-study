# A checked range and replacement plan

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Decide what the caller can verify

`exact` returns the earliest longest half-open range. `plan` adds a target and the actual original indices to change. These are stronger promises than a length. The cost model is one independent change to any uppercase letter for each edited position. No string is changed by these methods.

The [complete core](../src/main/java/atlas/window/ReplacementFrontier.java) and [standalone version](../native/replacement-frontier-template/ReplacementWindow.java) contain all helpers and record types. The standalone file has no package declaration or repository dependency. Compile with Java 17. For the repository demo, run Maven tests and then `atlas.window. ReplacementFrontierDemo` from this module's compiled classes. The [main lesson](../notes/14-longest-repeating-character-replacement.md) derives the boundary rule before this interface.

![Diagram: A checked range and replacement plan](../diagrams/replacement-frontier-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Validate every input unit and budget] --> B[Scan all endpoints and repair exact validity]
 B --> C[Keep earliest longest range]
 C --> D[Count that chosen range again]
 D --> E[Choose first tied modal letter]
 E --> F[Collect ascending non-target indices]
 F --> G[Copy immutable output lists]
```

</details>

[Editable diagram](../diagrams/replacement-frontier-contract.mmd).

## Inputs are checked before any answer is returned

Text must be nonnull. Budget must be nonnegative. Every UTF-16 code unit must lie between A and Z. Empty text is accepted, and a budget greater than length is accepted. This checked library deliberately extends the official nonempty 424 contract. It rejects lowercase, punctuation, spaces, NUL and surrogate code units instead of treating them as new alphabet entries.

`trace` also rejects a negative retention cap. Validation still happens when cap is zero. The validation order is text null check, budget, complete alphabet scan, then cap. If several arguments are invalid, that order determines the first exception. Empty text does not bypass budget or cap checks. No prefix-only validation or early exit can hide an invalid final character.

String offsets count Java char units. Within A-Z, one accepted unit is one letter. That does not make the implementation a general Unicode or grapheme algorithm. No case folding or normalization happens.

## Range, target and edit order

A Range has nonnegative start and end>=start. It does not carry a source string. Public construction accepts empty shapes at other offsets, but every search method returns canonical `[0,0)` for empty input. A Plan is stricter: an empty plan must have `[0,0)`, no target and no edit indices. Nonempty plans require a target code between A and Z. OptionalInt avoids reserving any accepted letter as a sentinel.

Range selection first maximizes length and then minimizes start. Only after that choice does plan select the alphabetically smallest tied mode inside the winning range. It lists every non-target index in increasing order. This is the smallest possible number of edits for that chosen range. It does not prefer fewer edits over an earlier start among equally long ranges. Those are different tie policies.

For `AABABBA`, budget 1, the range is `[0,4)`, target code 65 (A), edits `[2]`. For `ABBA`, budget 2, the range is the whole input. A and B each occur twice, so the target is A and edits are `[1,2]`. Input remains unchanged. The plan says what would be changed, not that those changes were performed.

## The exact scanner is the reusable template

```java
    public static Trace trace(String text, int budget, int cap) {
        validate(text, budget);
        if (cap < 0) throw new IllegalArgumentException("negative cap");
        int[] counts = new int[26];
        int left = 0, removals = 0;
        Range best = new Range(0, 0);
        List<Step> steps = new ArrayList<>();
        for (int right = 0; right < text.length(); right++) {
            counts[text.charAt(right) - 'A']++;
            int target = mode(counts), removed = 0;
            int end = right + 1;
            while (end - left - counts[target] > budget) {
                counts[text.charAt(left++) - 'A']--;
                removed++;
                target = mode(counts);
            }
            removals += removed;
            if (improves(left, end, best)) best = new Range(left, end);
            if (steps.size() < cap) {
                steps.add(new Step(end, left, (char) ('A' + target), counts[target],
                        end - left - counts[target], removed, best));
            }
        }
        return new Trace(best, text.length(), removals, steps);
    }
```

This is an exact extract from the compiled class, not a standalone fragment. It depends on `validate`, `mode`, `improves`, the records and java.util imports. `mode` scans all 26 entries and replaces its winner only on a strictly greater count, which makes alphabetic ties deterministic. `improves` compares length and earliest start. Keep these dependencies when reusing the code.

`exact` calls trace with cap zero and returns its best range. A cap controls saved snapshots only. Every right endpoint is still processed, every repair still happens and validation still scans the whole input. The returned `processed` equals text length even if no steps are retained. `removals` counts actual left movements across the whole scan. The retained list is a prefix of post-repair steps, not a selection of the most interesting steps.

## What a snapshot proves and what it does not

A method-produced Step stores exclusive end, repaired left, exact live target/count/deficit, removals in that iteration and the best range so far. It does not store the full histogram or source string. Independent validation can reconstruct those facts from the original text. A manually created Step can pass shape checks without describing an actual search history.

Plan similarly checks ascending edit bounds, target shape and canonical emptiness. It cannot authenticate that a manually supplied edit index contains the wrong letter, that the target is a mode or that the range is globally optimal. Those promises belong to the method's computation and tests. Do not treat public record construction as verification against an unseen source.

Both Plan and Trace use List.copyOf. Callers cannot add, remove or replace retained entries through these lists. Their contained Integer values, Range and Step records have immutable scalar fields. This is stronger than copying a list of arbitrary mutable objects, but it still does not bind output to a later unrelated string.

## Time and output costs

The scanner takes O(26 n) time, including n additions, at most n removals and a 26-counter mode scan after each. Whole-input validation adds O(n). Live counters and boundaries use O(26) space. Cap c retains O(min(c, n)) Step records, with an additional copied list of the same order during construction. It never preallocates an array of size c, so Integer.MAX_VALUE is not itself an allocation request.

Plan runs exact without diagnostics, counts the winning range again and scans it once more to collect edits. Time stays O(26 n), but returned edit indices can use O(n) space. The range-only exact method has constant live/output space apart from small fixed records. Allocating a temporary best Range on improvement does not retain all earlier ranges.

Widths never exceed String length, an int. Use `end-left-count`, not `count+budget`, because a valid huge budget can overflow an addition. In the quadratic reference, the final-end guard stops the loop before incrementing Integer.MAX_VALUE. The inner break on an invalid cost is justified by extension monotonicity, not an assumption that future letters are different.

## Questions before changing this interface

If the alphabet becomes arbitrary, how is a symbol defined and how is its current maximum maintained? If changes have weights, what replaces width minus mode count? If callers require the fewest edits across all longest ranges, where does that criterion belong in the comparator? If diagnostics must record every removal, is one post-repair Step still enough? Each change alters a stated contract. It is not a safe cosmetic refactor.
