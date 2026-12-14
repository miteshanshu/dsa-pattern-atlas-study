# Records, packed keys and fingerprints answer different questions

[Hashing](../README.md) | [Repository](../../README.md)

I choose an exact representation before choosing a hash. A pair record and a packed long can both identify two int fields exactly. A 32 bit fingerprint cannot identify every possible pair exactly, even if it looks random.

![Diagram: Records, packed keys and fingerprints answer different questions](../diagrams/records-packing-fingerprints.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A{Variable length?} -->|yes| B[Copied content key]
 A -->|no| C{Two int fields?}
 C -->|yes| D[Pair record or packed long]
 C -->|no| E[Record with all fields]
```

</details>

[Editable source](../diagrams/records-packing-fingerprints.mmd).

This is a choice diagram, not a chain that converts a record into a lossy key. Each branch selects an exact representation. The separate fingerprint discussion below deliberately has a different contract.

## Primitive Pair record

Use it when field names and type clarity matter. The two primitive components have stable value equality. Fresh equal records retrieve the same entry. No manual bit manipulation is needed. Equality and hashing take O(1) fixed-width work. A record has allocation and object-layout costs, and HashMap has entry storage; no exact byte saving is claimed without measuring the runtime.

## Packed long

Use it for exactly two 32 bit fields when a compact reversible bit pattern helps. `((long)a<<32)|(b&0xffff_ffffL)` has an inverse, so all signed int pairs survive. Negative long keys are valid. This costs O(1) operations and one 64 bit value before boxing. HashMap<Long,...> still boxes keys and can have internal hash collisions. Packing does not guarantee faster lookup or a collision-free hash table.

For bounded mixed-radix arithmetic, prove each range and the total product first. Decimal concatenation or an arbitrary linear combination is not a general pair encoding. See the [inverse proof](../patterns/pair-state-encoding.md).

## Copied vector key

Use it when the number of state fields varies. It needs content equality, content hashing and ownership of its stored contents. The library copies on input and output. Length-k construction, hashing and returned copies cost O(k); equality costs O(k) worst case. It is heavier than a primitive record because it represents more information.

A plain array key compares identity. A record containing an array still compares that component by its own reference equality. Neither is a substitute for a content key. The [composite guide](../patterns/composite-key-equality.md) explains the aliasing issue.

## Fingerprint only

Use it only when collisions are permitted by the application or when exact verification follows a match. Compressing 64 bits of arbitrary pair state into 32 bits must merge some pairs. Storing only that result as an Integer key makes the map believe the merged states really are equal. HashMap cannot repair information discarded before insertion.

For large strings, the earlier [rolling-hash lesson](../notes/17-rolling-hash.md) uses fingerprints as filters. That is different from the exact coordinate packing here. A cryptographic digest is another design with another threat model, not an automatic exact state identifier.

## Cost comparison

| Key | Equality | Hash work | Exact state |
| --- | --- | --- | --- |
| Int Pair | O(1) | O(1) | Two ordered ints |
| Packed long | O(1) | O(1) | Two ordered ints |
| Vector of k ints | O(k) bound | O(k) | Full copied vector |
| 32-bit hash only | O(1) | Already done | Not arbitrary pairs |

Map costs also depend on key distribution and number of retained entries. Canonicalization may cost extra: sorting two values is O(1), while normalizing a direction uses gcd. Returning u entries costs O(u) regardless of expected constant-time individual lookup.

## Choose by meaning

Dominoes need unordered equality, so canonicalize ends before either record or packed representation. Robot obstacle cells need ordered equality, so retain x and y as they stand. A line algorithm needs anchor-relative canonical directions, not raw coordinate equality. The same container does not make these states interchangeable.

A counterexample settles each choice. Swap coordinates for an ordered cell. Force both hashes to zero. Mutate an input array after creating a vector key. Try negative values in a bounded decimal encoding. Try parallel lines with the same direction. The [worked ledger](../worked-examples/custom-state-ledger.md) and [practice route](../problem-sets/custom-key-practice.md) make these checks concrete.
