# Collision costs are conditional

[Hashing](../README.md) | [Main lesson](../notes/16-hash-collisions.md)

I separate three claims: the work of one ordinary lookup, the work of one maintenance call, and the average work over a sequence. Saying hash tables are O(1) without the model hides the part this lesson is meant to explain.

![Diagram: collision costs and assumptions](../diagrams/collision-costs-and-assumptions.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["First ask: what is measured?"] --> B["One lookup<br/>chain or probe length"]
 B --> C["Maintenance call<br/>scan and reinsert"]
 C --> D["Sequence bound<br/>maintenance frequency plus dispersion"]
 D --> E["Worst case still exists<br/>chosen keys share low bits"]
```

</details>

[Editable source](../diagrams/collision-costs-and-assumptions.mmd).

## Chaining model

For n live keys and m bucket heads, alpha=n/m is average chain length, not a maximum. Suitable dispersion gives expected O(1+alpha) lookup. If all keys choose one bucket, a lookup is O(n). Equal keys need equal hashes for correctness, but unequal keys may legally share all hash bits.

Our table grows when size reaches capacity, until its maximum bucket count. It reuses nodes and scans old buckets while relinking. One growth is O(n+m) because each node is moved once without a destination-chain search. That differs from the probing rehash below. At maximum capacity it permits longer chains, so alpha is no longer bounded by the growth policy.

## Probing model

Linear probing suffers primary clustering: adjacent occupied slots extend the route of new colliding keys. Bounding live occupancy helps, but tombstones also count toward routes that must be searched. Our live and used thresholds govern different problems.

A lookup takes O(m) worst case. A new insertion searches once for equality and again for a storage slot. During a rehash, inserting n keys that share one home can cost a quadratic sum. The safe worst-case maintenance bound is O(m+n squared), including array allocation/scanning. A favorable distribution supports expected linear maintenance, and geometric growth plus separated cleanup thresholds spreads that maintenance over enough operations. That is a conditional expected-amortized statement, not a worst-case promise for each call.

## Memory categories

Chaining retains O(n+m) nodes and bucket heads, with O(m) extra bucket references while growing. Probing retains O(m) key/value/state arrays and allocates O(m) replacement arrays while rehashing. Neither implementation shrinks automatically. A mostly empty table can therefore retain large capacity.

The diagnostic slot snapshot creates m strings or state labels and an m-element array. It is O(m) slots plus textual output, not constant auxiliary memory. chainLengths creates m integers and visits n nodes. Returned lookup records contain a constant number of fields. The input key/value scalars are not cloned collections.

## Which alternative fits?

A small fixed universe may justify direct addressing with O(U) memory and no collisions. A tiny collection may justify a scan. A sorted map supports ordered/range queries with a different cost model. Chaining makes deletion links explicit; probing makes storage compact but must preserve reachability. They are alternatives, not phases of one pipeline.

Java HashMap permits null keys/values and may use comparison order to reduce some collision impact. Those API details do not imply that this small teaching table implements the same mechanism. The Java 17 documentation conditions its basic constant-time claim on suitable dispersion.

For revision, give one correct operation sequence with poor performance. Why is testing a million operations not a proof of constant-time behavior? What memory remains after deleting every key? Which collision policy can rehash by merely relinking nodes, and which must probe again? Continue with [deletion and identity](collision-deletion-and-identity.md).
