# State ledger: same hash does not mean same key

[Hashing](../README.md) | [Repository](../../README.md)

The [compiled demo](../src/main/java/atlas/hashing/CompositeKeysDemo.java) exercises the actual library. This ledger follows its values. It does not assume a particular default record hash algorithm.

![Diagram: State ledger: same hash does not mean same key](../diagrams/custom-state-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Key 1,32: hash 0] --> C[Same hash route]
 B[Key 2,1: hash 0] --> C
 C --> D[Compare full pair equality]
 D --> E[Keep two entries]
 E --> F[Fresh key 2,1 retrieves second]
```

</details>

[Editable source](../diagrams/custom-state-ledger.mmd).

## Exact signed pair

The input is first=-2147483648, second=-1. Widening first before shifting 32 places 80000000 in the high lane. Masking second gives `00000000ffffffff`. OR produces `80000000ffffffff`. Unsigned high extraction followed by an int cast recovers the negative first. Low int extraction recovers -1.

| Step | High lane | Low lane |
| --- | --- | --- |
| First shifted | 80000000 | 00000000 |
| Second masked | 00000000 | ffffffff |
| Combined | 80000000 | ffffffff |

The bit pattern is an exact representation. Its signed long decimal interpretation is irrelevant to equality. Both Integer.MIN_VALUE and-1 survive without arithmetic offsets.

## Intentional canonicalization

`unordered(7,2)` and `unordered(2,7)` both return Pair(2,7). This equality is intended for an undirected pair. The original order is not recoverable because the API intentionally discards it. The ordered pack method does not do that.

## Forced hash collision

The demo's Colliding record overrides hashCode to return 0 for every key, while keeping generated equality over both int components. Insert (1,32) with value first. Insert (2,1) with value second. The map retains two entries because the records are unequal, even though their hashes match.

A newly constructed Colliding(2,1) retrieves second through full equality. The code does not assert which bucket index or internal tree shape the runtime uses. A separate example of lossy arithmetic is 31*1+32=31*2+1=63. Saving only 63 as the entire key would merge these states.

## Direction normalization

From (3,5) to (-1,3), dx=-4 and dy=-2. gcd(4,2)=2, so the reduced pair is (dy=-1, dx=-2). Because dx is negative, reverse both signs and store (dy=1, dx=2). The opposite direction returns the same key. This is correct for an unoriented line through an anchor, not a directed movement instruction.

## Defensive vector copy

Create VectorKey from [4,8]. The constructor clones it. Change the original first entry to 999. A new VectorKey([4,8]) still equals the stored key because the original array was never retained. The getter also clones, so changing an accessor result cannot alter the stored equality fields.

## Actual Java 17 output

```text
packed bits: 80000000ffffffff
unpacked: Pair[first=-2147483648, second=-1]
unordered equal: true
same hash, distinct keys: 2
look up second: second
direction: Direction[dy=1, dx=2]
copied state remains equal: true
```

Run `mvn -pl 08-hashing -am clean verify`, then `java -cp 08-hashing/target/classes atlas.hashing.CompositeKeysDemo`. The test suite checks packing inverses across extreme values and 100000 random pairs, directions in both orders, forced hash collisions and copied array ownership.

## What this proves and what it does not

The inverse gives a general bit-packing proof. Random tests check the implementation, not the whole mathematical domain. The constant-hash demo proves correctness does not require unique hashes, not that constant hashing is efficient. The vector example proves its copy contract, not that arbitrary objects placed inside other records become deeply immutable.

For practice, trace unordered [domino counts](../solutions/domino-1128.md), [robot obstacle membership](../solutions/robot-874.md) and [normalized slope groups](../solutions/line-149.md). Can I identify exactly which information each key preserves and which it deliberately forgets?
