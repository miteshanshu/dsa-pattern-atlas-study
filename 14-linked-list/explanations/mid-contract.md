[Linked List](../README.md) | [Repository root](../../README.md)

# What the lesson code promises

## The calls

- middle answers the node in the middle, taking the second of the two when the length is even.
- firstMiddle answers the node in the middle, taking the first of the two when the length is even.
- length answers the number of nodes, which is the count the two-pass form needs.
- isEven answers whether the length is even, from where the fast reference ends.
- split answers the two halves, with the middle node in the first half and the second half cut off by one write.

## What it refuses

None of the calls refuses anything, because none of them takes an index or a count. An empty chain answers nothing from middle, firstMiddle and split, answers zero from length and answers true from isEven. That is the whole of the empty case.

![Diagram: The contract](../diagrams/mid-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["middle answers a node"]
 A --> B["firstMiddle answers a node"]
 B --> C["length answers a count"]
 C --> D["isEven answers a flag"]
 D --> E["split changes one link"]
```

</details>

## What the counters mean

Each slow step is counted once, each fast step is counted as two, and each test of a reference is counted as a comparison. The widest gap is the largest distance between the two references at any point, which is what the invariant is about. A call that walks the whole chain to count the length reports one step per node and no fast steps at all.

## What the code does not promise

It does not promise constant time: every call is linear in the length. It does not promise to leave the chain alone, because split writes one link. It does not promise to detect a cycle; a cycle makes the loop run forever, which is why the next rows of this chapter are about detection.

## Where it is checked

The tests check the calls, the counters and the widest gap on the lesson chain, both middles on every length from zero to six, the split, the parity flag, and the agreement with an array reference on four hundred random chains.
