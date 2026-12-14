# HashMap Basics Practice

[Repository](../../README.md) | [Main note](../notes/01-hashmap-basics.md)

## Three different values behind one key

A lookup table can point to an earlier index, a time history or an owned node. The outer map operation looks similar, but the stored value and the correctness proof differ. These exercises show why choosing a map is only the start of the solution.

![Diagram: hashmap-basics-practice](../diagrams/hashmap-basics-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Independent practice contracts"]
 space
 B["Easy 1: Two Sum<br/>Earlier complement index"]
 space
 C["Medium 981: Time Based Store<br/>History then upper boundary"]
 space
 D["Hard 432: AllOne<br/>Owned node and count neighbors"]
```

</details>

| Difficulty | Official problem | What the association retains |
| --- | --- | --- |
| Easy | [1. Two Sum](https://leetcode.com/problems/two-sum/?search=%2F) | Value to earlier input index |
| Medium | [981. Time Based Key-Value Store](https://leetcode.com/problems/time-based-key-value-store/) | Key to increasing timestamp history |
| Hard | [432. All O'one Data Structure](https://leetcode.com/problems/all-oone-data-structure/) | Key to owned node in ordered count buckets |

Current official metadata, full statements and Java starters were checked on 26 November 2026. All three were free to read. Original native classes are compiled separately; package adapters allow JUnit to exercise the same bodies. There is no online acceptance claim. Related later Atlas rows remain separate unfinished coverage.

## Easy: Two Sum

Return two distinct indices whose values add to the target. The official input guarantees exactly one solution. A brute-force pair scan costs quadratic time and constant auxiliary space. It is a useful independent oracle for small arrays.

First hint: what information about earlier values avoids rescanning the prefix? Second hint: for current value x, the needed earlier value is target minus x. Third hint: query before inserting x so the same position cannot supply both values. Keep an earlier index, not just membership, because the output asks for indices.

Read the [solution](../solutions/map-two-sum-1.md). Boundary tests include equal pair values and signed arithmetic extremes. The standalone extension rejects a missing pair instead of returning fabricated indices. The official narrower value bounds do not require that rejection branch.

## Medium: Time Based Key-Value Store

Each set call supplies a key, value and timestamp. A get asks for the latest value at or before the query timestamp. The statement guarantees that timestamps across all set calls strictly increase. A linear scan through one key's versions is a correct baseline but can be slow for many repeated queries.

First hint: a key identifies one version history, not one latest value. Second hint: appending versions preserves sorted order under the input guarantee. Third hint: search for the first timestamp greater than the query, then step left once. No preceding timestamp means an empty-string result.

Read the [solution](../solutions/map-time-981.md). Check before the first version, exactly on a version, between versions, after the final version and an absent key. The native class rejects non-increasing set timestamps before changing state. It does not claim to support arbitrary out-of-order writes.

## Hard: All O'one Data Structure

Maintain string counts under increments and decrements and return any current minimum-count or maximum-count key. Each function must take average constant time. A map from key to count gives direct updates but still needs a linear scan to find extrema.

First hint: an increment or decrement changes a count by one. Second hint: maintain nonempty count buckets in linked order. Third hint: map each key to its owned key node so it can be detached directly from its current bucket. A move needs only the neighboring bucket, creating that bucket if missing.

Read the [solution](../solutions/map-count-432.md). Ties may return any valid key. Empty state returns an empty string. Decrementing a nonexistent key is outside the official contract and is rejected in the standalone class. The implementation uses intrusive key lists, not a scan through bucket members.

## Verification route

Compile and test with `mvn -pl 08-hashing -am clean verify`. The custom-map suite compares randomized histories with Java HashMap and the linear baseline, forces complete collisions, checks null presence and tests growth and drain shapes. Native harnesses use independent pair scans, history scans and min/max scans. These are validation models, not the optimized algorithms copied into both sides of a test.

Explain which part the map makes cheap and which work remains. If the answer says every whole algorithm is O(1) because it uses a HashMap, go back to the required output and the maintained invariant.
