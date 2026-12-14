# Set intersection is not a multiset join

[Hashing](../README.md) | [Repository](../../README.md)

## Start from the requested answer

For A=[4,4,4,9] and B=[4,4,7], unique intersection is [4]. Multiset intersection is [4,4], because min(3,2)=2. A positional equality question may have another answer. An index-pair join yields six pairs involving 4. These are separate tasks, even though all involve equal values on both sides.

![Diagram: set and multiset intersection](../diagrams/set-and-multiset-intersection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Inputs<br/>A:4,4,4,9<br/>B:4,4,7"]
 A ~~~ B["Alternative 1: set contract<br/>each common value once<br/>output 4"]
 B ~~~ C["Alternative 2: multiset contract<br/>minimum count per value<br/>output 4,4"]
 C ~~~ D["A pair join is different<br/>six pairs for value 4"]
```

</details>

[Editable source](../diagrams/set-and-multiset-intersection.mmd).

| Contract | State needed | Emission rule | Result count for 4 |
| --- | --- | --- | --- |
| Unique set | membership eligibility | emit on first successful removal | 1 |
| Multiset | remaining frequency | emit then decrement while positive | 2 |
| All matching index pairs | positions or grouped lists | produce each cross-product pair | 6 |

## Correctness and costs

The tested [hash-removal method](../patterns/consume-common-membership.md) deletes eligibility after one match. It cannot return multiplicity because it deliberately forgets counts. A count-map method stores occurrences on one side. Each match consumes one occurrence, so after scanning both sides each value has been emitted exactly the smaller count. A join must preserve enough positions to enumerate its output, which can be quadratic even if membership lookup is fast.

Unique intersection uses expected O(n+m) time and O(min(n, m)) lookup storage with O(k) output under proper dispersion. Multiset intersection has the same expected input-scan bound and distinct-key map storage, but its output may include min(n, m) repeated values. Pair joins require O(n+m+z) work at least when z pairs are returned. Reporting only O(n+m) hides the requested output.

## Mutation and Java collection traps

retainAll mutates the receiver. On a Set it leaves unique shared values. Its Boolean result reports whether a change occurred, not a newly allocated intersection. Copy the receiver if it is not yours to change. A List receiver can retain repeated elements, but retainAll does not pair off counts from its argument. If A is a list with three 4 s and B has one 4, A. retainAll(B) can keep all three. That is membership filtering, not multiset minimum counts.

Arrays.asList on int[] creates one list element containing the whole primitive array. It does not box its integers. Use an explicit int loop as in the tested sources. A HashSet also makes no sorted iteration promise. An ordered answer needs a separate contract and method.

## How I choose

If the statement says unique, membership and an emission guard are enough. If quantities matter, keep counts. If it asks for original indices or all pairings, keep identities as well. Sorted two-pointer matching can implement either unique or multiset results depending on whether it skips whole equal runs or consumes one position from each side.

[349](../solutions/intersection-349.md) explicitly asks for unique values. [2657](../solutions/prefix-common-2657.md) has permutation inputs, so per-side duplicates are impossible. [2306](../solutions/naming-company-2306.md) has unique idea strings and uses suffix intersection sizes to count choices. Read the [main note](../notes/15-find-common-elements.md) before reusing one contract's code for another.
