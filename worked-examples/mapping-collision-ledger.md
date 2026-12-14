# Collision and Growth Ledger

[Repository](../README.md) | [HashMap note](../08-hashing/notes/01-hashmap-basics.md)

## Equal buckets do not mean equal keys

The compiled demo uses Java strings `"Aa"` and `"BB"`. Both have string hash code 2112. The teaching mixer leaves that value unchanged, and a capacity-four mask sends both to bucket zero. Our map prepends new nodes. The order below describes this implementation's diagnostic state, not a Java HashMap iteration-order guarantee.

![Diagram: mapping-collision-ledger](../08-hashing/diagrams/mapping-collision-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Capacity four, size three<br/>Integer keys 0, 1, 2"] --> B["Replace key 1<br/>Same size, no growth"]
 B --> C["Insert distinct key 4<br/>Threshold reached, double first"]
 C --> D["Capacity eight, mask seven<br/>Move all cached hashes"]
 D --> E["Key 4 belongs in bucket four<br/>Size becomes four"]
```

</details>

| Operation | Result describing prior mapping | Bucket zero afterward | Size |
| --- | --- | --- | --- |
| Put Aa to 7 | absent | Aa:7 | 1 |
| Put BB to 3 | absent | BB:3, Aa:7 | 2 |
| Put Aa to null | present 7 | BB:3, Aa:null | 2 |
| Get Aa | present null | BB:3, Aa:null | 2 |
| Remove BB | present 3 | Aa:null | 1 |

On the third operation, the search first sees BB. Its hash matches, but its equality check fails. The search continues to Aa and changes only its value. If the code replaced the first same-hash node, it would corrupt BB and lose the intended association.

On removal, BB is the head node. The bucket head must change to BB's next node before BB is detached. A middle removal instead changes its predecessor's next reference. Removing the last node leaves a null next link. Missing removal leaves the whole state unchanged. Tests exercise all three positions with long deliberately colliding chains.

## Presence survives a null value

After replacement, `get("Aa")` is `(true, null)`. After removal of a missing key, the result is `(false, null)`. The values happen to be equal, but the presence bits differ. The API does not use null as the entire answer.

This also explains why a test that compares only returned values is incomplete. The randomized test compares both presence and value with an independent Java HashMap model. It separately checks size and structural invariants. A map that accidentally retained a removed null mapping could pass a value-only assertion and still be wrong.

## Growth is a different example

Start a separate integer-key map with capacity four. Put keys 0,1,2. Their mixed hashes are the integers themselves and they occupy buckets 0,1,2. Size is three, equal to the three-quarter threshold. Replacing key 1 does not grow the table because it does not create a new association.

Put key 4. It is absent, so the map grows to capacity eight before linking it. Old keys are assigned under mask 7 and remain in buckets 0,1,2. Key 4 belongs in bucket 4. Keeping the old mask 3 would wrongly place it in bucket 0 for the new capacity. The new size is four.

This rebuild visits the old buckets and nodes once and initializes eight bucket slots. It is linear in old capacity plus size. It does not compare every old key with every other key. Cached hashes mean it does not invoke caller hashing while relinking the old nodes.

## Observe without changing normal-operation costs

Run `java -cp 08-hashing/target/classes atlas.hashing.MappingLookupDemo` after building the module. Each printed step includes a copied bucket snapshot. Earlier snapshots retain their list structure after later operations. They are shallow with respect to arbitrary caller keys and values. The demo's immutable strings and Integer values avoid that extra mutation concern.

The trace accepts no more than 48 commands and owns its map. It is not part of the constant expected lookup argument. A snapshot scans capacity plus size. Retaining every snapshot uses the sum of those sizes. The diagnostic invariant checker additionally compares pairs of keys and may be quadratic. Debugging work is stated separately rather than hidden inside the fast operation.

## Check the reasoning

Why is replacement not a new mapping? Why must collision search continue after a failed equality check? Which link changes for head versus middle removal? Why is the new capacity mask needed after growth? Why does a null value still need a presence bit? The ledger answers each question with a visible state change.
