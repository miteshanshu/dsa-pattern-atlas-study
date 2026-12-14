# A collision does not make two values equal

[HashSet note](../notes/02-hashset-basics.md) | [Hashing chapter](../README.md) | [Repository](../../README.md)

## Use the compiled demo's state

The original demo owns a four-bucket set and uses Java strings Aa and BB. Both hash to 2112, but their text is different. The existing map's mixed index places both in bucket zero at this capacity. They must remain separate keys. Bucket order below is head first, not insertion order or a set-level promise.

![Diagram: set-collision-and-first-occurrence](../diagrams/set-collision-and-first-occurrence.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Four buckets, both hashes 2112<br/>Add Aa: bucket 0 is Aa"] --> B["Add BB: bucket 0 is BB, Aa<br/>Size is 2"]
 B --> C["Equal Aa arrives again<br/>Size remains 2"]
 C --> D["Remove Aa<br/>Bucket 0 is BB"]
 D --> E["Query BB: true<br/>Original key survives"]
```

</details>

Add Aa returns true. Size becomes one and bucket zero is [Aa]. Add BB returns true. Size becomes two and bucket zero is [BB, Aa]. Add a newly allocated String containing Aa returns false. Equality finds the existing representative, so size stays two and no new node or growth is needed.

Contains BB returns true and changes nothing. Remove Aa returns true and leaves bucket zero [BB]. Contains BB still returns true. If the implementation stored only hash 2112 or one Boolean for the bucket, it could not distinguish which string was removed. The original keys and equality checks are necessary.

Run `java -cp 08-hashing/target/classes atlas.hashing.SetMembershipDemo` after building with Java 17. The actual printed results are true, true, false, true, true, true, and sizes 1, 2, 2, 2, 1, 1. The demo also prints every snapshot, not a hand-drawn reconstruction alone.

## Now preserve first occurrence order

Process BB, Aa, BB, C with the compiled firstOccurrences method. The first BB changes seen and is appended. Aa changes seen and is appended. The next BB does not change seen. C changes seen and is appended. The result is [BB, Aa, C]. Its order comes from the input loop. A later bucket traversal would answer a different ordering question.

Now build from Aa, BB and query BB, Z, BB. Membership returns [true, false, true]. Z never enters the set. Repeated queries remain repeated output positions. An implementation that calls add on each query would corrupt this read-only contract by making the second Z query true.

## Inspect cost without charging snapshots as lookup

The ordinary set operations only delegate to the original map. Each recorded trace step additionally copies the whole bucket representation. For m recorded operations, the trace pays the sum of each state's capacity plus size, on top of ordinary operation work. A 48 command limit bounds the number of snapshots, not the size of every possible map state in a different use of the library.

Snapshots are structurally detached but retain the same element references. Strings are immutable, so these particular trace elements are safe to observe. A mutable user-defined key would need its own policy. Repeated add, collision removal and diagnostic checks have separate automated tests; none of these observations claims online judge acceptance.

For revision, replace both strings with distinct objects that compare equal. Only one representative should remain. Then use two unequal keys with an identical hash and remove one. The other must still be found. Finally add null twice. The first add changes the set; the second does not.
