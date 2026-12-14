# Read the null jump in the actual trace

[Chapter](../README.md) | [Repository](../../README.md) | [Main note](../notes/18-find-intersection-of-linked-lists.md)

## Label objects before values

The demo constructs A0,A1,C0,C1 and B0,C0,C1. All payloads are 7. Stable numeric labels are assigned by walking A first, then unseen objects in B: A0=0, A1=1, C0=2, C1=3, B0=4. Label -1 means null, not a node. The labels are diagnostic provenance, not memory addresses or value ranks.

| Update | A | B | Meaning |
| --- | --- | --- | --- |
| 0 | A0 | B0 | Heads differ |
| 1 | A1 | C0 | B enters shared suffix first |
| 2 | C0 | C1 | Equal values do not mean same position |
| 3 | C1 | null | B has reached its end |
| 4 | null | A0 | B jumps to original A head |
| 5 | B0 | A1 | A jumps to original B head |
| 6 | C0 | C0 | Stop before another update |

Here a=2,b=1,c=2. The guard-to-guard update count is 2+1+2+1=6. The initial guard is row zero, so seven records are retained. The two null jumps happen on different updates, but each cursor's successful route includes one jump.

## Actual compiled output

This comes from [SharedSuffixDemo](../src/main/java/atlas/twopointers/SharedSuffixDemo.java), not a handwritten expected transcript.

```text
update=0 A=0 B=4
update=1 A=1 B=2
update=2 A=2 B=3
update=3 A=3 B=-1
update=4 A=-1 B=0
update=5 A=4 B=1
update=6 A=2 B=2
intersectionIsC=true
sameValueDisjoint=true
originalLinks=true
```

sameValueDisjoint=true says that two separate one-node chains both holding 7 return null. originalLinks=true checks the demo's two incoming links to C0; the automated tests check every reachable edge rather than only those two links.

## Change the shape, not the rule

For a=b=2 and any nonempty common suffix, the cursors meet after two updates, without traversing the shared suffix to its end. It is false that every successful query traverses every node of both lists. For disjoint lengths 2 and 1, c=0, the meeting is null after four updates, not three. If both heads already equal C0, trusted mode returns immediately. Checked mode still validates both paths.

The trace's list and numeric labels are immutable snapshots. Its intersection reference is borrowed and still points to the same mutable node object. Changing that node's next later does not rewrite old numeric rows, and the trace does not promise a frozen topology snapshot. Normal query methods do not allocate these records.


## Visual reasoning

![Diagram: Read the null jump in the actual trace](../diagrams/null-jump-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[A0 id 0] --> B[A1 id 1]
 B --> C[C0 id 2]
 D[B0 id 4] --> C
 C --> E[C1 id 3]
 E --> F[null id -1]
 G[Update 6: both cursors id 2] -. query result .-> C
```

</details>
