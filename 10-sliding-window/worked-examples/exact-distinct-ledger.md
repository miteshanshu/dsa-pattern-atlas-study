# Read the exact start band, not only the answer

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Fixed input and goal

The [runnable demo](../src/main/java/atlas/window/ExactDistinctDemo.java) uses [1, 2, 1, 2, 3] and K 2. All ranges are positional and nonempty. Each start band is half-open. right itself is an inclusive input index.

## Every settled event

- Right 0, token 1. Wide left 0, narrow left 0. No exact starts. Add 0, total 0.
- Right 1, token 2. Wide left 0, narrow left 1. Exact start 0. Add 1, total 1.
- Right 2, token 1. Wide left 0, narrow left 2. Exact starts 0 and 1. Add 2, total 3.
- Right 3, token 2. Wide left 0, narrow left 3. Exact starts 0, 1 and 2. Add 3, total 6.
- Right 4, token 3. Wide left 3, narrow left 4. Exact start 3. Add 1, total 7.

At right 2, the wide map is {1:2, 2:1}. The narrow map must expire 2 after first expiring the older 1, leaving {1:1}. Starts 0 and 1 qualify. Start 2 gives [1], which has too few types. At right 4, removing the older 1 is insufficient: another 1 remains. Removing 2 still leaves another 2. Removing the last 1 settles the wide left at 3. The narrow map settles at 4.

## Actual Java stdout

```text
right=0 value=1 starts=[0,0) add=0 total=0
right=1 value=2 starts=[0,1) add=1 total=1
right=2 value=1 starts=[0,2) add=2 total=3
right=3 value=2 starts=[0,3) add=3 total=6
right=4 value=3 starts=[3,4) add=1 total=7
twoPass=7
zeroTarget=0
atMost2=12
atMost1=5
```

## Independent checks and interpretation

The independent test enumerates every start at every right and recounts distinct values by pair comparisons. It checks that exactly the starts inside the recorded band qualify, not merely that their number matches. Random tests include negative tokens, duplicates, empty arrays, zero K and both int extremes. Separate tests compare the fused count, two-pass count, baseline and cumulative at-most count.

The at-most-two contributions are 1, 2, 3, 4, 2, totaling 12. At-most-one contributes five singleton windows here, totaling five. Difference seven agrees with the exact-band sum. This example has no adjacent equal values; do not infer that at-most-one always counts only singletons. [5, 5, 5] contributes six ranges.

## Revision

Change the last 3 to 2 and derive the final band before running code. Explain which two maps change on expiry and why their boundaries differ. Return to the [frontier proof](../patterns/exact-distinct-frontiers.md) if the width feels like a memorized formula.

## Visual explanation

![Diagram: Read the exact start band, not only the answer](../diagrams/exact-distinct-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["right 3: value 2"] --> B["Wide start 0"]
 A --> C["Narrow start 3"]
 B --> D["Exact starts 0, 1, 2"]
 C --> D
 D --> E["Add 3, total 6"]
 E --> F["right 4: value 3"]
 F --> G["Wide 3, narrow 4"]
 G --> H["Only start 3; total 7"]
```

</details>
