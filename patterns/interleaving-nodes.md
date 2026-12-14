# Interleaving Nodes

[Linked List](../14-linked-list/README.md) | [Main lesson](../14-linked-list/notes/24-clone-random-pointer-list.md) | [Root](../README.md)

## Central idea and why it works

Two structures that need to be related node by node can be related by putting one inside the other. Interleaving copies each node of a chain directly after its original, so the chain reads original, copy, original, copy. Now the copy of a node is that node's own next link, and the copy of any node the original points at is that node's next link too.

That removes the lookup a map would do. A map answers the question "which copy belongs to this original" with a table; interleaving answers it with the link that is already there. The structure carries the answer, so the route needs no extra memory beyond the copy itself.

![Diagram: Interleave, read the neighbours, split](diagrams/interleaving-nodes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two structures, one list"]
 A --> B["Interleave them"]
 B --> C["Read the neighbour links"]
 C --> D["Split them apart"]
 D --> E["No extra memory"]
```

</details>

## Recognition and preconditions

Use this when a copy of a linked structure has to carry links that point anywhere inside it, and extra memory is the thing being limited.

- Every original node must have exactly one place to hang its copy, which is what a next link gives.
- The link the copy is hung on has to be read before it is overwritten, and the original's original next has to be saved while the copy is inserted.
- The structure has to be restored: the split rewrites both chains, so the original must read as it did before.
- It suits a chain, not a tree, because a tree node has more than one link and no single place for its copy.
- It needs the copy to be reachable from the original through a link the original already has, which is the whole assumption.

## Template implementation

The template is the interleaving route from the linked-list chapter: the weave inserts a copy after each node, the second pass wires the random links from the neighbours, and the third splits the two chains.

```java
    public RandomNode byInterleaving(RandomNode head) {
        reset();
        if (head == null) {
            return null;
        }
        for (RandomNode walk = head; walk != null; walk = walk.next.next) {
            RandomNode copy = new RandomNode(walk.value);
            copy.next = walk.next;
            walk.next = copy;
            writes += 2;
        }
        passes++;
        for (RandomNode walk = head; walk != null; walk = walk.next.next) {
            RandomNode copy = walk.next;
            copy.random = walk.random == null ? null : walk.random.next;
            writes++;
        }
        passes++;
        RandomNode copyHead = head.next;
        for (RandomNode walk = head; walk != null; walk = walk.next) {
            RandomNode copy = walk.next;
            walk.next = copy.next;
            writes++;
            copy.next = copy.next == null ? null : copy.next.next;
            writes++;
        }
        passes++;
        return copyHead;
    }
```

## Complexity and when to choose it

Three passes over the chain, so time is linear in the node count, and the writes are five per node against two for the map route: two to weave, one for the random link, two to split. The extra space is the copy itself and a few references, which is constant.

Choose it when memory is the constraint or the interviewer asks for a copy without a table. Choose a map when the structure is a tree, when the copy cannot be hung on a link the original already has, or when the route has to be easy to check.

## Where it goes wrong

- Stepping into the copy while weaving, so the walk treats copies as originals and the chain doubles again.
- Wiring the random link to the original's random target instead of that target's copy, which passes a shape check and fails disjointness.
- Splitting without reading the copy's next first, which loses the rest of the chain.
- Forgetting to skip the empty random link, which writes a link to nothing where the original had none.
- Leaving the chain woven, so the original now carries a copy after every node.
