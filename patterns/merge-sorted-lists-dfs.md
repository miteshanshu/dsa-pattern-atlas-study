# Merge Sorted Lists and Depth First Order

[Linked List](../14-linked-list/README.md) | [Main lesson](../14-linked-list/notes/23-flatten-linked-list.md) | [Root](../README.md)

## Central idea and why it works

Depth first order reads a node, then everything that hangs under it, then the node's next. Two techniques share that order. A merge of sorted runs takes the front of each run in turn and never looks past it, which is a depth first choice made one comparison at a time. A flatten of a multilevel chain splices each child run in at the node that holds it and carries on after the run's tail, which is the same order written as a splice.

Both are the same move: a run that is already in order is attached whole rather than walked into. A merge attaches the rest of a spent run with one write; a flatten attaches the child's tail to the node's next with one write. Neither reorders anything inside the run, because the run is already in the order the answer wants.

![Diagram: Depth first order, spliced or merged](diagrams/merge-sorted-lists-dfs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Depth first reaches a child"]
 A --> B["Splice the run in place"]
 B --> C["Join tail to the next"]
 C --> D["Merge keeps the order"]
 D --> E["One flat sequence"]
```

</details>

## Recognition and preconditions

Use this when the answer is a depth first order over a structure that has more than one link per node, or when two ordered runs have to become one.

- Each node must expose the links the order follows, and a child run must be reachable from the node that holds it.
- The run being spliced has to be in the order the answer wants before it is spliced, or the join attaches the wrong sequence.
- The node's next has to be read before it is overwritten, because the splice replaces it.
- The child link has to be cleared, or the answer is flat and still carries a level.
- A merge needs the two fronts only, and a splice needs the two ends only.

## Template implementation

The template is the recursive route from the linked-list chapter: the splice is three joins and one clear, and the child run is flattened before its tail is used.

```java
    private void link(FlatNode from, FlatNode to) {
        if (from != null) {
            from.next = to;
            writes++;
        }
        if (to != null) {
            to.prev = from;
            writes++;
        }
    }

    /** Route one: recurse into the child, splice it in, then carry on after its tail. */
    public FlatNode recursive(FlatNode head) {
        reset();
        walkRecursive(head);
        return head;
    }

    private void walkRecursive(FlatNode head) {
        FlatNode walk = head;
        while (walk != null) {
            visits++;
            FlatNode next = walk.next;
            if (walk.child != null) {
                FlatNode child = walk.child;
                walk.child = null;
                writes++;
                walkRecursive(child);
                FlatNode childTail = tailOf(child);
                link(childTail, next);
                link(walk, child);
                walk = childTail;
            }
            walk = next;
        }
    }
```

## Complexity and when to choose it

A flatten visits every node once, and the tail of each child run is walked once more, so time is the node count plus the total length of the child runs, and the extra space is the nesting depth. The stack form trades that space for a heap stack and writes both links of every node; the collect form writes them too and adds a list.

Choose the recursive splice when the nesting depth fits the call stack, which is almost always. Choose the stack when a chain can nest deeper than the stack allows, or when a loop is easier to reason about. Choose the collect form when the order is needed for something else as well, because the list it builds is that order.

## Where it goes wrong

- Splicing a child run before flattening it, so the tail joined is the run's head.
- Joining the node to the child but not the tail to the next, which cuts the rest of the chain off.
- Forgetting to clear the child link, which leaves a level attached to a chain that looks flat.
- Walking level by level, which gives a flat chain in the wrong order.
- Merging two runs by comparing past the fronts, which is more work than the merge needs.
- Rebuilding nodes instead of relinking them, which copies instead of splicing.
