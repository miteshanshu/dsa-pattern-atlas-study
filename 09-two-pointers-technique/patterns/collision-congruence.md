# Floyd collision congruence and a head-anchored reset

[Chapter](../README.md) | [Repository](../../README.md)

## Recognition and preconditions

Use this pattern when a state has one deterministic successor, reachable states are finite, and repeated identity matters. In a linked list the state is the node reference and next is the successor. A numeric process needs its own bounded-state argument before the same reasoning applies. The [main note](../notes/16-linked-list-cycle-detection.md) defines null termination and the checked implementation's result contract.

A visited-identity map is the direct baseline. Floyd trades that map for two references moving at different speeds. It answers detection and can recover entry and length, but does not retain the whole path. A stable list is required for the duration of the call. Payload values and sorted order play no role.

## Collision is a modular condition

Let x(t) be the node reached after t hops from head. Once t>=mu, its cycle offset is (t-mu) modulo lambda. In the standard loop, after d rounds slow=x(d) and fast=x(2 d). Equality in the cycle gives d=0 modulo lambda. This formula uses total distance d, including any complete slow laps. It does not assume slow reaches the meeting in its first circuit.

When both pointers are in the loop, their relative offset changes by one modulo lambda per round. Every residue is reached, so equality occurs. The first tested meeting has d>0. For a pure circle, starting equality is not enough; movement still happens before the test. For an acyclic chain, a safe double hop eventually fails instead.

## Why resetting finds the entry

The meeting has cycle offset (d-mu) modulo lambda. Moving another mu hops puts it at d modulo lambda, which is zero. A reference at head reaches entry in exactly mu hops too. Before those mu hops, the head reference is outside the cycle and cannot equal a loop reference. Their first equality is therefore the entry, not merely some later shared node.

Either reference may be reset, because at collision both point to the same object. Variable names do not change the proof. A fresh head reference makes the roles explicit. If mu=0 the references are already equal at the entry after reset, so the second loop correctly makes zero moves.

## Template implementation

The [source](../native/cycle-entry-template/CycleEntryTemplate.java) compiles independently. Its Node contains only a next reference because payloads are irrelevant. The template returns an original input node or null. It does not allocate or change the list.

```java
class CycleEntryTemplate {
  static final class Node { Node next; }
  static Node entry(Node head) {
    Node slow = head;
    Node fast = head;
    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
      if (slow != fast) continue;
      Node anchor = head;
      while (anchor != slow) {
        anchor = anchor.next;
        slow = slow.next;
      }
      return anchor;
    }
    return null;
  }
}
```

The checked [Shape implementation](../src/main/java/atlas/twopointers/ReachableCycle.java) additionally counts the loop and tail with long counters. Its map baseline uses reference equality explicitly. Native judge examples instead use the platform's ListNode type.

## Dry run and a speed-change counterexample

For A-B-C-D-E-C, mu=2 and lambda=3. After rounds 1, 2 and 3, the reference pairs are B/C, C/E and D/D. The meeting distance d=3 is divisible by lambda, while D's entry offset is one. Reset gives A/D, then B/E, then C/C. The [compiled ledger](../worked-examples/identity-cycle-ledger.md) checks the implementation's resulting shape.

Now take A-B-C-B, mu=1 and lambda=2. With speeds 1 and 3 from A, the first moved pair is B/B. They do collide. Resetting one to A leaves A/B. Moving both once gives B/C, then C/B forever. Collision alone did not establish the standard d=0 modulo lambda condition: only 2 d=0 modulo lambda was known. This is why changing speeds is a proof change, not a harmless optimization.

Starting fast one node ahead similarly changes total distances to d and 2 d+1. Do not reuse the reset code without deriving the new offset. For detection alone, different phases and speeds require their own modular analysis.

## Costs, variants and limits

Standard entry recovery is O(mu+lambda) time and O(1) auxiliary space. A cyclic result's lambda can be counted by one full lap. An acyclic full-length result needs a separate end-to-end count. The identity-map baseline takes expected linear time and linear storage. General graph DFS, all-component stamping and Brent's block-doubling method solve related problems with different invariants. This lesson does not claim a benchmark advantage or implement Brent.

The [comparison](../comparisons/one-successor-or-global-visitation.md) helps choose by output and graph shape. Practice [141](../solutions/reference-cycle-141.md), [142](../solutions/reference-entry-142.md) and [2360](../solutions/current-walk-cycle-2360.md) with their separate preconditions. For revision, show exactly where the proof uses stable links, a common start and the 1:2 speed ratio.

![Diagram: collision congruence](../diagrams/collision-congruence.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Confirmed moved collision<br/>slow distance d<br/>fast distance 2d"] --> B["Same cycle node<br/>d mod lambda = 0"]
 B --> C["Meeting offset<br/>(d - mu) mod lambda"]
 C --> D["Reset ONE to head<br/>other stays at meeting"]
 D --> E["Both move mu hops<br/>head reaches entry<br/>meeting offset becomes zero"]
 E --> F["First equality is ENTRY<br/>mu = 0 needs zero moves"]
```

</details>

[Editable diagram](../diagrams/collision-congruence.mmd) | [SVG](../diagrams/collision-congruence.svg)
