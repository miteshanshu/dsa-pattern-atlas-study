# An isomorphic binding ledger

[Hashing](../README.md) | [Repository root](../../README.md)

## Follow a witness, not a slogan

Use source [7,4,4,7] and target [-2,9,9,-2]. Both have length four. Start with no bindings. At index 0, neither 7 nor -2 has an association, so both directions are saved. At index 1, neither 4 nor 9 is known, so a second pair is saved. The repeated positions do not add new symbols.

![Diagram: An isomorphic binding ledger](../diagrams/isomorphic-binding-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Start empty<br/>forward {}, reverse {}"] --> B["Read 7,-2<br/>7 owns -2, -2 belongs to 7"]
 B --> C["Read 4,9<br/>4 owns 9, 9 belongs to 4"]
 C --> D["Read 4,9 then 7,-2<br/>existing bindings reused"]
 D --> E["Witness has two pairs<br/>canonical pattern 0 1 1 0"]
```

</details>

[Editable source](../diagrams/isomorphic-binding-ledger.mmd).

At index 2, forward[4] equals 9 and reverse[9] equals 4. At index 3, forward[7] equals -2 and reverse[-2] equals 7. The witness explains all four positions with two associations. Its printed order is deliberately not used as expected output because the immutable map does not promise iteration order.

## Separate the two contradictions

For [7,4] and [9,9], index 0 reserves target 9 for source 7. At index 1, forward[4] is absent, but reverse[9] is 7. A forward-only method would accept the new 4:9 binding and miss the collision. The reverse check rejects before overwriting history.

For [7,7] and [2,9], index 0 stores 7:2. Index 1 demands 7:9, so the forward check rejects. A set of distinct targets cannot explain why one repeated source must keep the same target. These failures are different directions of the same partition constraint.

## Replay a previous-position trace

The successful source has prior positions absent, absent,1,0. The target has exactly the same signature. The values in these maps are indices, not partner symbols. With [7,4] and [9,9], the second pair has absent on the source side and 0 on the target side, exposing the mismatch.

The [canonical pattern](../src/main/java/atlas/hashing/IsomorphicTokens.java) assigns 0 to 7 and 1 to 4. It returns [0,1,1,0]. Independently renaming -2 and 9 gives the same array. Changing an output array later does not alter input tokens or future calls.

## Actual compiled Java 17 output

The [demo](../src/main/java/atlas/hashing/IsomorphicTokensDemo.java) prints these lines in order. The final two compare the same two-emoji string with ab under different symbol contracts.

```text
true
[0, 1, 1, 0]
false
false
true
```

The token mapping succeeds, the canonical pattern is returned, and the many-to-one example fails. The UTF-16 comparison fails on different unit lengths. The decoded comparison succeeds because both sides contain two distinct decoded symbols.

## Cost and revision checks

Four positions require a bounded number of map operations, two distinct associations per direction and a two-pair witness copy. Generalize to n positions and d distinct symbols: expected O(n+d) work and O(d) map/witness space. The demo's decoded wrapper separately allocates symbol arrays.

Try making all source values 7 while leaving the target unchanged. Then swap the two target names everywhere. The first change should fail; the second should preserve the answer. Explain why sorting either sequence before comparison would invalidate the reasoning. Continue with the [practice route](../problem-sets/isomorphic-mapping-practice.md).
