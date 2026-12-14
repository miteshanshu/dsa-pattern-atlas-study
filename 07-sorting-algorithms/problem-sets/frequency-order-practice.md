# Frequency-order practice

[Main note](../notes/10-sort-by-frequency.md) | [Chapter](../README.md)

![Diagram: Three different output contracts](../diagrams/frequency-order-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Independent native contracts"] ~~~ B["1636 Easy<br/>Increasing frequency<br/>Decreasing value tie"]
 B ~~~ C["451 Medium<br/>Decreasing frequency<br/>Any grouped character tie"]
 C ~~~ D["895 Hard<br/>Dynamic highest frequency<br/>Most recent remaining tie"]
```

</details>

These are verified native statements, not claims of online submissions. Every solution below is an original implementation with separately compilable native code. Passing local cases is not an online judge acceptance claim.

## Easy:1636 Sort Array by Increasing Frequency

[Official statement](https://leetcode.com/problems/sort-array-by-increasing-frequency/) | [Solution](../solutions/frequency-array-1636.md)

Practice HashMap counting, distinct-key sorting and decreasing-value ties. The native array has 1..100 items and keys in-100..100. Those small limits permit direct counting too, but the implementation deliberately uses the mapped HashMap+comparator technique.

Hint 1: count the complete input before comparing two values. Hint 2: lower count comes first. Hint 3: when counts tie, larger value comes first. Expand one sorted distinct key at a time. Sorting values ascending as a second key is wrong for this statement.

## Medium:451 Sort Characters By Frequency

[Official statement](https://leetcode.com/problems/sort-characters-by-frequency/) | [Solution](../solutions/frequency-text-451.md)

Practice reversing frequency direction without assuming the same tie contract. The input has 1..500000 ASCII letters/digits. Any tied-character order is allowed, but all copies of one character must remain together. The implementation chooses ascending character order for deterministic output. It does not claim that choice is required.

Hint 1: a character is a key. Hint 2: sort only distinct keys by descending count. Hint 3: append each key count times, rather than independently choosing each next character. `cacaca` is not a valid grouped output for `cccaaa` even though counts match.

## Hard:895 Maximum Frequency Stack

[Official statement](https://leetcode.com/problems/maximum-frequency-stack/) | [Solution](../solutions/frequency-stack-895.md)

Practice the boundary of static sorting. Counts change after every operation. A tie removes the most recently pushed remaining occurrence. Values are 0..1000000000; at most 20000 push/pop calls occur; native pop is called only on a nonempty structure.

Hint 1: retain count and recency as separate rank fields. Hint 2: push a record containing the count reached by that occurrence and a unique time. Hint 3: a max-priority heap over those immutable records reveals the right occurrence after each pop. Do not make old heap priorities read a changing count map. The [solution](../solutions/frequency-stack-895.md) explains why old lower-level records remain useful and compares frequency stacks.

## What to test

Check all unique values, all equal, ties, negative/extreme library keys, input ownership, empty library arrays, null options, first-appearance grouping, and long native text. For dynamic operations, use repeated pushes, ties after pops, disappearance and reappearance of a key, and fresh construction. Compare outputs by each statement's contract, not by one arbitrary string tie arrangement.
