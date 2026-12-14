# Two Dummy Lists

[Linked List](../14-linked-list/README.md) | [Main lesson](../14-linked-list/notes/25-partition-linked-list.md) | [Root](../README.md)

## Central idea and why it works

When one walk has to build two chains at once, each chain needs a head and a tail. Two dummy nodes give the heads, so the first node of either chain is attached by the same code as every later node, and the tails give the append in one write with no search.

The pattern is what makes a stable partition of a chain a single pass: the walk decides which chain a node belongs to, appends it there, and never returns. The two chains are joined at the end, and the dummies are thrown away, so the answer costs two nodes and two extra writes.

![Diagram: Two chains built in one walk](diagrams/two-dummy-lists.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two answers, one walk"]
 A --> B["A dummy for each"]
 B --> C["Attach to its own tail"]
 C --> D["Join the two at the end"]
 D --> E["No look back"]
```

</details>

## Recognition and preconditions

Use this when a chain has to be split into two groups that keep their order, or when two answers are built in one walk.

- Each node must belong to exactly one group, decided by a test the walk can make on the node alone.
- The order inside each group has to be the order the nodes were read, which is what appending to a tail gives.
- The join has to be made explicitly: the last node of the first group points at the head of the second.
- The last node of the second group has to be closed, or the answer inherits the link that was there.
- The dummies must be thrown away, and the answer is the first dummy's next.

## Template implementation

The template is the two dummy route from the linked-list chapter: two heads, two tails, one attachment per node, then the join and the close.

```java
    public ListNode twoDummy(ListNode head, int x) {
        reset();
        ListNode smallDummy = new ListNode(0);
        ListNode bigDummy = new ListNode(0);
        ListNode smallTail = smallDummy;
        ListNode bigTail = bigDummy;
        for (ListNode walk = head; walk != null; walk = walk.next) {
            if (walk.value < x) {
                smallTail.next = walk;
                linkWrites++;
                smallTail = walk;
            } else {
                bigTail.next = walk;
                linkWrites++;
                bigTail = walk;
            }
        }
        passes++;
        smallTail.next = bigDummy.next;
        linkWrites++;
        bigTail.next = null;
        linkWrites++;
        return smallDummy.next;
    }
```

## Complexity and when to choose it

One pass over the chain, so time is the node count, and the extra space is two nodes and two tail references. The writes are two per node plus two, one attachment each and then the join and the close, which is eight on the six node lesson chain.

Choose it for a stable partition, for splitting a chain around a value or a parity, or whenever two answers are built in one walk. Choose a sort when the order inside the groups does not matter, and choose an array when the answer is indexed rather than linked.

## Where it goes wrong

- Forgetting the join, so the answer is the first group with the second one lost.
- Forgetting the close, so the last node of the second group still points at whatever followed it.
- Attaching to the dummy instead of the tail, which overwrites the head and loses nodes.
- Moving the tail on a node that was not attached, so a later node is written twice.
- Treating a node equal to the value as belonging to the first group, which breaks the stable order the problem asks for.
