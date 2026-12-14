# Canonical Equivalence Partition

[Hashing](../README.md) | [Repository root](../../README.md)

![Diagram: Canonical Equivalence Partition](../diagrams/canonical-equivalence-partition.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Define relation: same letter counts"] --> B["Prove equivalent inputs give equal keys"]
 B --> C["Prove equal keys imply equivalent inputs"]
 C --> D["Store full immutable keys with consistent hash"]
 D --> E["Append each input occurrence once"]
 E --> F["Partition invariant holds for every prefix"]
```

</details>

## Central idea

Canonicalization replaces many pair comparisons with one complete description per object. The description must identify an equivalence class, not merely make collisions unlikely. For lowercase anagrams, that class is the 26-letter multiset. The map then groups occurrences with equal complete signatures.

I start by writing the relation before choosing a map type. Sorting positions away is valid only because letter order is irrelevant. Losing counts is invalid because repeated letters still matter. Once the key theorem is clear, the lookup loop is ordinary bookkeeping.

## Preconditions and recognition

The relation must be reflexive, symmetric and transitive if the result is meant to be a disjoint partition. Pairwise similarity need not be transitive. For example, "differs in at most one position" can relate aa to ab and ab to bb without relating aa to bb. One representative and one canonical class would not describe that relation correctly.

The key must be deterministic under a fixed contract. Equal keys must mean exactly the same class. Its equality/hash behavior must remain stable while stored. Every original occurrence must still be accounted for, even if two inputs are equal objects or equal Strings.

Recognition clues include grouping rearrangements, deduplicating normalized states under an explicit normalization rule and counting objects with identical structural summaries. A request for a contiguous substring, nearest neighbor or similarity threshold usually needs another argument; the presence of a HashMap in a solution is not enough.

## Correctness in two layers

First prove `equivalent(u,v)` iff `K(u).equals(K(v))`. For a count vector, coordinate equality is letter-multiplicity equality in both directions. For a sorted sequence, the canonical sequence records precisely the multiset. This proves the meaning of a key before a hash table is involved.

Then prove the prefix invariant: after i objects, each processed occurrence appears once in exactly the bucket for its key. Inserting the next occurrence changes only that bucket, which exists or is created. The key theorem ensures the bucket is neither too broad nor too narrow. Termination follows from the finite input iteration. Returning all bucket lists gives the complete partition.

A good hash accelerates lookup. It does not strengthen the theorem. The compiled `Signature` uses content equality after a possibly colliding integer hash. Its private state never changes, and a returned count array is a detached copy.

## Compiled template and worked example

The exact `byCounts` method below is part of [CanonicalBuckets](../src/main/java/atlas/hashing/CanonicalBuckets.java), not isolated pseudocode. Its `Signature` and `freeze` helpers are in that same compiled class. `LinkedHashMap` is chosen for first-class-arrival order, not because canonical grouping requires sorted output.

For `["ab","ba","aab","abb","ab"]`, the first two keys match. The next two each create a new group because their counts differ. The last input appends its distinct index to the first group. The result is `[[0,1,4],[2],[3]]`, retaining the repeated `ab` occurrence. The [ledger](../worked-examples/canonical-bucket-ledger.md) adds empty words and a real numeric collision.

## Costs and variants

For N words, T total lowercase characters and G classes, vector grouping has expected `O(T+26N+N)` time, `O(26G)` key storage and `O(N+G)` returned index storage. Validation and freezing are real passes. Sorting keys trades vector size for per-word sorting and retained character storage. If only class counts are required, store counts rather than all member indices, reducing output membership storage. That is a different method contract, not a reason to omit the index output cost here.

Possible variants retain original objects, original indices, class counts or one representative. Keep each variant's output explicit. A deterministic canonical ID is not the same thing as a stable cryptographic digest. Hash-only probabilistic grouping needs a collision policy and is not used in this library.

## Failure conditions and alternatives

Arrays with identity equality split equal-content classes. Ambiguous serialization merges distinct vectors. A mutable signature can become unreachable under its stored hash. An insufficient summary, such as a presence mask for anagrams, merges classes even if hashing itself is perfect. Sorting the original input destroys original-index meaning.

For tiny inputs, direct representative matching is a useful independent baseline. For a one-pair check, compare frequencies directly without building groups. For subset/required-feature queries, group by the relevant presence set and query compatible signatures rather than asking for exact anagram equality. For arbitrary Unicode text, select the semantic units and normalization policy explicitly before choosing a key.

## Practice and revision

[Valid Anagram 242](../solutions/canonical-anagram-242.md) tests the relation. [Group Anagrams 49](../solutions/canonical-groups-49.md) builds the partition. [Puzzle 1178](../solutions/puzzle-signatures-1178.md) shows a different canonical summary followed by a subset query. None is a personal solved or online accepted claim.

Ask whether a proposed key can split one class, merge two classes or change after insertion. Those are separate failure modes. Read [key versus hash](../comparisons/canonical-key-and-hash-code.md) before using a digest or raw array as the map key.

## Template implementation

```java
public static List<List<Integer>> byCounts(String[] words) {
        validate(words);
        Map<Signature, List<Integer>> groups = new LinkedHashMap<>();
        for (int i = 0; i < words.length; i++) {
            Signature key = new Signature(words[i]);
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(i);
        }
        return freeze(new ArrayList<>(groups.values()));
    }
```
