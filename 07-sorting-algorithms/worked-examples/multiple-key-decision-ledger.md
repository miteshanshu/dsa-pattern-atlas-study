# A ledger of deciding fields

[Main note](../notes/11-sort-by-multiple-conditions.md) | [Chapter](../README.md) | [Root](../../README.md)

## Fix the contract

Rows are A=(2,90,b), B=(1,70,z), C=(1,90,c), D=(1,90,a). Compare group ascending, score descending, label ascending with null last. The letters A..D identify source positions; they are not another sort key.

![Diagram: multiple-key-decision-ledger](../diagrams/multiple-key-decision-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A: group 2, score 90, b<br/>B: group 1, score 70, z"] --> B["B precedes A<br/>Group decides"]
 B --> C["C: group 1, score 90, c<br/>C precedes B: score decides"]
 C --> D["D: group 1, score 90, a<br/>D precedes C: label decides"]
 D --> E["Label policy: D, C, B, A<br/>Input ties: C, D, B, A"]
```

</details>

Compare B with A. Group 1 precedes group 2, so B wins without reading score or label. Compare C with B. Groups tie at 1; score 90 precedes score 70 in descending order, so C wins without reading label. Compare D with C. Group and score tie, so label a precedes c. These decisions explain final order D,C,B,A.

## Insertion states

The ordered prefix begins with A. Insert B before A, giving B,A. Insert C before B, giving C,B,A. Insert D before C, giving D,C,B,A. The prefix is sorted after each insertion and the untouched suffix still contains the remaining original rows. Every shift moves an existing row, and each saved next row is inserted once, so multiplicity is preserved.

Under `INPUT_ORDER`, the last insertion stops when D compares as zero against C. It belongs after C but before B, giving C,D,B,A. Stable sorting and the measured source-index tie key produce that same order.

## A null label does not beat a numeric key

Add E=(1,90,null). It follows D and C inside their score-90 group because null labels go last. It still precedes B=(1,70,z), because score decides before label. The null label policy does not push E to the end of every group or to the end of the whole list.

Add F=(0,`Long.MIN_VALUE`,null). F precedes every group-1 row because its group is smaller. Its extremely low score is irrelevant across different groups. This is a useful check that the comparator really short-circuits.

## Actual traces versus teaching traces

`MultiKeyOrdering.measured` records the source indices of pairs actually compared, the first deciding field, the sign and total comparison count. A particular sorting implementation may compare a pair several times or choose a different sequence from insertion sort. The final order is the contract. The pair schedule is evidence about one execution, not part of the API promise.

The trace retains pair decisions only for n<=32. For n=33 it returns an empty decision list while still counting comparisons. This keeps the returned teaching data bounded rather than silently adding a large trace to a production-size sort. The immutable result lists cannot be edited through the caller.

## Check it yourself

Run `java -cp 07-sorting-algorithms/target/classes atlas.sorting.MultiKeyOrderingDemo` after the Maven build. Read the returned row order, then inspect each decision. Ask which earlier keys tied before the named field was reached. Change only the tie policy and predict which pairs can change order.

Why does E remain before B even though E's label is null? Why must the label comparator be reached only after equal scores? Why does an explicit source index have no effect on rows already separated by label? These questions test the decision hierarchy rather than memory of one output.
