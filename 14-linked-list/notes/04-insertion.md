[Linked List](../README.md) | [Repository root](../../README.md)

# Insertion

## The row and what it asks

This row is the fourth lesson of the chapter and the first about building a chain rather than reading one. The source row is Insertion with two techniques, Head and Tail and Middle Pointer Updates. Both names describe the same act in different places: a new node is joined to the chain by writing references, and where it is joined decides how many references are written and how far the code walks first.

## The node and the head

A node holds a value and the reference to the next node. The list holds the head, and this lesson's list also holds the tail and a count. A node that has been joined is reachable from the head; a node that has not been joined is not in the list at all, however complete it looks.

The empty list is a head that is nothing, a tail that is nothing and a count of zero. Every call in this lesson answers the empty list, because it is the case where an insertion writes no node field at all: joining the first node writes the list's own head and tail references, and the node's next reference stays nothing.

## The three places

There are three places to insert, and each has its own cost.

- At the head. One write and no walk. The new node's next reference takes the old head, and the list's head takes the new node.
- At the tail. One write and no walk if the list keeps a tail reference, because the last node is in hand. Without that reference the same insert costs a walk of one step per node before it can write anything.
- In the middle. A walk to the node before the place, then two writes: the new node's next reference takes that node's successor, and the node before the place takes the new node.

The lesson list shows all three on one list, and the counters of the demo are the argument of the row: add first costs 0 steps and 1 write, add last costs 0 steps and 1 write because of the tail reference, add last by walking costs 5 steps and 1 write on a six node list, and insert at position two costs 2 steps and 2 writes.

![Diagram: The three places](../diagrams/04-insertion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A new node"] --> B["At the head: one write"] --> C["At the tail: one write with a tail"] --> D["In the middle: walk then two writes"] --> E["Sorted: the walk compares values"] --> F["The join comes before the repoint"]
```

</details>
## The lesson runs

The list three, one, four is built with three add last calls and costs 2 writes, because the first node writes no field.

- Add first five: the list reads five, three, one, four in 0 steps and 1 write.
- Add last six: the list reads five, three, one, four, six in 0 steps and 1 write.
- Add last by walking eight: the same list with eight at the end, in 5 steps and 1 write, which is what the tail reference saves.
- Insert seven at position two: 2 steps and 2 writes.
- Insert two after the value four: 5 steps and 2 writes.

On a sorted list one, three, four, inserting two costs 1 step and 2 writes, inserting zero costs 0 steps and 1 write because a head insert needs no walk, and inserting nine costs 5 steps and 2 writes on the list that has grown to five nodes.

## The order of the two writes

The middle insert writes the new node's next reference first and the node before it second. That order is the whole safety of the call. Until the new node points at its successor, the successor is reachable only through the node before the place; if that node is repointed first, the rest of the chain is lost, with nothing to see until the list is walked. Writing in this order also means the call needs no saved reference: the node before the place is already a local variable.

## Why a tail reference is a choice

A tail reference makes an insert at the end cost one write and no walk. It also has to be kept true by every call that changes the end: an insert after the last node moves the tail, and a removal of the last node moves it back. A list that forgets one of those moves answers the next insert wrongly. This row's list keeps the tail, every call that can change the end updates it, and the tests check the tail after every kind of call.

## What the row does not promise

It does not promise a constant time insert in the middle: reaching the place still costs a walk of one step per node. It does not promise that a node in hand can be inserted after without knowing the list. It does not cover deletion, which is the next row, and it does not cover the insert before of a doubly linked list, which the previous lesson took. Two lists may share a node, and this row's code does not check for it.

## Where the numbers come from

The demo prints every number above and the official examples of the three practice problems. The tests check the same counters call by call, and an array reference agrees with the list on five families of two hundred random calls. Steps count nodes visited and writes count next references written; a call that writes no node field, such as an insert into the empty list, reports zero writes and is still correct.
