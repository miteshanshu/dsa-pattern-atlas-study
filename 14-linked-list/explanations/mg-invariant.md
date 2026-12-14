[Linked List](../README.md) | [Repository root](../../README.md)

# The merge invariant

## What stays true

Before every turn of the loop, three things hold.

- `dummy.next` through `tail` is a chain of the nodes taken so far, in the order they will appear in the answer.
- That chain is sorted, and `tail` is its last node.
- `a` and `b` are the first nodes of the two inputs that have not been taken, or nothing if that chain is used up.

The answer at the end is that chain with the remainder attached, and it holds every node exactly once because every node is either taken by the loop or attached as part of a remainder that has not been touched.

![Diagram: The merge invariant](../diagrams/mg-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Prefix is already merged"]
 A --> B["tail is its last node"]
 B --> C["a and b point at the first unused"]
 C --> D["Every taken node is placed"]
 D --> E["The prefix stays sorted"]
```

</details>

## Why it holds

It holds before the first turn because the prefix is empty and `tail` is the dummy, which is the chain's only node. `a` and `b` are the heads, which are the first untaken nodes.

It holds after a turn because of what the turn does. The two heads are compared; the smaller is attached to `tail.next` and `tail` moves onto it. Its value is at least the previous `tail`'s value, because that is what the comparison just established, so the prefix is still sorted. The pointer that was advanced skips the node just taken, so both pointers still name the first untaken node of their chain. The other pointer does not move, which is the part that goes wrong when a merge advances both.

## The exit

The loop stops when one pointer is nothing. Suppose it is `b`. Then `a` names the first untaken node of the left chain, and every node behind it is at least `a`'s value, because the left chain is sorted. And `a`'s value is at least `tail`'s value: at the last turn the comparison that did not take `a` established that `a` was not smaller than the node taken, and the node taken is now `tail`. So the whole left remainder belongs after `tail`, and one reference places all of it.

The same argument runs with the chains swapped. That is the whole proof of the survivor link, and it is why no comparisons are skipped.

## What the invariant does not cover

It says nothing about the inputs being sorted, and it cannot: the merge takes whatever order it is given. It also says nothing about the two chains being separate. A node that appears in both chains is a chain that is not really two chains, and the result then holds it twice or loops, depending on where it is.

## How it is checked

The suite merges two hundred random pairs of sorted chains through all three routes and compares each answer with a reference that reads both chains into arrays and merges the arrays. The standalone natives check three hundred pairs, and every check is a full comparison of the answers, not a spot check.
