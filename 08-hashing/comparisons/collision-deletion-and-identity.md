# Deletion and key identity

[Hashing](../README.md) | [Main lesson](../notes/16-hash-collisions.md)

A hash is a routing hint, not a unique identifier. Under Java's Object contract, equal objects must have equal hash codes. Unequal objects may have the same hash code. Replacing equality with hash comparison can merge distinct records and return a wrong answer while appearing fast.

![Diagram: collision deletion and identity](../diagrams/collision-deletion-and-identity.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Equal keys must share a hash"] --> B["Same hash can mean unequal keys"]
 B --> C["Always check equality"]
 C ~~~ D["Chaining alternative<br/>unlink one owned node"]
 D ~~~ E["Probing alternative<br/>tombstone preserves search route"]
 E ~~~ F["Other deletion policy<br/>needs a reachability proof"]
```

</details>

[Editable source](../diagrams/collision-deletion-and-identity.mmd).

## Stable keys

A generic key's equality and hash information must stay stable while it is indexed. If a mutable field changes its hash, lookup can start at a new bucket even though the old record remains in the table. A rehash is not a substitute for respecting that contract. Our core uses primitive int keys, which avoids caller mutation but does not avoid collisions.

`Math.abs(hash) % m` is unsafe for arbitrary int hashes because abs(MIN_VALUE) is still negative. A power-of-two mask yields an in-range index but uses only selected bits. Correct range handling and good distribution are separate requirements. No security claim follows from either.

## Delete by unlinking

In chaining, the bucket list records all colliding keys. Removing one link cannot hide a later node if the predecessor or head is correctly reconnected. Head, middle, tail and absent removals all need checks. There is no EMPTY-versus-DELETED ambiguity inside a chain because following links, not the history of array occupancy, finds records.

## Delete by tombstone

In probing, a gap can be part of another key's route. Marking a removed slot EMPTY wrongly turns a valid search continuation into an absence certificate. DELETED means continue. A later insertion may reuse it only after ensuring there is no equal live key farther along the route.

Tombstones occupy no live mapping but retain search cost. Same-size rehash removes them. A delete-and-reinsert cycle can therefore have maintenance costs even when live size barely changes. Our separated live-half and used-three-quarter thresholds leave room between cleanups.

## Other deletion strategies

One linear-probing alternative removes a key and reinserts the later cluster until a true empty. Another shifts selected later records backward while preserving each home-to-record route. These need careful wraparound reasoning and do not transfer unchanged to every quadratic or double-hash probe policy. They are not implemented by this library, and the lesson does not claim they are interchangeable one-line changes.

## Value sentinels and domain limits

A map allowing every signed int value cannot reserve -1 or 0 to mean absent. Lookup separates presence from value. Official 706 can return -1 because its stored-value domain is nonnegative, but that statement-specific sentinel is not a generic map rule. A set needs only presence and cannot store a separate mapped value.

For revision, explain why a valid constant hash can still be a poor hash. Give a mutable-key failure and a tombstone failure. Which fix addresses correctness, and which addresses performance? Compare [chaining](../patterns/collision-chain-ownership.md), [probing](../patterns/collision-probe-reachability.md) and [cost assumptions](collision-costs-and-assumptions.md).
