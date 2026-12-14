# Trace physical candidates through a rotation

[Searching chapter](../06-searching-algorithms/README.md) · [Repository](../README.md)

Use values `[4,5,6,7,0,1,2]`. Indices are 0 through 6. The returned coordinate belongs to this array, not the unrotated sequence. Start with low 0 and high 6. The compiled `inspect` method records the before bounds, midpoint/value, decision and next bounds for every probe. The record list is an immutable snapshot.

## Present target 0

Probe 1 uses midpoint 3,value 7. Values 4 through 7 form the sorted left half. Target 0 does not satisfy 4<=0<7, so indices 0 through 3 are impossible. The next interval is `[4,6]`.

Probe 2 uses midpoint 5,value 1. The left half at indices 4 and 5 contains 0 then 1 and is sorted. Target 0 satisfies 0<=0<1. Retain index 4 by setting high 4. The next interval is `[4,4]`.

Probe 3 uses midpoint 4,value 0. Equality succeeds. Return 4 immediately. The found step keeps the current bounds because no further interval is needed. Three probes do not imply that every search of length 7 needs exactly three; an early midpoint match can finish sooner.

## Absent target 3

Probe 1 again sees midpoint value 7 and discards the sorted left half because 3 is below 4. Probe 2 sees midpoint value 1 in interval `[4,6]`. Its sorted left values 0 through 1 do not include 3, so low becomes 6. Probe 3 sees value 2 at index 6. The singleton left half is sorted, but 3 does not fit below its tested midpoint. Low becomes 7 while high remains 6. The interval is empty, so return -1.

That differs from an insertion gap. Search did not compute where 3 would fit in a sorted copy. It proved there is no matching physical position. The caller cannot treat -1 as a valid array index or as the encoded Java Arrays.binarySearch insertion convention.

## Ties reveal the weaker guarantee

For `[1,0,1,1,1]` and target 0, the first low/mid/high values all equal 1. The distinct-only branch could discard the true match. The duplicate-aware method first knows mid 1 is not target 0, then removes the equal endpoint values. The remaining interval `[1,3]` still contains 0. Later ordered-half comparisons locate it.

For an all-equal array and an absent target, repeated endpoint trimming may remove only two entries per step. Constant storage does not imply logarithmic time. A single different target hidden among equal entries also defeats a guaranteed logarithmic bound.

## What tests should assert

Compare returned membership against an independent scan. On distinct rotations, compare the exact unique index too. For duplicate search, an index different from the scan's first match may still be correct. Check the returned value and membership, not a false first-occurrence promise.

For every trace transition, verify that next bounds stay inside the old interval and shrink. Check that a possible target remains within them. Verify midpoint arithmetic and the recorded value. Test the logarithmic probe ceiling only for distinct valid inputs. Mutating the caller array after completion must not rewrite saved scalar steps. No method promises safe concurrent mutation during execution.

![Diagram: Trace physical candidates through a rotation](diagrams/rotated-search-present-missing-and-ties.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Present target 0: start 0 to 6"] --> N1
 N1["Mid 3 value 7: keep 4 to 6"] --> N2
 N2["Mid 5 value 1: keep 4 to 4"] --> N3
 N3["Mid 4 value 0: found index 4"] --> N4
 N4["Missing target 3: keep 4 to 6 then 6 to 6"] --> N5
 N5["Value 2 misses: low 7 exceeds high 6"]
```

</details>

## Related teaching

[Main note](../06-searching-algorithms/notes/09-search-in-rotated-sorted-array.md) · [Modified search](../patterns/rotated-search-modified-binary-search.md) · [Sorted half](../patterns/rotated-search-sorted-half-identification.md) · [Comparison](../comparisons/rotated-search-scan-pivot-and-duplicates.md) · [Practice](../problem-sets/rotated-search-practice.md) · [Solutions](../solutions/rotated-search-33-and-81.md)
