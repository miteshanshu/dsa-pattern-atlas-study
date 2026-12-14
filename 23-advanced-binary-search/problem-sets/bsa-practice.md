# The practice route

![Diagram: the two practice routes](../diagrams/bsa-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[2226 Maximum Candies] --> B[A bigger pile size serves fewer children]
    B[A bigger pile size serves fewer children] --> C[Take the largest size that serves enough]
    C[Take the largest size that serves enough] --> D[2064 Minimized Maximum]
    D[2064 Minimized Maximum] --> E[A bigger load needs fewer stores]
    E[A bigger load needs fewer stores] --> F[Take the smallest load that fits]
```

</details>

## 2226. Maximum Candies Allocated to K Children

Piles of candies and a number of children, and the largest pile each child can be given. Piles are split but never merged, so a pile of a fixed size serves the count of whole piles that fit inside each pile, and a bigger size can only serve fewer children. The answer is the largest size that still serves every child.

[The solution](../solutions/maximum-candies-allocated-to-k-children-2226.md)

## 2064. Minimized Maximum of Products Distributed to Any Store

Product types and a number of stores, and the smallest possible largest load in a store. A store takes one product type only, so a fixed load needs one ceiling division per type, and a bigger load can only need fewer stores. The answer is the smallest load that fits in the stores available.

[The solution](../solutions/minimized-maximum-of-products-distributed-to-any-store-2064.md)

## Why these two

The row's subject is one predicate read in two directions, so the picks are the two directions rather than two versions of the same one. 2226 asks for a maximum and its test counts how many children a pile size serves, and 2064 asks for a minimum and its test counts how many stores a load needs. Both fix their range of candidates in the statement, both are free in the official catalogue, checked on the day this row was written, and both are new to the atlas. The named problems of the later rows of this chapter, such as Koko eating bananas and the ship capacity, are left to those rows rather than spent here.

## Where to read next

- [The predicate is the answer](../explanations/bsa-predicate.md)
- [The ledger of cases](../worked-examples/bsa-ledger.md)
- [Monotonic feasibility predicate](../../patterns/monotonic-feasibility-predicate.md)
