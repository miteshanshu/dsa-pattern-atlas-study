[Linked List](../README.md) | [Repository root](../../README.md)

# Singly Linked List

## The row and what it asks

The row of the PDF is Singly Linked List and its techniques are Node Traversal and Pointer Manipulation. A singly linked list is a chain of nodes, each holding a value and a reference to the node after it. The list itself is one reference, the head, and nothing else: there is no length, no index and no way back.

Two kinds of work follow from that shape. Node traversal walks the chain by following the next reference until it runs out, and it never changes anything. Pointer manipulation changes what a next reference points to, and it is where lists differ from arrays: nothing moves, one link is rewritten, and the chain that follows is a different chain.

## The node and the head

The lesson node holds a value and a next reference, and the head is the node where a walk starts. An empty list is a head that points at nothing, and it is a real case rather than a mistake: every call in the lesson has to answer for it.

The last node's next reference points at nothing, which is what ends a walk. That single fact is why a walk is a loop with a stop, and why a rewire near the end of the list has to be checked before it is written.

## The reading calls

Three calls only read. Size walks the chain and counts nodes. Sum walks the chain and adds values. Copy to an array walks twice, once to count and once to fill, because an array needs its length before it exists.

On the five node list three, one, four, one, five, size answers five in five steps and sum answers fourteen in five steps. Each step is one node visited, so a walk over n nodes costs n steps and no writes at all. That is the whole cost of traversal: one pass, no extra memory beyond a counter.

## The changing calls

Four calls write. Prepend makes a node and points it at the old head, which is one write and no walk. Append walks to the last node and points its next at a new node, which is five steps and one write on the five node list. Insert after a node saves the node's next reference into a local variable, points the new node at that saved node, and then points the node at the new node: one save and two writes. Remove by value walks with the node before the match in hand and points that node past the match, one write per removed node.

The order inside insert after is the point of the row. If the node's next reference were overwritten first, the rest of the chain would be lost, because the only reference to it lived in that field. The save is what makes the second write safe.

## The four lesson runs

The lesson prints the counters of every call on three lists, and each call starts from a fresh copy so that one call's writes do not hide another's steps.

The five node list three, one, four, one, five answers size five in five steps, sum fourteen in five steps, prepend nine to nine, three, one, four, one, five in one write, append six to three, one, four, one, five, six in five steps and one write, insert eight after the head to three, eight, one, four, one, five with one save and two writes, remove one to three, four, five in four steps and two writes, and reverse to five, one, four, one, three in five steps, five saves and five writes.

The two node list two, seven costs two steps to size and to sum, one write to prepend, two steps and one write to append, one save and two writes to insert, one step and no write to remove a value that is not there, and two steps, two saves and two writes to reverse.

The empty list costs no step and no write for size, sum, remove and reverse, one write for prepend, no step and one write for append, and it refuses an insert after a null node, because there is no node to insert after.

![Diagram: The chain](../diagrams/01-singly-linked-list.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Head holds the first node"] --> B["Each node holds a value"] --> C["and the next node"] --> D["Last node points nowhere"] --> E["Walk: follow next"]
```

</details>

## Why a rewire is not a move

In an array, inserting in the middle copies every later element. In a list, inserting after a node writes two links and leaves every other node where it was. The cost moves from the data to the walk: finding the node is a traversal of up to n steps, and the change itself is constant.

That is also why a list has no cheap random access. The only way to the k th node is to follow k next references, so the walk is the price of every operation and the counters of the lesson are counts of walks.

## What the row does not promise

The lesson does not promise that a list beats an array. A list wins when the changes are at a node already in hand, and loses when the work is indexing, because an array reaches the k th slot in one step.

It also does not promise anything about sharing. Two lists can share a tail, and then a write in one is visible in the other. The lesson builds fresh nodes for every call so that its counters mean one thing, and the page says that plainly.

## Where the numbers come from

Every count on this page is printed by the demo class of the lesson against the three lists. A reference over an array answers the same calls without links, and it agrees with the list calls on six lists in the demo and two hundred random lists in the tests.

## What to read next

- [Why a walk needs a saved reference](../explanations/list-walk-invariant.md) argues the order that keeps a rewire safe.
- [What the lesson code promises](../explanations/list-walk-contract.md) lists the calls, the counters and the refused input.
- [Five readings of one list](../comparisons/list-walk-forms.md) puts the traversal, the array copy, the dummy head and the three pointers side by side.
- [The ledger of one chain](../worked-examples/list-walk-ledger.md) follows one list through every call.
- [The practice route](../problem-sets/list-walk-practice.md) has three problems that walk and rewire a chain.
