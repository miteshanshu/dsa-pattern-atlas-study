# Choose the state that matches the counting proof

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Same answer, different state

The [per-start baseline](../patterns/exact-distinct-baseline.md) rebuilds frequencies for every start. Two cumulative scans use one at-most map at a time. [Fused frontiers](../patterns/exact-distinct-frontiers.md) use two maps simultaneously and expose each exact band. A direct redundant-prefix scan uses one map plus a count of removable leading copies. The three optimized forms take expected O(n) time. A single right loop is not an asymptotic improvement over two loops.

| Choice | Main invariant | Useful reason to choose it |
| --- | --- | --- |
| Baseline | One fixed start and increasing end | Small-input oracle and first derivation |
| Two passes | Earliest valid at-most start | Simplest set-partition implementation |
| Two frontiers | Two earliest starts for nested thresholds | Exact per-right bands and traces |
| Redundant prefix | Minimal exact window plus removable prefix starts | Direct one-map exact counting |

## The direct alternative is possible

It is too strong to say exactly K cannot be counted directly with one window. What fails is blindly adding the entire exact window length. The [992 solution](../solutions/redundant-prefix-992.md) tracks how many duplicate leading positions can be removed without losing a type. It adds redundant+1 when K types are present. This extra state describes the band; it does not rely on exactly validity being hereditary.

## Where transfer fails

The count partition for an integer statistic does not prove that an at-most sliding window works. Signed sums give a small counterexample. For [2, -2] and at-most-sum zero, a positive-sum repair discards the first 2 at right 0. At right 1, [2, -2] is valid again, but the discarded start cannot be recovered. Earlier invalid starts can become valid on extension. Distinct count does not have that behavior.

For [1, 2, 1] and K 2, subtracting longest at-most-one length from longest at-most-two length gives two rather than the correct exact longest length three. Counts are set cardinalities. Maxima and witnesses do not obey the same subtraction law.

## Recognition and alternatives

Use exact-distinct subtraction when ranges are contiguous, equality is defined and the requested output is a count. For exactly K odd elements, odd count is a nonnegative additive statistic. For a binary sum, nonnegative entries justify shrinking. For arbitrary signed sums, prefix-frequency counting is a different proof and data structure. For arbitrary interval queries, one forward right traversal may not describe the query order. For subsequences, a window does not represent the candidate.

## Revision and practice

Explain which invariant survives zero-valued binary entries and which fails for negative entries. Why can a direct exact counter work without making exactly validity hereditary? Attempt the [practice set](../problem-sets/exact-distinct-practice.md), then compare its three original implementations.

## Visual explanation

![Diagram: Choose the state that matches the counting proof](../diagrams/exact-distinct-counting-choices.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Requested output?"] --> B["Count of exact integer statistic"]
 A --> C["Longest or witness"]
 B --> D["Nested cumulative counts"]
 D --> E{"At-most window has safe discard proof?"}
 E -->|yes| F["Two passes or two frontiers"]
 E -->|no| G["Find another cumulative counter"]
 C --> H["Do not subtract lengths or witnesses"]
```

</details>
