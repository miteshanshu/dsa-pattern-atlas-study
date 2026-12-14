# Bounds versus ranked state

A minimum and maximum tell me the outside values. They do not tell me which value comes next. Before adding another variable, I need to know whether the answer is another distinct value or another occurrence.

Read [Maximum & Minimum Element](../04-arrays/notes/03-maximum-and-minimum-element.md), [Second Largest / Smallest](../04-arrays/notes/04-second-largest-smallest.md), [Single-Pass Tracking](../patterns/single-pass-tracking.md) and [Multiple Variable Tracking](../patterns/multiple-variable-tracking.md). The last two names overlap. The useful comparison is the information each state retains, not a supposed competition between pattern names.

## What one pair has discarded

Inputs `[0,4,9]` and `[0,7,9]` have the same minimum zero and maximum nine. Their second distinct ranks are four and seven. A final `(min,max)` pair is identical for both inputs and therefore cannot alone reconstruct that answer. A second scan can recover it from the original input. A one-pass result needs additional retained rank state.

![Diagram: bounds vs ranked state](diagrams/bounds-vs-ranked-state.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input A: 0, 4, 9<br/>Input B: 0, 7, 9"] --> B["Both global summaries<br/>minimum 0; maximum 9"]
 B --> C["But the second distinct ranks differ<br/>A: second min 4; second max 4<br/>B: second min 7; second max 7"]
 C --> D["Global bounds discarded<br/>the needed interior value<br/>More rank state is necessary"]
 D --> E["Another separate choice<br/>9, 9, 4 has second largest<br/>distinct 4; positional 9"]
 style D fill:#e5f2ed,stroke:#347568
```

</details>

[Editable information-loss comparison](diagrams/bounds-vs-ranked-state.mmd). The last case changes the duplicate policy, which is a separate decision from how many scans to perform.

## Choose the contract first

### Global bounds and first indices

The previous source note retains minimum, maximum and their first original indices. Strict updates preserve the first index on equality. Those indices explain where a bound first appeared. They do not supply the next distinct value or a second occurrence.

### Second distinct values

Ignore equal copies for ranking. `[9,9,4]` has second distinct largest four. `[7,7]` has no second distinct rank. Presence flags or OptionalInt distinguish that missing answer from a valid negative endpoint. Both minimum and maximum sides need their own invariant.

### Second sorted occurrences

Keep occurrences from different positions, even if their values match. `[9,9,4]` has positional second largest nine. `[7,7]` has positional second smallest and largest seven. The two-scan baseline excludes one chosen extreme index, not every matching value.

### A pair objective rather than a returned rank

The [product practice](../problem-sets/maximum-product-of-two-elements-in-an-array.md) asks for a derived score from two different indices. Under positive official values, two largest occurrences maximize the shifted product. A second distinct value would wrongly discard a useful duplicate five. Under a separately labelled signed extension, the two smallest occurrences also matter.

## Separate scans versus tracking

Finding final bounds and then scanning for the next strict candidate takes Theta(n) time and O(1) state. A one-pass distinct pair also takes Theta(n) and O(1), but carries more coupled state during the scan. The change is pass count. It is not a quadratic-to-linear improvement.

The same applies to [Third Maximum Number](../problem-sets/third-maximum-number.md). Up to three full scans are still linear because three is fixed. One-pass top-three state avoids rereads at the cost of more demotion cases. The fallback remains maximum when fewer than three distinct values exist.

The product practice has a genuinely different baseline. Inspecting every i<j pair takes Theta(n^2). A constant-size endpoint summary reduces that work to Theta(n). Do not generalize that win to a baseline that was already a constant number of whole-array scans.

## Proof and ownership tradeoffs

A two-pass proof can use the final minimum as a fixed threshold. A one-pass proof must show how the threshold and its next rank change together. When a new minimum arrives, the old minimum is the best possible second-smallest candidate. That old value has to survive the write.

Neither approach needs sorting or input mutation. Sorting a fresh copy is useful as an independent test oracle, but allocates linear copied storage and is not what these production methods do. Sorting the caller's original input would violate their read-only contract. Returning a rank alone also does not preserve the original index that supplied it.

A positional result can be present when a distinct result is absent. No amount of testing can fix a method whose equality rule answers the wrong contract. Make the method name and example settle that issue before discussing speed.

## Limits and checking the choice

Fixed two- or three-rank state does not support arbitrary k, every sorted value, all earlier positions, or a new historical range query. An ordered buy-before-sell pair is another restriction that global top values do not enforce. These examples do not mark later source rows complete.

The core oracle uses a TreeSet for distinct ranking and a sorted copy for positional ranking. The third-rank oracle independently orders unique values. The pair oracle uses BigInteger and all distinct-index pairs, so it also checks arithmetic width. Tests include duplicates, all-equal arrays, full-int endpoints, missing state, late promotions and unchanged input.

## Revision and interview checks

Could two different inputs share this state but need different answers? Am I retaining values or positions? Do equal values occupy separate ranks? Can I reread the input? Is the baseline already linear? Does changing the input domain invalidate the objective's monotonicity? Which discarded fact would the next query need?

[Source note](../04-arrays/notes/04-second-largest-smallest.md) | [Mapped guide](../patterns/multiple-variable-tracking.md) | [Recognition guide](../PATTERN-RECOGNITION.md) | [Repository root](../README.md)
