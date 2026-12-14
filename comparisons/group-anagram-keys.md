# Choosing a Group Anagrams key

[Main lesson](../05-strings/notes/06-group-anagrams.md) | [Root](../README.md)

Both strategies assign one class identifier to a word. Neither needs the word's original positions to define the class. Both retain the original String as an output member and use a map to find a bucket. Their different requirements belong in the key, not hidden in the choice of collection.

![Diagram: group key contracts](../05-strings/diagrams/group-key-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose value equality before building a key"] --> B["Lowercase English: 26 private counts"]
 B --> C["Raw units: sorted char copy"]
 C --> D["Decoded values: sorted int copy"]
 D --> E["Use the method for that chosen contract"]
 E --> F["Hash finds candidates; full equality decides the bucket"]
```

</details>

[Editable source](../05-strings/diagrams/group-key-contracts.mmd).

## Equality first

### Lowercase English

Use the private 26-count vector through `lowercaseFrequency`. Uppercase and punctuation are invalid for this method.

### Exact UTF-16 units

Use a sorted char-copy String through `sortedUnits`. Surrogate units need not stay paired. This compares raw units, not decoded values.

### Java-decoded values

Use sorted ints and delimiter encoding through `sortedCodePoints`. Decoding is not normalization or grapheme segmentation.

The unit and decoded-value methods agree on ordinary lowercase text. They can disagree on malformed surrogate sequences. A high surrogate followed by a matching low surrogate decodes to one supplementary value. Reversing their order leaves two unpaired values. Their raw unit multisets agree, but their decoded-value multisets differ.

Case folding or accent normalization is neither added nor inferred. A and a are different. The precomposed é and e plus a combining accent are different under both raw contracts. If a product asks for normalized user-facing text, first define the required normalization and revise the key theorem around that operation.

## Cost and selection

The frequency method costs expected O(T+26N), stores 26 counters per group, and is a good fit for 49's fixed alphabet. Sorted-unit keys cost expected O(N + sum k_i log(k_i+1)) and retain representative key text. For very short words, the fixed 26 counters can occupy more space than a short sorted String key. Asymptotic time does not settle every storage tradeoff.

Neither map strategy has free hashing. A frequency key reads 26 counts; a new String key may need a full hash scan, and equality can inspect the full key. State ordinary well-dispersed hashing when using expected bounds. Do not promise constant work per word when that word itself needs scanning.

## Ordering, ownership and collisions

LinkedHashMap preserves first insertion order. Each bucket's ArrayList preserves member order. Both choices implement this library's stable output contract. The official problem permits any order, so a judge does not require these stronger guarantees. Keep the stronger behavior in tests if the documentation promises it.

The array of input references is unchanged. Returned lists are fresh, but String objects are reused because they are immutable. Clearing a returned bucket cannot remove input elements or change a fresh future call. It only changes that result. This is useful ownership behavior to test explicitly.

A map hash collision is harmless when full equality remains available. Aa and BB share a Java String hash, yet sortedUnits must place them in different groups. In contrast, using their hash values as the entire key merges them incorrectly. A mutable vector can be worse, changing both lookup and class identity after insertion.

## When neither optimized key is needed

With only a handful of words, representative comparison is a reasonable baseline. It teaches the partition before adding canonicalization. It can also check key-based implementations independently. For large collections with many distinct groups, repeated comparisons become expensive. That is the repeated work canonical keys remove.

If the task asks for one pair's equality, the previous [Anagram Checking lesson](../05-strings/notes/05-anagram-checking.md) is enough. If it asks for a permutation appearing inside a longer String, neither whole-word grouping method maintains the required moving range. That later problem needs a different state contract.

The decision is therefore to settle equality, alphabet, output ordering and ownership first. Then compare construction and storage costs. The [frequency guide](../patterns/group-anagrams-frequency-keys.md), [sorted guide](../patterns/group-anagrams-sorted-keys.md) and [practice 49](../problem-sets/group-anagrams.md) keep those choices visible.
