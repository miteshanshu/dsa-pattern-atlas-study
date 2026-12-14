# Two-anchor owner and credit ledger

I use the same anchors with two different answer conditions. That makes the source of every credit visible. Sorting the private copy of [1,0,-1,0,-2,2] gives [-2,-1,0,0,1,2]. The two zero positions stay distinct.

![Diagram: Two-anchor owner and credit ledger](../diagrams/two-anchor-owner-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Anchors -2,-1; suffix 0,0,1,2"] --> B["Exact target0: reject first zero row"]
 B --> C["Reject second zero row"]
 C --> D["Endpoints1,2 match: product1"]
 E["Same anchors; strict sum <0"] --> F["First zero row: credit3"]
 F --> G["Second zero row: credit2"]
 G --> H["1+2 reaches0: reject equality"]
```

</details>

[Editable source](../diagrams/two-anchor-owner-ledger.mmd).

## Exact sum zero

|First/second positions|Suffix probe positions|Sum|Credit and next state|
|---|---|---|---|
|0,1|2,5|-1|0; left 3|
|0,1|3,5|-1|0; left 4|
|0,1|4,5|0|1 times 1; suffix finished|
|0,2|3,5|0|1 times 1; left 4/right 4|
|0,3|4,5|1|0; right 4|
|1,2|3,5|1|0; right 4|
|1,2|3,4|0|1 times 1; suffix finished|
|1,3|4,5|2|0; right 4|
|2,3|4,5|3|0; right 4|

The exact total is 3. The separate anchors 0,3 and 1,3 were not skipped, even though their zero values repeat. In this input they happen to contribute zero. In five zeros they are needed.

## Strict sum below zero

For owners 0,1, the first zero credits partners 3,4,5. The next zero credits 4,5. The final endpoints 1,2 reach exactly 0, so that pair is excluded. This owner contributes 5. Owner 0,2 first rejects endpoint 2, then credits the pair of remaining 0 and 1, contributing 1. The other owners contribute 0. Total 6.

Notice that the exact algorithm rejected the first zero row entirely, while the threshold algorithm credited all three partners. Copying equality logic into a strict boundary would undercount. Copying boundary credit into equality would overcount.

## Duplicate endpoints and anchors

For anchors 0,1 in six zeros, the suffix has width 4 and contributes choose(4,2)=6. Owner 0,2 contributes 3, owner 0,3 contributes 1, owner 1,2 contributes 3, owner 1,3 contributes 1, owner 2,3 contributes 1. Total 15=choose(6,4). The implementation's all-equal shortcut computes this exact total after sorting instead of executing the trace.

For unequal endpoint values in [-2,-2,0,0,0,2,2] with anchors at positions 0,1 and target 0, the required suffix pair is 2+2. The scan discards zero rows before finding the final equal 2 suffix and credits 1. With anchors-2,0, the matching suffix 0 and 2 runs have counts 2 and 2 for the first eligible zero anchor, credit 4. Run sizes are measured inside this owner's current suffix, never across the whole array.

## Temporal pair alternative

Original input [1,0,-1,0,-2,2], third 2: insert pair(0,1), sum 1. Query fourth 3,4,5. Required earlier sums 1,3,-1 respectively. Only fourth 3 matches, giving original selection(0,1,2,3).

At third 3, insert pairs(0,2) sum 0 and(1,2) sum-1. The earlier sum 1 remains. Query fourth 4,5. Required sums 2,-2 have no matches. At third 4, insert pairs ending 3: sums 1,0,-1. The map now has sum 0 twice and sum 1 twice. Query fourth 5 needs 0 and credits 2. Overall 3. Every stored second index is below current third.

## Check against the real output

The [compiled demo](../src/main/java/atlas/twopointers/TwoAnchorQuadruplesDemo.java) prints 3 exact,3 pair-prefix,6 below 0 and 9 in [-1,1]. [Tests](../src/test/java/atlas/twopointers/TwoAnchorQuadruplesTest.java) compare all public query types with independent original-index loops. Try changing one zero to 1, recompute the owner contributions, then run the demo after adjusting a private input. Do not change historical evidence to match a new example.

[Chapter](../README.md) | [Repository](../../README.md)
