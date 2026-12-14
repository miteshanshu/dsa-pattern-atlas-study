# HashSet Basics practice route

[HashSet note](../notes/02-hashset-basics.md) | [Hashing chapter](../README.md) | [Repository](../../README.md)

![Diagram: hashset-basics-practice](../diagrams/hashset-basics-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Independent practice contracts"]
 space
 B["705: bounded integer universe<br/>Direct Boolean address"]
 space
 C["128: only distinct run starts<br/>Expected hash lookup cost"]
 space
 D["41: constant auxiliary space<br/>A separate set fails this bound"]
```

</details>

## Easy, Design HashSet

[LeetCode 705](https://leetcode.com/problems/design-hashset/description/) forbids built-in hash-table libraries. Keys are between 0 and 1000000 and there are at most 10000 calls. The required methods add, remove and contains have a direct membership contract; repeating add must not create duplicates and removing an absent value does nothing.

First hint, check the domain before building collision machinery. Next hint, every allowed key can name one Boolean array cell. Final hint, add writes true, remove writes false and contains reads that cell. The constructor initializes the complete universe, so its time and storage are proportional to 1000001, not the number of values actually inserted. Each later valid operation is worst-case constant algorithmic work. The [separate original solution](../solutions/set-design-705.md) explains this tradeoff and supplies the self-contained MyHashSet class. A chained implementation would be another valid design, not a required stage after this one.

## Medium, Longest Consecutive Sequence

[LeetCode 128](https://leetcode.com/problems/longest-consecutive-sequence/) allows an empty input, at most 100000 values and values from -1000000000 through 1000000000. It asks for O(n) time. The sequence is by consecutive value, not a contiguous input segment.

First hint, membership of x-1 tells whether x could begin a run. Next hint, build distinct values and expand only from those starts. Final hint, iterate the set, not every repeated source value, so a duplicated start does not trigger the same long scan many times. Each distinct run member is traversed once from its unique start. Hash operations give an expected linear bound under the usual dispersion assumption, not an unconditional adversarial worst-case promise. The original native implementation additionally guards both signed integer boundaries and preserves the input. The [separate solution](../solutions/set-consecutive-128.md) retains the sorting baseline, run-start proof and exact cost scope. This practice use does not complete the later explicit 128 source row.

## Hard, First Missing Positive

[LeetCode 41](https://leetcode.com/problems/first-missing-positive/) requires O(n) time and O(1) auxiliary space. Length is 1 through 100000 and each value can be any signed int. A set of positive values gives a simple correct-answer baseline, but it uses O(n) extra space and therefore does not satisfy the full requirement.

First hint, the missing answer is in 1 through n+1. Next hint, value v between 1 and n can use array slot v-1 as its presence location. Final hint, swap a usable value into its home only when that home does not already contain it. The duplicate check prevents an infinite loop. Every successful swap fixes a new home position, so the swaps are linear overall. Then the first slot not containing index+1 gives the answer; if all are correct, return n+1. The original native class mutates the input and has a [separate explanation and solution](../solutions/set-missing-41.md). Never describe the set baseline as meeting this problem's space bound.

All three official statements, metadata and Java starters were read for this route. The implementations have independent tests, with no editorial copying, personal solve claim or online acceptance claim. The separate solutions explain their native Java forms and the reason each representation meets or fails the problem contract.
