[Backtracking](../README.md) | [Repository root](../../README.md)

# What the lesson code promises

## The three calls

The lesson class has three calls that answer the same question: plain, bounded and ordered. Each takes the weights, the values and the capacity, and each returns the largest value that fits. A reader can run any of the three and compare.

## What it refuses

Four inputs are refused before any walk starts, and each of them answers zero with no call spent: a missing weight list or a missing value list, two lists of different lengths, an empty list, and a capacity below zero. The tests check every one of those inputs.

A capacity below zero is refused rather than treated as zero, because a bag that cannot hold anything is a mistake in the caller and not a bag of capacity zero. The row keeps that reading.

## What the counters mean

The counters describe the last run of that object and nothing else: calls, placements, cuts and the deepest item reached. A second run on the same object resets them, so a reader who wants two sets of counters uses two objects, which is what the demo does.

Calls counts every call of the walk, including the ones at the end of the items and the ones that are cut. Placements counts the take branches the walk actually followed. Cuts counts the calls the bounded and ordered walks stopped early. The plain walk never cuts, so its cut count is zero.

## What it does not touch

The walk copies both lists before it starts, and the ordered walk builds its own two lists in ratio order. A caller's arrays come back unchanged, and the test class checks that on the nine item lists.

## What the answer does not depend on

The answer is the same under all three walks, and the ordered walk's answer does not depend on how ties in the ratio are broken. The row breaks ties by the earlier index, which keeps a run repeatable, and the answer is the same either way because the same items are considered.

## What it does not promise

It does not promise a running time. It does not promise that the ordered walk makes fewer calls than the bounded one, and the six item run of the lesson is the case where it makes more. It does not promise anything about inputs whose weights or values are negative, and it does not sort or change the caller's lists.

![Diagram: The contract](../diagrams/branch-and-bound-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Inputs checked first"] --> B["Counters of the last run"] --> C["Same answer in any order"] --> D["Caller arrays unchanged"]
```

</details>
