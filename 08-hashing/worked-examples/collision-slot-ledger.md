# A wrapped collision ledger

[Hashing](../README.md) | [Main lesson](../notes/16-hash-collisions.md)

Capacity 8 makes the low three bits the home position. Keys 7,15,23 and 31 all choose 7. I use different values so a wrong update cannot hide behind equal payloads.

![Diagram: collision slot ledger](../diagrams/collision-slot-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Capacity 8<br/>home(7)=home(15)=home(23)=7"] --> B["Insert 7 at 7<br/>insert 15 at 0<br/>insert 23 at 1"]
 B --> C["Remove 7<br/>slot 7 becomes DELETED"]
 C --> D["get 23 crosses 7 and 0<br/>finds 23 at 1"]
 D --> E["put 23 updates slot 1<br/>size stays 2"]
 E --> F["put 31 reuses 7<br/>size 3, used 3, deleted 0"]
```

</details>

[Editable source](../diagrams/collision-slot-ledger.mmd).

## Follow the operations

Insert 7=10 at 7. Insert 15=20 starts at 7, sees an unequal live key and wraps to 0. Insert 23=30 crosses 7 and 0 to reach 1. All other slots are EMPTY. Live size and used are both 3.

Remove 7 returns its previous value 10 and marks 7 DELETED. Live size becomes 2, used stays 3. Search 23 cannot stop at 7. It checks 0, then finds 23 at 1. Updating 23 to 31 changes its value and returns old 30. Neither size nor used changes.

Insert 31 first proves absence by crossing 7,0,1 and reaching EMPTY 2. Its insertion walk remembers tombstone 7 and finally stores there. Live size becomes 3, used stays 3, and tombstones becomes 0. Capacity remains 8: no threshold requires maintenance.

## Actual compiled demo

The [demo](../src/main/java/atlas/hashing/CollisionTablesDemo.java) prints slots from index 0 through 7. This is actual Java 17 output, not an invented console transcript.

```text
[15=20, 23=30, empty, empty, empty, empty, empty, 7=10]
Lookup[present=true, value=10]
Lookup[present=true, value=30]
Lookup[present=true, value=30]
[15=20, 23=31, empty, empty, empty, empty, empty, 31=40]
size=3, tombstones=0
```

## Compare the chain alternative

A capacity 8 chained table stores these same keys in bucket 7. Since insertion adds at the head,23 precedes 15 precedes 7. Removing 7 reconnects 15 to null. Updating 23 changes its value without moving nodes. Adding 31 makes a new head. The logical mappings match probing even though diagnostic layout differs.

## What would go wrong?

If remove 7 used EMPTY, get 23 would incorrectly report absent. If put 23 inserted at tombstone 7 before checking farther, two 23 records would exist. If inserting 31 increased used despite reusing 7, the cleanup policy would see a false occupancy. If wraparound did not mask, insert 15 would access beyond the array.

The core oracle compares both tables with TreeMap over 1500000 operations and checks deliberately colliding keys, signed extremes and growth/removal/refill. These tests support implementation correctness, not a universal time bound. Work through [probe reachability](../patterns/collision-probe-reachability.md) and [practice](../problem-sets/collision-practice.md) after tracing this example without code.
