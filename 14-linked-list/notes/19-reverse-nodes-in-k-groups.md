[Linked List](../README.md) | [Repository root](../../README.md)

# Reverse Nodes in K Groups

## The row and what it asks

This row is the nineteenth of the chapter and the thirteenth about moving along a chain. The source maps it to two techniques, Group Reversal and Pointer Rewiring, and the two are the halves of one job: find where a group of k starts and ends, then turn that group round without losing the rest of the chain.

The question is a chain and a group size k, and the answer reverses every full group of k nodes in place. A last group that holds fewer than k nodes is left exactly as it is, in its own order. Values never move; the next references are rewritten.

That is the whole difference from the plain reversal two rows above. A plain reversal has no boundary to find, because the boundary is the end of the chain. Here every reversal needs a boundary first, and a group that is not full is not a group at all.

![Diagram: Eight nodes in groups of three](../diagrams/19-reverse-nodes-in-k-groups.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Eight nodes, k of three"]
 A --> B["Check k nodes ahead"]
 B --> C["Full group: rewire it"]
 C --> D["Short tail: leave it"]
 D --> E["Two groups, one tail"]
```

</details>

## Why a group is counted before it is touched

A chain does not know how long it is. To reverse a group the route has to know that the k th node exists before it writes anything, because a group of four is not reversed when k is five: it is left alone. So the first act on every group is a count, not a write.

The count walks k steps from the node before the group. If it lands on a node, the group is full and can be rewired. If it walks off the end first, the group is short, and the route stops with nothing written. On the eight node lesson chain with k of three that is three steps for the first group, three for the second, and three for the check that fails on the two node tail.

The count is also why the route walks some nodes twice. The reversal route measures a group and then rewires it, so every node inside a full group is visited once for the count and once for the rewiring. The [group page](../explanations/kg-group.md) takes the count on its own and shows what it buys.

## The rewiring, and the reference that makes the join free

Inside a full group the route does the plain three reference reversal: save the next node, point this node at the one behind it, step both forward. The difference from a whole chain reversal is where the "one behind" starts.

The route starts it on the node after the group, not on nothing. So the group's first node, which becomes its last, ends up pointing at whatever follows the group, and the join at the far end costs no separate write. Only the near end needs one: the node before the group is pointed at the group's old last node, which is now its first. That is one write per group on top of one write per node.

The trick is also the trap. A node that is still pointed into a group by the node before it, after the group has been rewired, would close a loop, so the near end write has to happen before the route moves on to the next group. The [rewiring page](../explanations/kg-rewire.md) follows the references one at a time and shows why no node is lost.

## The three routes and what they cost

The demo prints these numbers and the tests assert them, on the chain one through eight with k of three.

- Rewire in place: fifteen moves and eight writes, two groups reversed. Nine of those moves are the counts and six are the rewiring.
- Stack per group: eight moves and seven writes, two groups reversed. It touches each node once, pushing as it counts, and rebuilds each group from the stack.
- Recurse on the rest: fourteen moves and eight writes, two groups reversed. Each call counts its own group, rewires it, and then joins its own last node to what the next call answers.

So the in place route is not the cheap one in moves: fifteen against eight for the stack. It is the cheap one in space, because it holds four references and no array, where the stack holds k references. The row says that plainly rather than claiming the in place route wins. The recursion saves one move over the loop because its count stops when the reference becomes nothing, where the loop's count steps onto nothing and then stops.

With k of two the same chain costs seventeen moves and twelve writes and reverses four groups, and with k of eight it costs seventeen moves and nine writes and reverses one. The [comparison page](../comparisons/kg-forms.md) sets the three side by side.

## The edges

- k of one: the chain is handed back untouched, with no moves and no writes, because a group of one is already reversed.
- A single node with k of three: two moves and no writes, because the count steps onto the node and then onto nothing.
- A tail shorter than k: left in its own order, which is the whole point of counting first.
- k equal to the length: one group, the whole chain reversed, which costs the count plus the reversal and no join beyond the near end.
- k longer than the length: no group at all, and the chain comes back as it went in.

## Where it goes wrong

- Reversing the tail because it was reached, instead of counting it first, which changes an order the question asked to keep.
- Forgetting the dummy node, so the first group needs a branch of its own to find the new head.
- Starting the reversal's "behind" reference on nothing instead of on the node after the group, which then needs a second write to join the far end.
- Pointing the node before the group at the group's old first node instead of its new one, which cuts the group out of the chain.
- Counting k nodes from the group's first node rather than from the node before it, which reverses one node too many.
- Holding the group's last node in a separate variable and forgetting to join it, which loses every node after the first group.
- Running the recursion without a base case that returns the short tail unchanged, which reverses it on the way back.

## What to read next

- [Counting a group before reversing it](../explanations/kg-group.md) takes the boundary test on its own.
- [The sentinel that joins a group for free](../explanations/kg-rewire.md) follows the references inside one group.
- [Three routes and their costs](../comparisons/kg-forms.md) compares them on measured numbers.
- [One k group pass, call by call](../worked-examples/kg-ledger.md) walks the eight node chain group by group.
- [Practice](../problem-sets/kg-practice.md) holds two problems that move elements by a rule without grouping a chain.
- The shared guides [Group reversal](../../patterns/group-reversal.md) and [Pointer rewiring](../../patterns/pointer-rewiring.md) write the two techniques once for any chain.
- The earlier lessons [Reverse Linked List](07-reverse-linked-list.md) and [Reverse Recursively](08-reverse-recursively.md) are the same rewiring without a boundary.
