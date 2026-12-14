# Consecutive starts and extension accounting

[Hashing](../README.md) | [Main note](../notes/10-longest-consecutive-sequence.md) | [Repository](../../README.md)

![Diagram: Consecutive starts and extension accounting](../diagrams/consecutive-start-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values: 8, 3, 1, 2, 2, 9, 20<br/>Six distinct values"] --> B["Start 8: visit 8, 9<br/>One successful extension"]
 B --> C["Start 1: visit 1, 2, 3<br/>Two successful extensions"]
 C --> D["Start 20: singleton<br/>Zero successful extensions"]
 D --> E["Three runs, three extensions<br/>d minus r = 6 minus 3"]
```

</details>

Take `[8,3,1,2,2,9,20]`. There are seven source elements but six distinct values: 1,2,3,8,9,20. The components are `[1,3]`, `[8,9]` and `[20,20]`. The answer is three. The repeated 2 adds neither a value nor an extension.

## A chosen order, not a HashSet promise

For the ledger I visit 8,3,1,2,9,20. A Java HashSet may visit another order. Each row's predecessor decision and each component's length are independent of that order.

| Value | Decision | Measured length |
| --- | --- | --- |
| 8 | 7 absent, start | 2 |
| 3 | 2 present, skip | n/a |
| 1 | 0 absent, start | 3 |
| 2 | 1 present, skip | n/a |
| 9 | 8 present, skip | n/a |
| 20 | 19 absent, start | 1 |

The first expansion begins at 8 with cursor 8,length 1. Successor 9 exists, so cursor becomes 9 and length becomes 2. Successor 10 is absent, so this component ends and best becomes 2. This costs one successful extension, not two.

The next expansion begins at 1. It advances to 2, then 3. Successor 4 is absent. Length is 3, best becomes 3, and two more successful extensions have occurred. The singleton 20 adds one start but no successful extension. Final accounting is d=6,r=3,extensions=3. The equality d-r=3 holds exactly.

## Sorting reaches the same answer differently

A copied sorted input is `[1,2,2,3,8,9,20]`. Start with length 1 and best 1. Reading 2 extends to 2. Reading the duplicate 2 changes nothing. Reading 3 extends to 3. Reading 8 resets length to 1 but leaves best 3. Reading 9 extends to 2. Reading 20 resets length to 1. The final answer remains 3.

This trace never searches for a missing predecessor in a hash table. It uses the adjacency of distinct sorted values. It is a separate algorithm with its own O(n log n) sorting cost and O(n) copy, not an extra stage of the expected-linear set method.

## A small duplicate-start failure

Use `[0,0,0,1,2,3]`. An incorrect array outer loop sees a missing predecessor for all three zeros. Each zero expands through 1,2,3, making nine successful extensions. The distinct-set outer loop expands that component once and makes three successful extensions. Increasing both the duplicate count and run length makes the broken version quadratic.

By contrast, trying every distinct value without the predecessor filter repeats suffixes: from 0 it walks 1,2,3; from 1 it walks 2,3; from 2 it walks 3. A set removes duplicate occurrences, while the predecessor test removes repeated interior starts. Both details have a separate role.

## Boundary ledger

For `[Integer.MIN_VALUE,Integer.MIN_VALUE+1,Integer.MAX_VALUE]`, MIN_VALUE starts without subtraction. It advances once to MIN_VALUE+1. MIN_VALUE+2 is missing, so that run has length 2. MAX_VALUE starts its singleton and terminates without addition. The maximum is 2.

For `[Integer.MIN_VALUE,Integer.MAX_VALUE]`, there are two singletons and answer 1. Calculating MIN_VALUE-1 would produce MAX_VALUE in int arithmetic, and MAX_VALUE+1 would produce MIN_VALUE. Those wrapped results are not mathematical neighbors. The compiled guards prevent both false edges.

## Reproduce the counters

Run the [demo](../src/main/java/atlas/hashing/ConsecutiveRunsDemo.java) after the main note's Maven command. `ConsecutiveRuns.measure` returns longest, distinct, starts and successfulExtensions. It does not count table probes, collisions, resizes or failed successor tests. Do not interpret the diagnostic as wall-clock performance or as all work performed.

The [JUnit tests](../src/test/java/atlas/hashing/ConsecutiveRunsTest.java) check the exact d-r equation over 15000 seeded inputs, compare against a sorted-copy baseline and preserve the source array. Independent native 128 execution uses a TreeSet<Long> neighbor scan. The [comparison](../comparisons/consecutive-values-counts-and-streams.md) explains why count-sensitive and online practice use different state.
