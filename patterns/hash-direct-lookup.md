# Direct Lookup by Hash

[Repository](../README.md) | [HashMap note](../08-hashing/notes/01-hashmap-basics.md) | [Key-Value Mapping](key-value-mapping.md)

## Search a small candidate group

A direct lookup starts with the requested key. A hash-backed table computes a bucket and searches only the candidates there. It does not scan every record, but it also does not assume the bucket contains only one possible key. The equality check is what finishes the lookup.

The phrase direct lookup does not promise worst-case constant time. A direct-address array uses the key itself as an index in a bounded universe. Hashing compresses a much larger key space into fewer buckets, so collisions are unavoidable. This guide uses the source row's direct-lookup idea without confusing those two storage models.

![Diagram: hash-direct-lookup](../08-hashing/diagrams/hash-direct-lookup.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Requested key<br/>Compute stable mixed hash"] --> B["Mask with capacity minus one<br/>Select one bucket"]
 B --> C["Visit chain candidates<br/>Check hash AND equality"]
 C --> D["Equal key: present with value<br/>Exhausted chain: absent<br/>Null value can still be present"]
```

</details>

## Preconditions behind the shortcut

Equal keys must produce equal hashes. Stored keys must not change their equality or hash meaning. Every node must remain reachable from the bucket selected by the current capacity. If any of these rules fails, a lookup can return absence even though some node elsewhere represents the intended item.

For the educational [chained map](../08-hashing/src/main/java/atlas/hashing/MappingLookup.java), compute `h ^ (h >>> 16)` and mask with `capacity-1`. Capacity must be a power of two. Search the selected chain for both matching cached hash and equal key. If no node matches, report explicit absence. Replacement changes the value, not the mapping count.

## Why checking one bucket is enough

Suppose an equal stored key exists. Equal keys have equal original hashes, so the deterministic mixer gives equal mixed hashes. Both use the same current mask and therefore select the same bucket. The invariant places the stored node in that bucket. A complete traversal must find it. If the chain ends without equality, no equal stored key exists under the contract.

A collision does not break this proof. It adds other unequal nodes to the candidate chain. An equality check rejects them. A mutable key does break the premise if its current hash differs from the cached hash that determined its location.

## Dry run and resize boundary

With four buckets, strings `"Aa"` and `"BB"` both enter bucket zero. Getting `"Aa"` may first inspect `"BB"`, reject it and continue. A missing equal-bucket key must continue to the end rather than returning the first value. Removing the first node must leave the rest reachable.

When capacity doubles, the mask changes. Growth moves each node using its cached mixed hash. Merely copying each old bucket head into the same index would be wrong because some nodes now belong in a new bucket. Chain order may change; the contract does not expose insertion order. The [worked ledger](../worked-examples/mapping-collision-ledger.md) records a concrete growth separately from the collision example.

## Template and cost model

Use the actual compiled `ChainedMap.get` as the template, not a pseudocode promise that hashing returns the value. The linear map in the same file is an independent baseline. Tests compare both with Java HashMap under collisions, null values, replacements and random histories.

If a chain has length `b`, lookup does `O(1+b)` table work, excluding key hashing and equality costs. Under a suitable dispersion assumption and bounded load, expected `b` is constant. For adversarial colliding keys it can be the whole map. A deterministic bit mixer does not by itself justify a probabilistic guarantee.

Insertion can trigger an `O(C+n)` bucket-array rebuild. Doubling amortizes these rebuilds over many insertions while growth remains available. It does not remove long collision scans. The teaching capacity cap and no-shrink policy are stated in the main note. Snapshots and invariant checks have separate costs and do not run inside lookup.

## Template implementation

This exact compiled excerpt keeps the storage assumptions visible. The [full library](../08-hashing/src/main/java/atlas/hashing/MappingLookup.java) supplies its surrounding records and fields.

```java
        public Lookup<V> get(K key) {
            int h = hash(key);
            for (Node<K, V> n = table[index(h, table.length)]; n != null; n = n.next)
                if (n.hash == h && Objects.equals(key, n.key)) return new Lookup<>(true, n.value);
            return new Lookup<>(false, null);
        }
```

## When this is the wrong shortcut

A hash lookup finds an equal key, not the closest timestamp below a query or the smallest current count. A time-based store uses hashing to find a version list, then binary search inside that list. AllOne uses hashing to locate an owned node, then linked count buckets to expose extrema. Neither is solved by a map alone.

A small dense integer range may favor a direct-address array. Ordered range queries may favor a tree. A tiny one-off input may favor a simple scan. A static sorted batch may need no mutable dictionary. These are alternatives, not consecutive stages of one algorithm.

## Practice and revision

Use the [Easy/Medium/Hard route](../08-hashing/problem-sets/hashmap-basics-practice.md) to see exact-index, history and node-location lookups. Confirm what the hash step actually answers before assigning a complexity to the whole algorithm.

Why does an exhausted chain prove absence? Why must the new capacity be used after growth? Why is `Math.abs(hash)` unsafe for the minimum int? Why can a low load factor still coexist with a long collision chain? Why does a string-key lookup need a key-cost qualification? The answers are the conditions behind the shortcut.
