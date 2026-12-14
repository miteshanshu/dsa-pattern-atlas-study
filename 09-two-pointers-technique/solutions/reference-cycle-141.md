# 141, a moved reference collision proves a cycle

[Chapter](../README.md) | [Repository](../../README.md)

## Contract and baseline

[141 Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) is currently Easy. The ordinary instance method takes only ListNode head. pos is test-construction metadata. A null head is valid. Nodes can share values, and equality of their payloads says nothing about whether following next loops.

The direct baseline records node identities until null or a repeated reference. Expected time and extra storage are linear in the distinct reachable nodes. The [main lesson](../notes/16-linked-list-cycle-detection.md) uses an explicit identity map for that baseline. The constant-memory follow-up asks us to remove this recorded path.

## Why the pointer method works

Both references begin at head. The guard ensures a safe double hop. After moving, an equal pair proves the same node was reached at two different positive traversal distances. In a cycle their relative gap changes by one modulo lambda, so they eventually meet. In an acyclic chain the fast reference eventually has no valid two-hop continuation.

Before the first move, equality is expected and proves nothing. Comparing runner.val and scout.val would falsely accept an acyclic chain of equal values. The implementation compares references and writes no links.

## Complete ordinary Java implementation

The platform provides ListNode. The [native source](../native/linked-cycle-141/Solution.java) compiles with a separate fixture matching that node shape. Its [adapter](../src/main/java/atlas/twopointers/adapters/cycle141/Cycle141.java) changes only package and outer class, not algorithm logic.

```java
public class Solution {
  public boolean hasCycle(ListNode head) {
    ListNode runner = head;
    ListNode scout = head;
    while (scout != null && scout.next != null) {
      runner = runner.next;
      scout = scout.next.next;
      if (runner == scout) {
        return true;
      }
    }
    return false;
  }
}
```

## Follow the current examples

For values[3,2,0,-4] with the tail linked to index 1, name nodes A,B,C,D. The first moved pair is B/C, the second C/B and the third D/D. Return true. The collision need not be the entry B.

For[1,2] linked back to index 0, first pair is B/A and second A/A, so true. For one node with next=null, the guard fails immediately and returns false. A one-node self-loop passes the guard and collides after one moved round. Null head also returns false without dereferencing it.

## Costs, limits and checks

Time is O(n) for an acyclic chain or O(mu+lambda) for a cyclic reachable shape, with O(1) auxiliary space. The method returns no path and counts no cycle length. Links must be stable; concurrent rewiring is outside the contract. It detects only the component reachable from head.

The [application tests](../src/test/java/atlas/twopointers/SuccessorCyclePracticeTest.java) run all current examples. Separate native executions check random tail/loop shapes, equal payloads and preservation of every next reference. Local success is not an online accepted verdict.

Continue to the [entry solution](reference-entry-142.md) only after explaining why a collision can differ from entry. Return to the [practice hints](../problem-sets/cycle-identity-practice.md) or [proof](../patterns/collision-congruence.md) for revision.

![Diagram: reference cycle 141](../diagrams/reference-cycle-141.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A:3 head"] --> B["B:2 entry"]
 B --> C["C:0"]
 C --> D["D:-4 collision at round 3"]
 D --> B
```

</details>

[Editable diagram](../diagrams/reference-cycle-141.mmd) | [SVG](../diagrams/reference-cycle-141.svg)
