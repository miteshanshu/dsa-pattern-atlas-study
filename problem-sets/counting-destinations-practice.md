# Counting and Destination Practice

![Diagram: counting-destinations-practice](../07-sorting-algorithms/diagrams/counting-destinations-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three independent targets, not one sequential pipeline"] --- B["1051: compare expected heights from frequencies"]
 B --- C["274: cap citations at n and scan suffix counts"]
 C --- D["41: use mutable input slots as positive occupancy"]
 D --- E["Choose by output, range and mutation requirement"]
```

</details>

The diagram is a catalogue of alternatives, not an execution sequence.

These are real free LeetCode problems, checked against their live statements and Java starters. Each solution is original, with an independently compiled native method. Local tests are correctness evidence, not online acceptance or a claim that I personally solved the problems before.

## Easy: Height Checker, 1051

[Original problem](https://leetcode.com/problems/height-checker/) | [Explanation and Java](../solutions/height-mismatch-1051.md)

The input has 1 through 100 heights, each from 1 through 100. Return the number of positions that differ from the nondecreasing ordering. This is not a count of swaps, students to remove, or out-of-order adjacent pairs. Equal heights are interchangeable for the requested result.

Hint 1: sort a copy and compare positions as a clear baseline. Hint 2: the value domain has only 100 possible heights. Hint 3: frequencies can generate the expected heights in ascending order while a separate position walks the unchanged original array. Count unequal positions, not unequal keys in the histogram.

For `[1,1,4,2,1,3]`, expected is `[1,1,1,2,3,4]`, giving three mismatches at 2, 4 and 5. Explain why histogram counts alone are insufficient if the original positional sequence is discarded. Time is O(n + 100), space O(100). The native function leaves input unchanged.

## Medium: H-Index, 274

[Original problem](https://leetcode.com/problems/h-index/) | [Explanation and Java](../solutions/capped-citations-274.md)

There are 1 through 5000 papers, with citations from 0 through 1000. Return the largest h such that at least h papers each have at least h citations. It does not require exactly h qualifying papers or exactly h citations.

Hint 1: test every candidate h by scanning all papers. Hint 2: no h can exceed the number of papers n. Hint 3: cap citations at n, count them, then scan thresholds from n down with a running suffix total. The first feasible h is maximum because larger thresholds were already tested.

For `[3,0,6,1,5]`, cap at 5 to get frequencies `[1,1,0,1,0,2]`. At h=5 there are 2 qualifying papers; at 4 there are still 2; at 3 there are 3. Return 3. A prefix counting low-citation papers does not directly equal the number with at least h citations. Work and auxiliary storage are O(n); input is unchanged.

## Hard: First Missing Positive, 41

[Original problem](https://leetcode.com/problems/first-missing-positive/) | [Explanation and Java](../solutions/positive-occupancy-41.md)

The input length is 1 through 100000, with the entire signed int range allowed. Return the smallest missing positive in O(n) time and O(1) auxiliary space. A full-range counting array is impossible and a length-n boolean array fails the space requirement.

Hint 1: among n inputs, the answer cannot exceed n+1. Hint 2: input slot v-1 can record presence of value v for 1 through n. Hint 3: swap a valid value into its destination until the current value is irrelevant or its destination already holds an equal value. Use a while loop, since a displaced value may also need placement. The duplicate guard prevents infinite swaps.

For `[3,4,-1,1]`, relevant values settle at slots 0, 2 and 3. The first mismatch is slot 1, so answer is 2. The algorithm mutates input and is not a stable sort. If mutation is forbidden, discuss the O(n)-space presence baseline rather than hiding its cost.

## Compare and verify

Start with the [bounded frequency guide](../patterns/bounded-key-frequencies.md) and [exclusive prefix destinations](../patterns/exclusive-prefix-destinations.md). Which problem needs complete output order? None of these three does. Which needs multiplicity? The first two. Which can merge large values into one bucket? H-Index, because every candidate h is at most n. Which uses source slots as presence markers? First Missing Positive, under its mutation and constant-space requirements.

JUnit checks 9841 ternary height arrays, 12000 citation arrays against direct threshold enumeration and 97656 missing-positive arrays against a set oracle. Separate native harnesses pass 12000, 15000 and 15000 seeded cases respectively plus all eight official examples. The full Java 17 build passes 1258 tests in 139 suites twice. Compare answers against independent baselines and separately check input ownership, duplicates, signed extremes and maximum native lengths. No online acceptance is claimed.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
