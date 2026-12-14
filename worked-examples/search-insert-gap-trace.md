# Trace the gaps rather than searching for a missing element

[Searching chapter](../06-searching-algorithms/README.md) · [Repository](../README.md)

The input `[1,3,5,6]` has element indices `0..3` and gaps `0..4`. Gap `0` is before the first element. Gap `4` is after the last. A result at either edge is a successful answer to an insertion query.

![Diagram: Trace the gaps rather than searching for a missing element](diagrams/search-insert-gap-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values 1,3,5,6 and target 2"] --> B["Low 0 high 4: value 5 at index 2"]
 B --> C["Low 0 high 2: value 3 at index 1"]
 C --> D["Low 0 high 1: value 1 at index 0"]
 D --> E["Low 1 high 1: no more probes"]
 E --> F["Gap 1 is the answer, not last middle 0"]
```

</details>

## Missing in the middle

For target `2`, record each state before its probe:

| State | Probe and decision |
| --- | --- |
| low 0, high 4 | middle 2, value 5 is not smaller. Set high 2. |
| low 0, high 2 | middle 1, value 3 is not smaller. Set high 1. |
| low 0, high 1 | middle 0, value 1 is smaller. Set low 1. |
| low 1, high 1 | No undecided elements. Return gap 1. |

At the end the selected prefix `[1]` is smaller than `2`; the suffix `[3,5,6]` is not. The final middle happened to be `0`. Returning that stale probe would be wrong. The answer comes from the meeting boundaries.

## Present does not mean return immediately

With target `5`, the first middle is index `2`, an equal value. Keep it as a possible boundary with high `2`. The next middle is `1`, value `3`, so low becomes `2`. Return `2`. On distinct input an equality shortcut could work, but the same shortcut loses the before-equals guarantee on `[1,3,3,3,6]`.

For that duplicate input and target `3`, the states are `[0,5)`, probe `2` equal, then `[0,2)`, probe `1` equal, then `[0,1)`, probe `0` smaller, then `[1,1)`. Return `1`. The first encountered equality was at `2`, not the answer.

## Past the end and before the beginning

For `[1,3,5,6]`, target `7` probes index `2` then `3`, leaving low `4` and high `4`. There is no read at `4`. For target `0`, every probe takes the high branch, eventually returning `0`. On an empty array the initial state already has low equal to high, so there are no probes at all.

The result is not proof of presence. If target `2` returned `1`, reading the value there gives `3`, not `2`. A caller asking both questions needs a guarded equality test.

## Absolute indices in a selected range

Take `[99,1,3,3,8,-99]` and selected range `[1,5)`. Only that range is ordered. For target `3`, the answer is absolute gap `2`, while the count of selected values smaller than the target is `2 - 1 = 1`. The outside sentinels `99` and `-99` do not belong to this query. A whole-array binary search is unjustified.

The states are low `1`, high `5`, middle `3` equal, then low `1`, high `3`, middle `2` equal, then low `1`, high `2`, middle `1` smaller. Return `2`. For the empty slice `[3,3)`, return `3` for every target, even one outside int range.

A gap that is valid locally does not make the whole array ordered after insertion. This is why the copy helper's premise covers the whole array, not an arbitrary locally sorted range.

## Inspect the actual mutation boundary

The copy helper on `[1,3,5,6]`, target `2`, first finds gap `1`. It allocates five slots, copies the prefix `[1]` into slots before `1`, writes `2` at slot `1`, then copies the old suffix to slots starting at `2`. The output is `[1,2,3,5,6]`. The original four slots are unchanged. Finding the gap took three comparisons; copying still moved all four original values.

If the target already exists, the helper still inserts one extra value. It is not a set update and does not deduplicate. An output array can be changed by its owner without changing the input. This ownership property is checked separately from sorted output.

## Virtual maximum versions

For first-bad version with `n = Integer.MAX_VALUE`, no array is allocated. Start low `1`, high `2147483647`. The first middle is `1073741824`, computed without summing the two endpoints. If only the final version is bad, every earlier probe advances low until it meets high. No callback sees version zero, a negative number or a value above n. At most 31 calls are needed. For `n = 1`, the existence promise already identifies the only version, so zero callback calls suffice.

The local tests check each callback argument and its call count. They do not claim the helper can diagnose a lying or nonmonotone service in logarithmic calls. The [practice solutions](../solutions/search-insert-35-and-278.md) keep that promise visible.
