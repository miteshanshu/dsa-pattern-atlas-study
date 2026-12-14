# Three groups do not choose the algorithm for me

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## Start with the output promise

All these approaches can produce a low group, a middle group and a high group. They differ in what survives inside those groups. [Low-mid-high partition](../notes/14-dutch-national-flag.md) preserves actual occurrences but not their relative order. Scalar counting reconstructs values and cannot preserve an associated payload. Stable scattering retains actual references and their encounter order but needs output storage.

Adjacent insertion is the simple ordered baseline for scalar colors. It can be stable if it shifts only strictly greater keys. Its worst case is quadratic, because every incoming low item can cross a long high prefix. Counting recognizes the constant domain and runs in linear time using three counters and a rewrite. DNF removes rewriting and classifies once under a trusted domain. None of those observations proves that one version is fastest on every machine.

| Need | Appropriate choice | Cost and limitation |
| --- | --- | --- |
| Scalar colors only, two phases allowed | Count then rewrite | Theta(k+1), constant space; no payload identity |
| Three-class permutation, unstable order allowed | Low-mid-high | Theta(k+1), constant space; outer regions not sorted |
| Original order inside every group | Fresh stable scatter | Theta(n+1), linear output storage |
| General total sorted order | A full sorting algorithm | One pivot partition is not enough |

## Why the stable baseline is different

Count low/equal group sizes, reserve three non-overlapping output intervals, then scan original references in encounter order. The next output cursor for the corresponding group advances. This is not reconstructing payload from counts. It places each existing reference exactly once. The [tagged example](../worked-examples/flag-tagged-stability.md) distinguishes values that scalar tests would hide.

The stable method allocates a fresh array. That storage must be named even when an interview convention calls it output instead of auxiliary space. A caller who insists on unchanged input can use that output directly. Cloning before DNF also preserves the original input but still does not make the resulting within-group order stable.

## Validation and copied-pivot costs

The checked color helper first verifies the entire selected domain, then partitions. Its kernel still has exactly kclassifications, but the public call has a validation pass too. A native 75 solution can use one classification pass because the official input already promises only 0,1,2. Invalid-call atomicity and literal one-pass work are different contracts, not a contradiction.

General partition compares int keys directly through Integer.compare, never subtraction or negation. A pivot from an array cell must be copied before swaps. Full-int values and a pivot absent from the range are supported. Equal interval length zero is a valid answer.

## Similar loops that need another proof

Medium 2161 requires stable less/greater encounter order. A normal DNF permutation can fail even when the category order is correct. [Its separate solution](../solutions/stable-pivot-scatter-2161.md) uses stable output scattering. Easy 905 needs only a binary even-prefix boundary. Hard 41 rechecks after destination swaps, but progress comes from newly fixed value homes, not one unknown interval shrinking on every swap. The [practice route](../problem-sets/flag-boundary-practice.md) makes those differences part of recognition.

Three-way quicksort recursively sorts both outer groups. Its total time and recursion stack need separate analysis. A pivot interval is not itself a sorted-array proof. Later Partition Array keeps its own source row and review.

![Diagram: three class order and stability](../diagrams/three-class-order-and-stability.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph A["Scalar categories"]
 A1["Counts then rewrite"] --> A2["Linear; constant words<br/>payload cannot be reconstructed"]
 end
 subgraph B["Unstable permutation allowed"]
 B1["Low-mid-high partition"] --> B2["Linear; constant words<br/>actual occurrences retained"]
 end
 subgraph C["Stable encounter order required"]
 C1["Count ranges, then scatter originals"] --> C2["Linear; fresh output array<br/>references and order retained"]
 end
 A2 ~~~ B1
 B2 ~~~ C1
```

</details>

[Editable diagram](../diagrams/three-class-order-and-stability.mmd) | [SVG](../diagrams/three-class-order-and-stability.svg)
