# Forward and reverse traversal for directional state

## What is shared

Both directions visit indexed positions. Either can support linear work when each position has constant work. Reverse is a direction, not an asymptotic category opposed to Linear Scan. The important differences are what state is already available, what a write destroys and whether the current answer is final.

## Compare the same replacement problem

For greatest strictly to the right, the direct forward baseline rescans each suffix. It can mutate safely because writes stay before all future suffix reads. Its overlapping scans cost quadratic time. The reverse method summarizes the original processed suffix in one maximum and reuses it, so the same output takes linear time with the same constant auxiliary-space and in-place contract.

![Diagram: forward vs reverse traversal](diagrams/forward-vs-reverse-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Same right-maximum output<br/>Original: 4, 8, 2"] --> B["Method 1: forward baseline<br/>Rescan each strict suffix"]
 B --> C["Suffix reads repeat<br/>Quadratic time<br/>Constant auxiliary state"]
 C -->|"Alternative method"| D["Method 2: reverse reuse<br/>Retain original suffix maximum"]
 D --> E["Each value extends state once<br/>Linear time<br/>Constant auxiliary state"]
 E --> F["Both mutate to 8, 2, -1<br/>Same ownership and output"]
```

</details>

[Editable comparison source](diagrams/forward-vs-reverse-traversal.mmd). Both branches return the same position-aligned result. The improvement is reuse, not a changed question. The [practice explanation](../problem-sets/replace-elements-with-greatest-element-on-right-side.md) contains both compiled mutating methods and their proofs.

## Preconditions and update order

The reverse method needs cheap indexed access and a sufficient suffix summary. Write the old maximum before including the current original value. Save that value before an in-place write. A final minus-one sentinel is not a universal lower bound for generalized negative inputs. A fresh-output version is appropriate when the caller forbids mutation, but its n result slots must be counted.

## Stopping rules can select the other direction

[Find Pivot Index](../problem-sets/find-pivot-index.md) asks for the leftmost balance point, not every suffix maximum. Its prepared-total method tests candidates forward. Earlier failures prove that the first equality is leftmost. On `[0,0]`, reverse order with immediate return produces one, while the requested answer is zero. Reverse processing could retain and revise a candidate, but then the early-stop rule has changed and must be proved separately.

The total-based pivot method takes two linear passes and constant auxiliary state. The first pass is still required by this implementation even when candidate zero qualifies. Direct pivot rescanning can be quadratic. Do not compare a one-scalar suffix maximum with a different positional balance query and call one universally better.

## Strengths, limits and choice

Forward prefix state is natural when each next answer extends earlier processed information or when earliest qualifying position settles the result. Reverse suffix state is natural when each answer needs later originals that can be summarized. Neither direction permits sorting away original positions or discarding information the output still needs.

A compact maximum does not answer arbitrary suffix queries. A sum does not retain order, membership or a maximum. If the proposed state is insufficient, changing direction alone cannot repair it. Start with the direct definition, identify repeated work, then prove a summary and its update order. State mutation, every pass, returned storage and the domain assumptions before choosing.

[Array Traversal](../04-arrays/notes/01-array-traversal.md) | [Linear traversal](../patterns/linear-traversal.md) | [Reverse traversal](../patterns/reverse-traversal.md) | [Repository root](../README.md)
