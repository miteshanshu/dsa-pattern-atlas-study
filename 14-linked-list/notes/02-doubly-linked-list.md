[Linked List](../README.md) | [Repository root](../../README.md)

# Doubly Linked List

## The row and what it asks

The row of the PDF is Doubly Linked List and its technique is Previous-Next Pointer Updates. A doubly linked list is the chain of the first lesson with one more reference in every node: a node holds a value, the node before it and the node after it, and the list keeps both ends, the head and the tail.

The extra reference changes what a change costs. Every write to a chain now has a second write that keeps the other direction true, so an insertion is four writes rather than two, and a removal is two writes rather than one. What it buys is the operation a singly linked list cannot do at all: a node that is already in hand can be taken out of the list in constant time, without a walk to the node before it.

## The node, the head and the tail

The lesson node holds a value, a previous reference and a next reference. The list holds the head, the tail and a size, and both ends are closed: the head's previous reference is nothing, and the tail's next reference is nothing. An empty list has both ends nothing, which is the case every call has to answer.

The two references are not independent. For every node in the list, the node after it points back at it, and the node before it points forward at it. That agreement is the invariant of the row, and every call is written to leave it true.

## The reading calls

Three calls only read. Size follows next from the head and counts nodes. Sum forward does the same and adds values. Sum backward follows previous from the tail and adds the same values in the other order.

On the five node list three, one, four, one, five, each of the three costs five steps and answers the same sum, fourteen, from both ends. Reading costs the same in both directions, which is the first thing the extra reference buys: the last node is reachable in one step from the tail instead of five from the head.

## The changing calls

Six calls write. Add first makes a node and writes three fields: the new node's next, the old head's previous, and the head itself. Add last is the same at the other end, three writes. Insert after a node saves that node's next reference, fills the new node's two references, then rewrites the node and its old successor: one save and four writes, and the four writes are the row's technique. Insert before is the mirror image. Remove a node saves its two neighbours, then joins them: two saves and two writes. Move to front detaches a node and reattaches it at the head: two saves and six writes, with no walk, because the node is already in hand.

The order inside an insertion is the point of the row. The new node is filled first, because until both of its references are set it is not part of the list. Then the two neighbours are rewritten, and each of those writes is safe because the reference it overwrites is the one already copied into the new node. A removal has the same shape at a smaller size: both neighbours are read into locals before either is rewritten, because the first write destroys the reference the second one needs.

## The lesson runs

The lesson prints the counters of every call on three lists, and each call starts from a fresh copy so that one call's writes do not hide another's steps.

The list three, one, four answers size three in three steps, forward sum eight in three steps, backward sum eight in three steps, add first nine to nine, three, one, four in three writes, add last six to nine, three, one, four, six in three writes, insert eight after the head to nine, eight, three, one, four, six with one save and four writes, remove the tail to nine, eight, three, one, four with two saves and two writes, and move to front four to four, nine, eight, three, one with two saves, six writes and no step at all.

Moving the node that is already at the head costs nothing: the call returns before it saves or writes anything, and the counters stay at zero.

The single node list seven answers a removal with two writes and becomes empty, because both ends are rewritten to nothing. The empty list answers an add first with three writes, and its size, sum and walk all answer zero in no steps.

![Diagram: The doubly linked list](../diagrams/02-doubly-linked-list.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Head holds the first node"] --> B["Each node holds prev and next"] --> C["Both directions agree"] --> D["Insert fills the new node"] --> E["Then rewrites both neighbours"] --> F["A node in hand leaves in constant time"]
```

</details>

## Why the extra pointer is worth it

A singly linked list can only remove a node it can reach the node before, which is a walk of up to n steps. A doubly linked list reaches both neighbours from the node itself, so a removal is two saves and two writes whatever the position. That is exactly what the three practice problems of this row are built on: a cache that has to move an entry to the front, a history that has to cut everything after the current page, and a set of frequency buckets that has to move a key from one bucket to the next.

The price is one more field per node and one more write per change. On a five node list a singly linked prepend writes one field and a doubly linked add first writes three, and the counters of the lesson make that difference visible rather than asserted.

## What the row does not promise

The lesson does not promise that a doubly linked list is faster than a singly linked one. It is faster at removal and at moving a node, and it is slower at everything that only reads, because every node is bigger and every change writes twice as much.

It does not promise anything about a caller who keeps a reference to a removed node. The lesson leaves the removed node's own references alone, so a reader who kept it can still walk from it into a list it is no longer part of. The page says that plainly instead of clearing fields the row never asked for.

## Where the numbers come from

Every count on this page is printed by the demo class of the lesson against the three lists. An array reference answers the same changes and agrees with the list on six families of two hundred random lists each, and the tests check the same agreement on the lists they build.

## What to read next

- [Why both directions have to agree](../explanations/list-links-invariant.md) argues the order of the four writes.
- [What the lesson code promises](../explanations/list-links-contract.md) lists the calls, the counters and the refused input.
- [Five readings of one chain](../comparisons/list-links-forms.md) puts the forward walk, the backward walk, the sentinels and the buckets side by side.
- [The ledger of one chain](../worked-examples/list-links-ledger.md) follows one list through every call.
- [The practice route](../problem-sets/list-links-practice.md) has three problems that live on this structure.
