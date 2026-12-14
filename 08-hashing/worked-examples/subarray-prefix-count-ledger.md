# Boundary-count ledger

[Hashing](../README.md) | [Repository](../../README.md) | [Main note](../notes/07-subarray-sum-equals-k.md)

![Diagram: subarray prefix count ledger](../diagrams/subarray-prefix-count-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values 2, -2, 2, 0; target 2<br/>Seed prefix zero once"] --> B["Boundary 1: prefix 2; add 1<br/>Boundary 2: prefix 0; add 0"]
 B --> C["Boundary 3: prefix 2<br/>Two earlier zeros; total 3"]
 C --> D["Boundary 4: prefix 2<br/>Two earlier zeros again; total 5"]
```

</details>

Use values [2,-2, 2, 0], target 2. Boundary numbers count how many values have been consumed. A range [l, r) includes l and stops before r. Seed boundary 0 with prefix 0 once.

## State after each query

At boundary 1 the prefix is 2. Needed 0 has frequency 1, from boundary 0. New range [0, 1) contributes 1. Record prefix 2 once. Total 1.

At boundary 2 the prefix is 0. Needed -2 is absent. Add 0. Record another zero, so earlier zero frequency becomes 2. Total 1. The earlier boundary with prefix 2 remains available; it is not removed when the prefix falls.

At boundary 3 the prefix is 2. Needed 0 has frequency 2, from boundaries 0 and 2. New ranges [0, 3) and [2, 3) contribute 2. Record prefix 2 a second time. Total 3.

At boundary 4 the added value is 0, so prefix stays 2. Needed 0 still has frequency 2. New ranges [0, 4) and [2, 4) contribute 2. Record prefix 2 a third time. Final total 5.

## Read the boundaries as values

The ranges contain [2], [2,-2, 2], [2], [2,-2, 2, 0] and [2, 0]. The two singleton [2] values count separately because they occur at different positions. A set of array values is not the requested answer.

At each step, map frequencies sum to the number of recorded boundaries. Before the last query there are four boundaries 0..3. The map is{0:2, 2:2}. After recording boundary 4 it becomes{0:2, 2:3}. No map entry stores the number of arbitrary subarrays with that sum. It stores prefixes from the original beginning only.

## Reproduce an existing compiled demo

Build with `mvn -pl 04-arrays,08-hashing -am clean verify`, then run `java -cp 04-arrays/target/classes atlas.arrays.TargetSubarraysDemo`. The preserved demo uses [1,-1, 0] and prints the following actual output. The first four lines compare rescanning, running sums, prefix pairs and frequencies. Later lines exercise official 560, restricted binary variants and a long sum beyond int.

```text
3
3
3
3
2
4
15
1
```

The [existing demo](../../04-arrays/src/main/java/atlas/arrays/TargetSubarraysDemo.java) and original implementation remain unchanged. This is a second trace for the Hashing row, not a claim that source coverage comes from rerunning a previous row.

## Checks to make before coding

On [0], k=0, draw boundaries 0 and 1. There is one valid pair, not two. On [0, 0], the total is 3, not 2. On [Integer.MAX_VALUE, 1], the sum of the whole range is 2147483648, so cast-before-add or long accumulation matters. On 65536 zeros, the count is 2147516416, exceeding int even though all sums are zero. The generic library returns long; the official-signature helper converts exactly.

Explain the difference between this sequential ledger and independent alternative algorithms. The [comparison](../comparisons/prefix-frequency-index-and-pair-counts.md) and [pattern proof](../patterns/ordered-prefix-frequency-contract.md) use separate diagrams, not arrows implying one alternative must run after another.
