# Pair-count practice

Keep the meaning of each index separate from the summary key. The three problems reuse multiplicity but change what a match means.

[Lesson](../notes/06-count-pairs-with-given-sum.md) | [Hashing](../README.md) | [Repository](../../README.md)

![Diagram: count pairs practice](../diagrams/count-pairs-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2006: positive absolute gap<br/>Earlier x minus k and x plus k<br/>Indices i less than j"]
 B["454: four separate arrays<br/>Count complementary pair sums<br/>Independent index domains"]
 C["982: compatible AND masks<br/>Count ordered pair-mask multiplicity<br/>Repeated indices allowed"]
 A ~~~ B
 B ~~~ C
```

</details>

## Easy: Count Number of Pairs With Absolute Difference K

[Official 2006](https://leetcode.com/problems/count-number-of-pairs-with-absolute-difference-k/) | [Original solution](../solutions/difference-pairs-2006.md)

The contract is i<j and an absolute difference equal to positive k. Values are 1..100, n<=200 and k is 1..99. Hint 1: keep the earlier-position invariant. Hint 2: a current x can match either x-k or x+k. Hint 3: query both frequencies before recording x. Since k>0, the keys differ. Do not import a zero-gap extension without handling the duplicate lookup.

## Medium: 4Sum II

[Official 454](https://leetcode.com/problems/4sum-ii/) | [Original solution](../solutions/four-sum-count-454.md)

Choose one index from each of four equal-length arrays, n<=200. Values lie between-2^28 and 2^28. Hint 1: the straightforward oracle has four loops. Hint 2: split the expression into two pair sums. Hint 3: count each first-half sum's multiplicity and add that frequency for every complementary second-half pair. Repeated pair sums represent different index choices and must not collapse to one.

## Hard: Triples with Bitwise AND Equal To Zero

[Official 982](https://leetcode.com/problems/triples-with-bitwise-and-equal-to-zero/) | [Original solution](../solutions/and-triples-982.md)

Choose ordered indices i, j, k independently from one array, n<=1000, values below 2^16. Repeated indices are allowed. This is not a sum equation. Hint 1: start with every ordered triple. Hint 2: group the first two choices by their AND result. Hint 3: for each third value, add every group's frequency whose mask has no common one bit with it. A set would lose multiplicity. Query-before-insertion is not the right index rule here because all domains are independent.

## What to verify

The library's i<j count has long-sized tests, unchanged-input checks, exhaustive small arrays and independent BigInteger sums. Easy checks compare all index pairs. Medium checks use four nested loops. Hard checks enumerate ordered triples with an arithmetic per-bit predicate. Three standalone native classes separately pass 50000 checks, and their adapters differ only by package and class names. Two complete clean Java 17 validations pass 1366 tests 163 suites each, no failures/errors/skips. No online submission or acceptance is claimed.

Current official statements, difficulty labels and Java starter methods were read on 26 November 2026. The native signatures use int returns within these bounded contracts; that does not make int safe for an unrestricted pair-count library. Explain each maximum result before choosing its type.

After these, revise the [output-contract comparison](../../comparisons/pair-count-output-contracts.md). Ask what the summary key preserves, how many choices it represents, whether orientation matters and whether the same position can be selected again. Those answers should come before the code.
