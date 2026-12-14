# 705 Design HashSet

[Hashing](../README.md) | [Practice](../problem-sets/collision-practice.md) | [Official statement](https://leetcode.com/problems/design-hashset/)

Easy. Official statement, difficulty and Java starter checked.

The official problem asks for a set without built-in hash-table libraries. Keys are 0 through 1000000 and there are at most 10000 calls. A direct-address boolean array is a valid baseline: O(1000001) initialization/storage, O(1) operations, and no collision policy. This solution uses separate chaining to practice the source technique instead. It does not claim direct addressing is invalid.

## Recognition and approach

A set stores one presence bit conceptually, not a separate value. Hashing sends a key to one bucket, and the bucket chain retains every unequal colliding key. This native class has 1024 fixed bucket heads. It uses no HashMap or HashSet. The mask handles every official key, though the official domain is narrower than the core signed-int map.

Before add, contains searches the chosen chain. Existing keys are ignored. An absent key becomes the head. Remove searches by equality and reconnects the head or predecessor around exactly one matching node. Absent removal does nothing.

## Correctness

Every key is in the chain selected by its bucket index. Initially all chains are empty. Add preserves uniqueness by searching first. Contains checks every candidate in the only possible chain, so it returns true exactly for stored keys. Remove preserves all links other than the deleted node's incoming link. Induction over operations establishes the set contract.

## Trace

Add 7,1031,2055. All choose bucket 7, with 2055 at the head. Add 1031 again must leave three keys, not four. Removing 1031 links 2055 directly to 7. Contains 7 and 2055 remain true, while contains 1031 is false. Removing 1031 again changes nothing. Removing 2055 updates the head; removing 7 empties the bucket.

## Costs and limitations

Construction creates 1024 bucket heads. Each operation is O(1+chainLength), worst O(n). Expected work under dispersed keys is O(1+n/1024), not an unconditional O(1) asymptotic guarantee because capacity is fixed. Retained memory is O(1024+n). The official bound limits the number of live records, but does not make deliberate collisions impossible. There is no resizing or tombstone state in this native solution.

## Checks and mistakes

The independent oracle uses TreeSet and one million official-domain operations across 100 streams, including keys separated by 1024. Separate ordinary native compilation also runs that probe. Check repeated add, missing remove, empty set, head/middle/tail deletion and keys 0 and 1000000. Do not overwrite one colliding key, use a boolean bucket as if one bit represented every colliding value, or count add of an existing key twice. Local checks are not an online judge verdict.

## Visual explanation

![Diagram: collision set 705](../diagrams/collision-set-705.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Key 7,1031,2055<br/>same bucket 7 of 1024"] --> B["Scan chain by exact int equality"]
 B --> C["add existing: no change<br/>add absent: new head"]
 C --> D["remove: reconnect predecessor<br/>contains: true only on equality"]
```

</details>

[Editable source](../diagrams/collision-set-705.mmd).

## Exact ordinary native class

```java
class MyHashSet {
    private static final class Node {
        final int key;
        Node next;
        Node(int key, Node next) { this.key = key; this.next = next; }
    }
    private final Node[] buckets = new Node[1024];
    public MyHashSet() { }
    private int index(int key) { return key & (buckets.length - 1); }
    public void add(int key) {
        if (!contains(key)) buckets[index(key)] = new Node(key, buckets[index(key)]);
    }
    public void remove(int key) {
        int bucket = index(key);
        Node previous = null;
        for (Node node = buckets[bucket]; node != null; node = node.next) {
            if (node.key == key) {
                if (previous == null) buckets[bucket] = node.next;
                else previous.next = node.next;
                return;
            }
            previous = node;
        }
    }
    public boolean contains(int key) {
        for (Node node = buckets[index(key)]; node != null; node = node.next)
            if (node.key == key) return true;
        return false;
    }
}
```

Read the [main lesson](../notes/16-hash-collisions.md) and [cost comparison](../comparisons/collision-costs-and-assumptions.md) to separate correct collision handling from performance assumptions.
