# Complete Keys, Numeric Hashes and Presence Masks

[Hashing](../README.md) | [Repository root](../../README.md)

![Diagram: Complete Keys, Numeric Hashes and Presence Masks](../diagrams/canonical-key-and-hash-code.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three separate meanings"]
 A ~~~ B["Anagram key: full counts, content equality"]
 B ~~~ C["Numeric hash: lookup aid; collisions need full equals"]
 C ~~~ D["Presence mask: different relation, counts intentionally lost"]
```

</details>

## Three values with different jobs

A complete canonical key identifies exactly one intended equivalence class. A numeric hash is a bounded lookup aid for that key. A presence mask is a complete summary only for a relation that ignores multiplicity. These ideas are often all called hashing, which hides the decision that matters.

For `aab` and `abb`, the count keys differ. Their presence masks are equal. That is a bug if the question is anagrams. It is useful compression if a puzzle asks only whether every letter is allowed. The same summary can be correct in one problem and wrong in another.

## Sorted sequence versus frequency vector

Both are exact for lowercase anagrams. Sorting a copy costs per-word `O(L log(L+1))`; counting costs `O(L+26)`, including constructing and hashing the vector. Sorting retains representative key characters. Vectors retain 26 integers per class, even for empty words. Do not assert a measured crossover without benchmarking the actual inputs and implementation.

The new library restricts both methods to lowercase English so the contracts line up. The earlier Strings library separately offers raw-unit and decoded-value sorting. Moving from letters to arbitrary text is a semantic choice before it is a performance choice.

## Content equality versus identity

A normal `Map<int[],...>` is legal Java. Its keys use array identity, not content equality. Two separately created vectors for ab and ba therefore produce two keys unless a wrapper compares their entries. A `List<Integer>` key can provide content equality but must still remain unchanged while stored. A private array wrapper avoids boxing and can enforce immutability by never exposing the original array.

`Signature.counts()` returns a clone. Mutating the clone changes neither equality nor its cached hash. This is tested after lookup. A final field alone would not make an exposed array immutable; final protects the field reference, not the array contents.

## Semantic collision versus numeric collision

An ambiguous count string has a semantic collision: `(1,11)` and `(11,1)` become the same key text without separators. Full String equality cannot recover the discarded boundary. Fix the encoding, not the map.

A numeric hash collision is different. The signature for a and 31 b characters has the same integer hash in the actual `Arrays.hashCode` scheme. The vectors and full keys are different. A map can store both because equality distinguishes them. Replacing the full signature with only that integer would merge them and break the proof.

A presence mask intentionally merges counts. For 1178, `aaab` and `abbb` have the same allowed-letter behavior for every puzzle, so their frequencies can share a mask entry. For anagrams they remain different classes. Repeated input words must still increase the compressed frequency; a set of masks would lose the number of occurrences.

## Costs and choosing

Use frequency keys when a small fixed alphabet is part of the contract. Use sorted-copy keys when their semantic units and per-word sorting costs fit the data. Use direct representative comparisons as a small-input baseline or independent oracle, not as a claimed linear grouping algorithm. Use presence signatures only after proving that counts are irrelevant to the requested predicate.

Expected map operations assume ordinary hashing. Key construction, equality and output are not free. For N inputs and G groups, every returned occurrence contributes to `O(N+G)` output structure. Returning references or indices does not copy all String character arrays. If the output changes to one representative per class, analyze that new output separately.

## Examples, mistakes and revision

`["ab","ba","ab"]` requires three member occurrences in one group. `["aab","abb"]` requires two groups. `["",""]` requires two occurrences in one empty-signature group. These are semantic checks before performance tests.

Do not change from LinkedHashMap to HashMap while promising stable first-arrival group order. Do not sort the input array while returning original indices. Do not call a raw hash collision a failure of the correct full-key implementation. The failure is discarding equality information or changing keys after storage.

Follow the [main note](../notes/11-group-anagrams.md), [partition pattern](../patterns/canonical-equivalence-partition.md) and [practice route](../problem-sets/canonical-anagram-practice.md). Explain why a hash function need not be injective, while a canonical key must be injective over the intended equivalence classes.
