# Counting Sort and Domain Reduction

![Diagram: counting-domain-choices](../07-sorting-algorithms/diagrams/counting-domain-choices.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose one output contract"] --- B["Stable full records, small range: prefix destinations"]
 B --- C["Only height mismatches: emit expected frequencies"]
 C --- D["Only h-index: capped suffix counts"]
 D --- E["Missing positive, constant workspace: in-place occupancy"]
 E --- F["Huge sparse ordered domain: compare or compress"]
```

</details>

The diagram is a catalogue of alternatives, not an execution sequence.

These methods all connect values to positions or counts, but they do not answer the same question. I choose the information the result needs before paying to preserve a full ordering. A stable permutation, a mismatch count, an h-index and a missing value have different sufficient state.

## Full ordering versus a summary

[Stable counting sort](../07-sorting-algorithms/notes/07-counting-sort.md) returns every original index in ascending key order. It must preserve multiplicity and equal-record order. Its histogram needs R counters, its cursors need R positions and its result needs n indices. Work is O(n + R). A small key range is a precondition, not an optional optimization detail.

[Height Checker](../solutions/height-mismatch-1051.md) only asks how many original positions differ from the sorted values. Frequencies can emit the expected value at each position without storing the expected array. Record identities among equal heights do not affect that answer. Time is O(n + 100), counter space O(100), and the input can remain unchanged. A stable record permutation would do more work and retain more output than required.

[H-Index](../solutions/capped-citations-274.md) asks for the largest threshold with enough qualifying papers. There can be no h larger than n. Values above n can therefore share bucket n without changing any possible answer. Scan from n down while accumulating papers with at least the current citation count. Time and counter space are O(n). This is a suffix-count query, not stable counting-sort distribution.

## Presence and a constant-space requirement

[First Missing Positive](../solutions/positive-occupancy-41.md) asks for a missing value, not sorted records. Among n inputs, the answer is in 1 through n+1. A boolean array for 1 through n would be a simple O(n)-space baseline. The required O(1) auxiliary space rules that out. If mutation is permitted, value v in 1 through n can occupy input slot v-1. Duplicate checks prevent cycles from spinning forever. This is an in-place occupancy encoding, not a general stable sort.

Both direct counts and occupancy use bounded value addresses. Their preservation guarantees differ. The occupancy method rearranges input and does not preserve tie identities. It ignores values outside 1 through n for placement because they cannot fill a relevant missing positive slot. Counting-sort keys cannot be arbitrarily ignored without changing the sorted output.

## Dense range versus sparse keys

| Requirement | Useful choice | Main cost or limitation |
| --- | --- | --- |
| Stable complete ordering, R small | Prefix-destination counting | O(n + R) time and storage |
| Stable complete ordering, R huge | Stable comparison sort | O(n log n) time, usually O(n) workspace |
| Only distinct sparse frequencies | HashMap | Expected counting work, no sorted iteration guarantee |
| Sorted sparse key groups | Compression plus ordered distinct keys | Comparison preprocessing may dominate |
| Small range primitive reconstruction | Histogram rewrite | Loses payload identity unless preserved separately |
| Only positive occupancy, mutable input | Cycle placement | O(n) time, O(1) extra, destroys input order |

A HashMap avoids an R-sized array but does not produce ascending keys on its own. A TreeMap supplies order at O(log d) updates for d distinct keys. Coordinate compression needs an ordered distinct-key mapping. It cannot evade comparison lower bounds merely by renaming keys after sorting them.

## Stability and range traps

Forward placement from exclusive starts is stable. Backward placement from inclusive cumulative ends is also stable. Crossing those conventions reverses ties. A histogram rewrite may look stable on integers because equal primitive values have no observable identity, but attached records expose the loss.

Counting sort has no distribution assumption about how often each allowed key appears. Bucket sort instead groups ranges and sorts inside them; its useful expected bounds depend on distribution and the chosen internal sorting. Radix sort performs several stable digit passes; it can address large full keys through small digit domains. Neither later source row is completed by this comparison.

Choose comparison sorting for a wide sparse interval, direct counts for a manageable dense domain, and a reduced domain only when the answer proves that reduction safe. Revision means stating the output, acceptable mutation, range width, required identity, time and retained storage before selecting the pattern. Use the [practice set](../problem-sets/counting-destinations-practice.md) to test those decisions.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
