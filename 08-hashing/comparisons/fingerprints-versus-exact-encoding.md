# Fingerprints, verification and exact encoding

[Hashing](../README.md) | [Repository](../../README.md)

A small key may be a lossy fingerprint, a filter followed by exact comparison, or a complete encoding of a bounded domain. I decide which one I have before claiming correctness or speed.

## Shared mechanism, different contracts

All retain compact state to reduce repeated work. A polynomial fingerprint maps a large sequence space to M residues. Different sequences must eventually share a residue. Exact verification keeps access to the input text and compares candidate units. False-positive fingerprints then affect runtime rather than the returned answer.

A ten-letter DNA word has only 4^10 possibilities. A 20 bit key has exactly that many states. Assign two bits per letter and retain all 20 bits. At this fixed width and alphabet, the encoding is injective. Masking a general string fingerprint does not supply the same guarantee.

![Diagram: Fingerprints, verification and exact encoding](../diagrams/fingerprints-versus-exact-encoding.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Fingerprint only"] --> B["Collisions can change answers"]
 C["Fingerprint and unit verification"] --> D["Exact answer; variable candidate work"]
 E["Ten DNA letters, full 20 bits"] --> F["Injective key within this domain"]
 B ~~~ C
 D ~~~ E
```

</details>

[Editable source](../diagrams/fingerprints-versus-exact-encoding.mmd).

These are alternatives, not consecutive processing stages.

## Fingerprints alone

A prefix query compares residues in O(1) after O(n) preprocessing. Accepting equal hashes as equal text can be wrong. A fixed public base and modulus are deterministic. There is no random experiment supporting a fresh failure probability unless the program actually randomizes parameters under a stated model.

Two fixed hashes have more states and can reduce accidental matches in ordinary data. They still compress an unbounded domain. They do not prove equality, and running one fixed computation twice is not two independent random trials.

A typical random-base theorem considers the difference polynomial of two unequal same-length strings over a prime field. A nonzero polynomial of degree d has at most d roots. A uniformly chosen field element then gives a degree-dependent collision bound. The encodings must remain distinct as field coefficients, and input must be independent of the base choice. This is not a universal 1/M bound for every comparison or a security guarantee. Many comparisons require a combined analysis.

## Verified fingerprints

The [library](../src/main/java/atlas/hashing/PolynomialHash.java) verifies actual units before accepting equality. Its answers are exact without a probability assumption. Runtime is not necessarily linear. In search, c equal-hash candidates may each take m comparisons.

For duplicate detection, keeping one arbitrary representative per hash is not enough. A new substring may equal an earlier discarded candidate but differ from the retained one. The [1044 solution](../solutions/rolling-duplicate-1044.md) retains every earlier start in the bucket and checks all candidates until a real duplicate appears. Forced base 1/modulus 2 tests cover this path.

## Exact finite-domain encoding

In [187](../solutions/rolling-dna-187.md), every letter maps to digit 0 through 3. A ten-digit base 4 word lies in [0,4^10). Positional representation is unique at fixed length, even with leading A digits encoded 0. The complete key therefore proves equality for ten valid DNA letters.

The length condition matters. A, AA and AAAAAAAAAA can all encode 0 if length is ignored. The algorithm only records windows after ten letters. Its 20 bit mask discards older digits, not any digit inside the current ten-letter window.

## How to choose

Direct comparison fits small input or few queries. Verified rolling search fits constant working memory and a simple candidate filter. Prefix fingerprints fit nonadjacent repeated queries. Exact bounded encoding fits only a domain whose entire key can be retained. KMP or Z fits one exact search with a linear worst-case requirement.

Prefix arrays retain O(n) memory. Streaming search retains O(1) working state but can cost O(nm). DNA's direct table initializes 4^10 entries even for short inputs. A sparse map avoids that fixed table but adds hashing, boxing and capacity costs.

Neither this fingerprint nor a DNA key is a password hash or cryptographic digest. Their contracts concern algorithmic indexing over declared inputs. Return to the [main note](../notes/17-rolling-hash.md), [incremental guide](../patterns/remove-shift-add-hash.md) and [practice ladder](../problem-sets/rolling-hash-practice.md) before reusing the guarantees elsewhere.
