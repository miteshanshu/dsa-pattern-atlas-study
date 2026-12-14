# Practice aligned mappings and their limits

[Hashing](../README.md) | [Repository root](../../README.md)

## Choose the preserved relation first

The first two exercises preserve repeated-position structure under symbol renaming. The hard exercise changes the relation: it preserves a multiset of equal-width words in any order. It is included to test when not to use a bidirectional map, not to suggest all three share one algorithm.

![Diagram: Practice aligned mappings and their limits](../diagrams/isomorphic-mapping-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 subgraph A["Same relation, two settings"]
 a["205 Easy<br/>one aligned pair"]
 b["890 Medium<br/>independent candidates"]
 a ~~~ b
 end
 subgraph B["Explicit contrast"]
 c["30 Hard<br/>dictionary multiset<br/>not a positional bijection"]
 end
 A ~~~ B
```

</details>

[Editable source](../diagrams/isomorphic-mapping-practice.mmd).

Official statements, IDs, difficulties, free access and Java signatures were checked on November 26, 2026. Native solutions compile independently and pass local oracle checks. No online judge verdict or personal solve is claimed. The paid-only 1153 candidate was not assigned because its current statement and Java starter were unavailable.

## Easy: 205. Isomorphic Strings

[Official problem](https://leetcode.com/problems/isomorphic-strings/) | [Original solution](../solutions/isomorphic-205.md)

Two nonempty equal-length ASCII strings, up to 50000 symbols. Required concepts: stable symbol equality, consistent function and injectivity. Bidirectional Hash Mapping fits because each aligned pair fixes both partner identities. A character may map to itself. Frequency counts do not preserve the required positions.

<details>
<summary>Hint 1: name the conflict</summary>

Can one source letter need two targets? Can two source letters claim one target? Find separate two-position counterexamples.

</details>

<details>
<summary>Hint 2: retain both owners</summary>

Store source-to-target and target-to-source associations for the processed prefix. Check old values before overwriting either.

</details>

<details>
<summary>Hint 3: finish the proof</summary>

Each accepted pair preserves inverse mappings explaining all earlier positions. A conflict contradicts an earlier fixed pair, so no later choice can repair it.

</details>

## Medium: 890. Find and Replace Pattern

[Official problem](https://leetcode.com/problems/find-and-replace-pattern/) | [Original solution](../solutions/pattern-890.md)

At most 50 lowercase words share the pattern's length, at most 20. Required concepts: independent candidate state and equivalent occurrence signatures. A word matches iff its repeated-position partition equals the pattern's. Previous-occurrence arrays provide a fixed-domain implementation.

<details>
<summary>Hint 1: separate candidate words</summary>

A binding used for one candidate must not restrict the next candidate. Which state must start fresh?

</details>

<details>
<summary>Hint 2: compare repetition history</summary>

At each aligned position, ask where each symbol was previously seen. New symbols must be new together, and repeated partners must share the same previous position.

</details>

<details>
<summary>Hint 3: reserve an unseen marker</summary>

Use previous index plus one in two 26-entry arrays, leaving zero for unseen. After checking equality, write the current index plus one into both slots.

</details>

## Hard: 30. Substring with Concatenation of All Words

[Official problem](https://leetcode.com/problems/substring-with-concatenation-of-all-words/) | [Original solution](../solutions/concatenation-30.md)

The source has up to 10000 letters. There are up to 5000 equal-width words, each at most 30 letters. Required concepts: exact word identity, duplicate multiplicity, aligned windows and frequency repair. This is not an isomorphic string check: changing dictionary words or requiring fixed word order would answer a different question.

<details>
<summary>Hint 1: keep word boundaries</summary>

For width w, a valid start belongs to one of w offsets. Within one offset, advance by whole words rather than one character.

</details>

<details>
<summary>Hint 2: retain multiplicity</summary>

A set loses duplicate required words. Keep required and live counts. An unknown word resets the current aligned window.

</details>

<details>
<summary>Hint 3: repair only the new excess</summary>

Before adding a token, live counts are within their caps. Only the new token can exceed its cap. Remove whole tokens from the left until it fits. If the number held equals the total required count, every required multiplicity is exact.

</details>

## Review route

Start with the [main proof](../notes/14-check-isomorphic-strings.md), trace a reverse collision, compare partner and position state, then solve the first two exercises. Before the hard exercise, say out loud why a bijection is now the wrong contract. [State comparison](../comparisons/isomorphic-maps-signatures-and-counts.md) and the [symbol guide](../comparisons/isomorphic-symbol-boundaries.md) explain the two common boundary mistakes. Practice does not complete later source rows.
