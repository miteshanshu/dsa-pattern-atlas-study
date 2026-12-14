# Slow-fast midpoint with an explicit parity anchor

[Chapter](../README.md) | [Repository](../../README.md)

## Recognition and preconditions

Use this pattern when a finite stable singly linked chain has no stored length and the task needs a positional half boundary. Both pointers follow next. Their initial offset determines which even-length middle is selected. This is not opposite-end array search, a fixed gap for nth-from-end, or a numeric median algorithm.

The [main note](../notes/17-find-middle-of-linked-list.md) distinguishes lower index floor((n-1)/2) from upper index floor(n/2). This standalone template trusts an acyclic null-terminated input and writes no links. The [checked core](../src/main/java/atlas/twopointers/MidpointQuery.java) rejects cycles first. That validation is an extra pass with constant storage, not an invisible guarantee of the raw pattern.

## Invariant and termination

Upper starts both references at index 0. After r rounds, one is r and two is 2r or null. Each guard permits two safe next reads. For n=2m, exactly m rounds leave one at m and two null. For n=2m+1, m rounds leave two on the tail and one at m.

Lower starts two at index 1 after the nonempty check. After r rounds, its conceptual index is 2r+1. Even n=2m stops at r=m-1, while odd n=2m+1 stops at r=m. Thus lower and upper differ only on even positive lengths. Each round progresses forward, so a finite acyclic list terminates. A cycle has no null endpoint and needs another algorithm or contract.

## Template implementation

The full [ordinary template](../native/middle-template/MiddleTemplate.java) returns a node reference. A null input is supported; no values are required.

```java
class MiddleTemplate {
  static final class Node { Node next; }
  // Stable finite null-terminated chain, no cycle validation here.
  static Node find(Node head, boolean upper) {
    if (head == null) return null;
    Node one = head, two = upper ? head : head.next;
    while (two != null && two.next != null) {
      one = one.next;
      two = two.next.next;
    }
    return one;
  }
}
```

## Trace and cost

For six nodes and upper=true, the pair of indices is (0,0),(1,2),(2,4),(3,null), returning index 3. For upper=false it is (0,1),(1,3),(2,5), returning index 2. On a singleton, upper begins (0,0), lower begins (0,null), and both return head. On empty input neither reads head.next.

Each next read is constant-time under the node representation, and the two references together advance O(n) edges. Total time is O(n), auxiliary space O(1). An optional stored trace changes space to O(n). Unlike a counting baseline, this positional kernel does not store a length. It does not improve the O(n) asymptotic bound or make two independent cursors into one stream iterator.

## Variants and failure conditions

A lower-middle split must sever its next edge to create independent halves, but this query template never does so. Deletion additionally needs a predecessor. Palindrome algorithms may find a half and reverse it; that is temporary mutation with restoration obligations, not a read-only midpoint query. A speed ratio other than 2 changes both the result formula and safe guard. Do not reuse the half-position proof without deriving the rounding.

For a numeric median, sort/select values instead. For nth-from-end, use a fixed lead rather than double speed. For cycles, use the earlier [Floyd lesson](../notes/16-linked-list-cycle-detection.md). For splitting and ownership, read the [comparison](../comparisons/middle-query-splice-or-split.md). Practise [876/2095/148](../problem-sets/middle-position-practice.md), and explain exactly why the two-node recursive split shrinks before calling it correct.

![Diagram: parity anchored middle](../diagrams/parity-anchored-middle.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Head is null?"] -->|yes| B["Return null<br/>no head.next read"]
 A -->|no| C["Choose initial offset"]
 C --> D["LOWER: fast = head.next"]
 C --> E["OR UPPER: fast = head"]
 D ~~~ E
```

</details>

[Editable diagram](../diagrams/parity-anchored-middle.mmd) | [SVG](../diagrams/parity-anchored-middle.svg)
