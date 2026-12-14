# Linear probing, preserve reachability

[Hashing](../README.md) | [Main lesson](../notes/16-hash-collisions.md)

Open addressing stores each live mapping inside the table arrays. Linear probing follows consecutive slots and wraps. The important pattern is not just trying the next index. It is preserving the evidence that makes an unsuccessful search valid.

![Diagram: collision probe reachability](../diagrams/collision-probe-reachability.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Home 7: DELETED<br/>continue, do not report absent"] --> B["Next 0: LIVE 15<br/>not equal to 23, continue"]
 B --> C["Next 1: LIVE 23<br/>equal, return existing value"]
 C --> D["Insertion searches first<br/>update 1, never duplicate at 7"]
 D --> E["Absent 31 reaches EMPTY 2<br/>reuse first tombstone 7"]
```

</details>

[Editable source](../diagrams/collision-probe-reachability.mmd).

## Search invariant

Before each probe, every earlier position in this key's wrapped route has been checked. A LIVE unequal key is not the answer. A DELETED slot may have been occupied when a later key crossed it, so it cannot terminate search. A true EMPTY slot has never been needed to carry a surviving key across this point since the last rehash.

The implementation never deletes to EMPTY, and insertion follows the same route as lookup. Therefore an existing key is found before the first true empty. Every loop is also bounded by capacity, so even a damaged occupancy assumption cannot spin forever.

## Template implementation

This exact method comes from [CollisionTables](../src/main/java/atlas/hashing/CollisionTables.java).

```java
private int find(int key) {
            int at = home(key, keys.length);
            for (int seen = 0; seen < keys.length; seen++, at = (at + 1) & (keys.length - 1)) {
                if (states[at] == EMPTY) return -1;
                if (states[at] == LIVE && keys[at] == key) return at;
            }
            return -1;
        }
```

## The duplicate trap

Suppose 7 was deleted and 23 still lives after it in the same probe cluster. Inserting 23 at the first tombstone would create a second 23. Put first searches for equality and returns an update when found. Only a proven absent key enters insertAbsent. That method remembers a tombstone and continues to EMPTY before choosing the remembered slot.

This code uses two walks for a new key. They remain the same asymptotic probe cost, but are not one physical scan. A fused implementation can retain the first tombstone while checking equality, provided it keeps the same absence proof.

## Two occupancies

Live size is the number of answers. Used is LIVE plus DELETED, which determines how soon true-empty termination is available. Remove decreases only live size. Reuse decreases the number of tombstones by 1 without increasing used. Filling EMPTY increases both.

At live half occupancy this implementation grows. At used three-quarter occupancy with live below half, it rebuilds at the same capacity. Cleanup resets used to live size, creating a gap before another cleanup. Updating a key is checked first and requires no maintenance. At maximum capacity, absent insertion at live half is rejected without changing existing mappings.

## Costs, limitations and tests

A non-maintenance operation takes O(m) worst-case probes. Expected constant probing needs suitable key dispersion and occupancy below 1. Our low-bit home function intentionally allows bad inputs, so a successful test run is not a proof of expected behavior for arbitrary keys. Rehash can be quadratic under severe collisions because it reinserts each key along a long cluster. It needs O(m) temporary arrays in addition to O(m) retained arrays.

Check wrap from m-1 to 0, a tombstone at home, duplicates beyond it, multiple tombstones, all-key removal, same-size cleanup, growth, signed extremes and max-capacity rejection. The independent oracle uses TreeMap, not the same probing code. No online verdict is claimed.

Compare [deletion alternatives](../comparisons/collision-deletion-and-identity.md), [cost assumptions](../comparisons/collision-costs-and-assumptions.md) and the [slot ledger](../worked-examples/collision-slot-ledger.md). Backward-shift deletion and cluster reinsertion can avoid tombstones, but require their own proof for the selected probe route.
