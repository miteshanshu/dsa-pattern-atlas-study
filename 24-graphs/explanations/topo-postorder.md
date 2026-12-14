# Finishing last, then reading backwards

## The rule

Walk the graph depth first. A vertex is finished only after every vertex it points at has finished. Write vertices down in the order they finish, then reverse that list.

The reversal is the whole trick: an edge points from a vertex to one that finished before it, so reversing turns every edge around.

## Why finishing order is backwards

If a vertex points at another, the walk cannot finish the first before the second, because the second is finished inside the first's call. So in finishing order the target always comes earlier, and in the reversed list it comes later. That is exactly the promise an order has to keep.

## The one thing to watch

A vertex met again while it is still on the current path closes a cycle. A vertex already finished is fine to meet again, because a diamond has two paths to the same place and that is not a cycle.

The distinction is the chapter's: the path is what matters, not the visit.

## The guard

```java
                if (at < 0) {
                    return new int[0];
                }
```

![Diagram: finish, then reverse](../diagrams/topo-postorder.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Visit a vertex"] --> B["Finish what it points at"]
    B --> C["Write it down"]
    C --> D["Reverse the list"]
```

</details>

## When to prefer it

The depth-first way costs the same as Kahn's and needs a call stack rather than a queue. It is the natural choice when the order is a by-product of a walk already being made, such as a walk that also answers whether a cycle exists. Kahn's is the natural choice when the graph arrives as counts, or when the order must be built without recursion.

## Where it goes wrong

- Reversing nothing, which gives an order pointing backwards.
- Treating a finished vertex as a cycle, which rejects every diamond.
- Writing the vertex on entry rather than on exit, which gives preorder and not an order.
- Recursing on a large graph without checking the depth, which overflows the stack where Kahn's would not.
