# Cancel a prefix mismatch by switching paths

[Chapter](../README.md) | [Repository](../../README.md) | [Main note](../notes/18-find-intersection-of-linked-lists.md)

## Recognition and boundaries

Look for two finite successor paths that can share a suffix, and a query asking for the first shared object. The extra work comes from unequal private prefixes. Each cursor can traverse its own path and then the other prefix, making the private-prefix contribution equal without counting it first. This is not an array value-intersection rule, and it is not fast/slow traversal: both cursors make one update per loop.

Use it when next is a stable single successor and both paths terminate at null. It does not apply unchanged to arbitrary directed graphs with branches, cyclic paths or a query about equal stored values. Parent-pointer paths in a valid rooted tree have a related suffix argument, but they are a separate problem contract, not evidence that every tree query uses this template.

## Template implementation, complete standalone Java 17

```java
/** Trusted finite chains only. This standalone class never writes a next link. */
public final class PathSwitchTemplate {
    private PathSwitchTemplate() { }
    public static final class Node {
        public final int value;
        public Node next;
        public Node(int value) { this.value = value; }
    }
    public static Node intersection(Node headA, Node headB) {
        Node a = headA, b = headB;
        while (a != b) {
            a = a == null ? headB : a.next;
            b = b == null ? headA : b.next;
        }
        return a;
    }
}
```

This class trusts termination and stable links. It never validates cycles, changes links or stores visited references. The checked core is a separate API. Returning an input node is intentional; output identity is the answer.

## Proof, including the first meeting

Write A as private prefix P of length a followed by shared suffix C of length c, and B as private prefix Q of length b followed by that same suffix. P and Q have no common node with one another or C. If a=b, after a ordinary next updates both cursors enter C together. Earlier positions were distinct private nodes. For c=0 they instead reach null together.

If a differs from b, there can be no first-pass meeting inside C: the cursors have a fixed nonzero offset there. The A cursor reaches null after a+c updates, spends one update jumping to B's head, and then crosses b private nodes. It reaches C after a+c+1+b updates. The B cursor reaches C after b+c+1+a updates. Both counts are a+b+c+1.

Check firstness by occurrence times, not just the equal total. A private node P[i] occurs at update i for the A cursor and b+c+1+i for the B cursor. Those times differ. A private node Q[j] occurs at update a+c+1+j for A and j for B, again different. A shared node C[k] occurs at a+k and a+b+c+1+k for A, and b+k and a+b+c+1+k for B. First-pass times differ because a differs from b. A mixed first/second-pass comparison also has a positive time difference, b+c+1 or a+c+1. Only the two second-pass times can match, first at k=0. Neither cursor repeats a node within one finite input walk. Therefore the first equal non-null reference is C[0]. If c=0, the first null times a and b differ; both second null times are a+b+1, so null is the first meeting instead.

The +1 belongs to this code's null-state jump. A different algorithm that switches in the same update as reaching null has a different state machine and needs its own proof, especially for disjoint inputs. Never mix counters between those variants.

## Complexity and space

The trusted query takes O(m+n) time and O(1) auxiliary state. A successful identical-head query can finish in O(1). Checked mode first runs two complete cycle validations, so even that case takes O(m+n) time under its contract. Numeric payload comparisons are zero in both paths.

The diagnostic trace uses an identity label table and a retained list, so its space is O(m+n), bounded here by a 256 combined-occurrence limit. Both chains' lengths count a shared suffix, because there are two input walks. The result node remains borrowed; numeric guard records do not change when links later change.

## How I check the pattern

Compare against nested identity search or a tail-array suffix oracle, not another copy of the switching loop. Generate disjoint, shared-head, shared-tail, equal-prefix and very unequal-prefix cases. Give every node the same value to defeat accidental payload comparisons. Snapshot every reachable next edge before the call and check exact reference equality afterward. The [ledger](../worked-examples/null-jump-ledger.md) makes each reset visible; the [comparison](../comparisons/reference-meeting-methods.md) shows when counting or sets may be clearer.


## Visual reasoning

![Diagram: Cancel a prefix mismatch by switching paths](../diagrams/path-length-cancellation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Unequal private prefixes a and b] --> B[A walk: a plus c next steps]
 A --> C[B walk: b plus c next steps]
 B --> D[One null-to-head update]
 C --> E[One null-to-head update]
 D --> F[Then b private steps]
 E --> G[Then a private steps]
 F --> H[Both totals: a plus b plus c plus 1]
 G --> H
 H --> I[First shared suffix node
or null if disjoint]
```

</details>
