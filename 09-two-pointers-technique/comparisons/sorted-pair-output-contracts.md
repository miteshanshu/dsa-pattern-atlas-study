# One witness, index multiplicity and value uniqueness

![Diagram: sorted-pair-output-contracts](../diagrams/sorted-pair-output-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Two ones and three fours with target five]
 B[One witness: any matching positions]
 C[Index multiplicity: two times three gives six]
 D[Unique value pair: only one and four]
 E[Disjoint use: at most two pairs]
 A ~~~ B
 B ~~~ C
 C ~~~ D
 D ~~~ E
```

</details>

[Editable source](../diagrams/sorted-pair-output-contracts.mmd).

[Chapter](../README.md) | [Source note](../notes/03-pair-sum-in-sorted-array.md) | [Repository](../../README.md)

The same sorted values can answer different questions. For [1,1,4,4,4], target 5, there are six index pairs, one distinct value pair, two disjoint pairs and several valid witnesses. Those answers are not interchangeable. The first index identifies an occurrence, not a distinct key.

## One witness

An equality permits immediate return once the output contract is satisfied. The checked endpoint method returns (0,4) on this example, while the binary-search witness returns (0,2). Both sums are five and both use two positions. Only the second method promises the smallest first index followed by the smallest second index. The baseline's nested iteration supplies a simple independent model for that promise.

Endpoint search takes O(n) time, including validation. Per-first lower bounds take O(n log n) worst time. Both keep constant workspace and preserve the sorted input. If any witness is enough, prefer the linear method. A stronger tie contract is a reason to choose a different implementation, not a reason to pretend both methods return identical records.

## Count index pairs

The inclusive-minus-strict boundary formula gives six exact-target pairs. Each copy of 1 can choose any of the three copies of 4. A direct run method multiplies 2&#42;3. On [3,3,3,3], target 6, the endpoints lie in the same run, so there are 4&#42;3/2=6 pairs, not 4&#42;4. See the unchanged [Hashing count lesson](../../08-hashing/notes/06-count-pairs-with-given-sum.md) for an alternative run implementation and arrival-frequency proof.

Strict counts are different again. At target five, none of the six 1+4 pairs qualifies. Only the two ones make a below-target pair, giving one. At target six, all six mixed pairs and the one 1+1 pair qualify, giving seven. A count can be quadratic in n even when its computation is linear, so it needs a long accumulator.

## Unique value pairs and disjoint pairs

A unique-value listing records (1,4) once and skips both equal-value runs. That intentionally discards index multiplicity. Its output is value-based, and listing cost depends on the number of unique records. A disjoint-pair problem consumes one occurrence from each side at equality; here it can make only two pairs. Neither output is implemented by countBelow. Naming the method after its actual output is safer than using an ambiguous countPairs name in a general library.

## Choose before running

Ask whether output elements are positions or values, whether repeated occurrences count separately, whether one occurrence can appear in multiple output pairs, whether the inequality is strict and whether a tie order is required. Once these are fixed, the equality branch follows. The [worked ledger](../worked-examples/sorted-pair-boundary-ledger.md) shows how inclusive and strict boundaries differ without generating all pair records. The [practice route](../problem-sets/sorted-pair-practice.md) exercises the differences.
