# Choose the information to preserve

[Hashing](../README.md) | [Repository root](../../README.md)

## The data structure does not define the problem

HashMap can store partners, previous indices, canonical names or counts. The meaning of each value determines which question it can answer. A map is not a general certificate that two strings match.

![Diagram: Choose the information to preserve](../diagrams/isomorphic-maps-signatures-and-counts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 subgraph A["Aligned renaming"]
 a["Partner maps<br/>actual renaming witness"]
 b["Previous positions<br/>occurrence-chain equality"]
 c["Canonical names<br/>partition key"]
 a ~~~ b
 b ~~~ c
 end
 subgraph B["Different questions"]
 d["Frequency counts<br/>multiplicity, not position"]
 e["Hash code alone<br/>bucket, not equality proof"]
 d ~~~ e
 end
 A ~~~ B
```

</details>

[Editable source](../diagrams/isomorphic-maps-signatures-and-counts.mmd).

## Partner maps

Two inverse maps preserve which actual target symbol belongs to each source. They reject one-to-many and many-to-one conflicts as soon as they occur. Expected time is O(n), map state O(d), and an immutable returned witness adds O(d) copy work. Choose this when the actual relabeling matters. The [pattern proof](../patterns/bidirectional-symbol-mapping.md) explains why observed-target coverage follows automatically.

## Previous positions

Each side stores its own last-seen index. Equal current prior positions preserve occurrence chains. This uses expected O(n) time and O(d) state without copying a witness, but the state is not a source-to-target map. It is a compact Boolean-check route. Never reuse last-seen window intuition: there is no shrinking interval and no monotone left boundary here. The full prefix remains relevant.

## Canonical names

Assign names in first-appearance order. Equal canonical arrays exactly capture equality partitions. This supports grouping many sequences by the same structure. The naming map takes O(d) state and the output O(n) space. A full key must use value equality, not an int array's reference equality. If a future grouping API uses arrays as keys, it needs a proper immutable equality wrapper. The current library only returns detached arrays and does not pretend Java arrays compare by contents in a HashMap.

## Counts do not preserve positions

[1,1,2,2] and [8,9,8,9] have the same frequency multiset, two symbols appearing twice each. They are not isomorphic because the first source symbol would need both 8 and 9. Conversely [1,1,2] and [9,9,8] are isomorphic despite different literal symbol counts by key. Isomorphism compares equality partitions, not the original key names.

Anagrams preserve symbol identity and multiplicity while discarding position. Isomorphism preserves repeated-position structure while allowing symbol renaming. Neither relation implies the other. Compare aa with bb for isomorphic but not anagram, and aabb with abab for anagram but not isomorphic. [Canonical hashing](../notes/11-group-anagrams.md) teaches anagram keys under its own contract.

## Fixed-domain tables and collisions

Arrays avoid boxed hash entries when the alphabet is explicitly bounded. A table initialization cost is O(A) for alphabet size A, followed by O(n) scanning. Calling this O(1) auxiliary space is justified only when A is a fixed contract constant, not when A grows with the input. Use zero as unseen only with an encoding that cannot confuse a real value with absence.

A numeric hash is a bucket selector, not a complete pattern. Distinct strings or signatures may share it. Full equality is still required. Sorting loses position, and a distinct-value set loses both multiplicity and position. Choose the state from the required relation, not from which class is easiest to import.

## Practice and revision

Read the [worked ledger](../worked-examples/isomorphic-binding-ledger.md) and [symbol guide](isomorphic-symbol-boundaries.md). Explain which representation can return a renaming witness, which can group equivalent sequences, and which answers only a different count question. [Hard30](../solutions/concatenation-30.md) intentionally needs full word multiplicities and arbitrary word order rather than any symbol bijection.
