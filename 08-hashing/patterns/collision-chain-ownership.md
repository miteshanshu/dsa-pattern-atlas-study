# Chaining, keep ownership explicit

[Hashing](../README.md) | [Main lesson](../notes/16-hash-collisions.md)

The signal for chaining is that several unequal keys need one home bucket. The bucket owns a linked list of records, not one replaceable value. Equality still decides whether put updates or creates a record.

![Diagram: collision chain ownership](../diagrams/collision-chain-ownership.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Bucket 7 owns chain head"] --> B["Key 23 node"]
 B --> C["Key 15 node"]
 C --> D["Key 7 node"]
 D --> E["Remove 15<br/>previous 23, current 15"]
 E --> F["Connect 23.next to 7<br/>all other keys still reachable"]
```

</details>

[Editable source](../diagrams/collision-chain-ownership.mmd).

## Invariant and removal proof

Every node belongs to the chain selected by its key under the current capacity. Each key occurs at most once. During removal, previous is null at the head or points to the node immediately before current. Nodes before current have already failed equality. A match can therefore be unlinked without searching another bucket.

If the head matches, the bucket takes ownership of its successor. Otherwise previous.next skips the matched node. No other link changes, so all surviving nodes remain reachable. An absent key leaves the entire table unchanged. Duplicate put must scan before adding, or two nodes could represent one key.

## Template implementation

The method below is exact code from [CollisionTables](../src/main/java/atlas/hashing/CollisionTables.java), including the size update.

```java
public Lookup remove(int key) {
            int at = home(key, buckets.length);
            Node previous = null;
            for (Node n = buckets[at]; n != null; n = n.next) {
                if (n.key == key) {
                    if (previous == null) buckets[at] = n.next;
                    else previous.next = n.next;
                    size--; return new Lookup(true, n.value);
                }
                previous = n;
            }
            return ABSENT;
        }
```

## Trace and edge cases

For one chain 23,15,7, removing 23 changes the bucket head. Removing 15 from the original chain changes 23.next to 7. Removing 7 changes 15.next to null. Removing 99 changes nothing. A single-node chain and an empty bucket use those same rules, with no separate phantom sentinel value.

Our all-int contract includes negative and extreme keys. Key 0 is not an empty marker. The Lookup present flag distinguishes a stored 0 from absence. A null Node is a missing chain link, not a key or value.

## Costs and alternatives

One operation scans at most one chain. Worst case is O(n); under suitable dispersion expected work is O(1+n/m). Retained space is O(n+m) for n nodes and m bucket heads. Growing doubles only the bucket array and moves existing nodes; old and new bucket arrays coexist during movement. It must recompute homes under the new mask.

This implementation never shrinks. Removing most keys can leave a large bucket array. chainLengths traverses all buckets and nodes in O(n+m), returning O(m) output. It is not an O(n)-only iterator guarantee.

Chaining avoids tombstones, but it pays for node allocation and pointer traversal. [Linear probing](collision-probe-reachability.md) keeps entries in arrays and needs a different deletion invariant. These are alternative collision policies, not two stages of one lookup.

## Revision

Prove head, middle and tail removal. Why is searching before insertion necessary? Why can a stored 0 not stand for absence? Why does a capacity change require new bucket choices? The [Easy 705 solution](../solutions/collision-set-705.md) applies this policy to set membership, while the [ledger](../worked-examples/collision-slot-ledger.md) compares it with probing.
