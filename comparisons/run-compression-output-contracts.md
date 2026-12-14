# Choose a Run Representation from Its Contract

[String chapter](../05-strings/README.md) | [Repository root](../README.md)

## The grouping can stay the same while the output changes

All these methods discover maximal adjacent equal runs. The right choice depends on whether the caller needs a mutated array, an independent result, reconstruction or only a statistic. Counting all equal symbols globally is not a substitute because it changes the groups.

![Diagram: Choose a Run Representation from Its Contract](../05-strings/diagrams/compression-contract-choice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Find maximal consecutive runs] --> B[Need only a longest run: retain a maximum]
 B --> C[Need encoded output without mutation: allocate]
 C --> D[Need specified in-place prefix: prove size bound]
 D --> E[Need reconstruction: retain structured boundaries]
 E --> F[Do not use a global frequency map for adjacency]
```

</details>

[Editable source](../05-strings/diagrams/compression-contract-choice.mmd).

| Need | Method | Time | Extra storage |
| --- | --- | --- | --- |
| Preserve caller, judge notation | allocated | O(n+1) | O(n+1) worst case |
| Mutate existing buffer, logical prefix | inPlace | O(n+1) | O(1) auxiliary |
| Reconstruct arbitrary code units | runs | O(n+1) | O(g+1) records |
| Expand g records to L units | expand | O(g+L+1) | O(L+1) result |
| Longest equal consecutive run | max run | O(n+1) | O(1) auxiliary |

The max run row uses `longestRun`. Here g is the group count. An unchanged caller array is not a free feature: the allocated method uses a builder and fresh output. A shorter logical prefix is not a smaller allocated input array. Structured records may cost more memory on alternating data even though their count is compact on a long uniform run.

## Two pointers versus a sliding window

A sliding window often tracks whether a candidate range satisfies a changing constraint and searches for a best length. Compression must process every maximal equal run exactly once. End only moves across the current equal group, and no left boundary is moved repeatedly to repair a frequency constraint. Both have monotonic pointers, but their invariants are different.

For Consecutive Characters, output is only the maximum run size. Writing an encoded buffer would add work without helping the answer. For String Compression, a maximum alone loses all but one group and cannot produce the required output. Read the requested result before choosing a familiar template.

## Two pointers versus a frequency map

`aabaa` must preserve two a runs around b. A map combines both into a count 4 and cannot recover their positions. Sorting has the same conceptual failure: it changes adjacency. A frequency map fits total multiplicities, not ordered consecutive compression. [Anagram groups](../05-strings/notes/06-group-anagrams.md) illustrate a different order-insensitive requirement.

## In-place notation versus a codec

The judge notation is a requested transformation and has an exact expected prefix even when literal digits make decoding ambiguous. That does not make the algorithm wrong for the judge. It makes a universal round-trip claim wrong. If reconstruction matters, retain run boundaries through structured fields or a separately specified serialization grammar. The [structured guide](../patterns/structured-run-length-encoding.md) gives the a12 collision and a checked decoder.

## A practical selection rule

I first ask whether adjacency matters, then what must be returned and whether the source may change. After that I check whether one group's output fits its consumed span. That last inequality chooses whether forward in-place writes are safe. The [main lesson](../05-strings/notes/16-string-compression.md), [trace](../worked-examples/compression-read-write-trace.md) and [verified practice](../problem-sets/string-compression-practice.md) make those decisions explicit.
