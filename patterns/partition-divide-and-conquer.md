# Partition-Based Divide and Conquer

![Diagram: 05-partition-divide](../07-sorting-algorithms/diagrams/05-partition-divide.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Partition into less, equal and greater keys"]
 N1["Equal band is finished"]
 N2["Sort the smaller side in a new frame"]
 N3["Loop on the larger side in this frame"]
 N4["Both sides ordered; no final merge"]
 N0 --> N1
 N1 --> N2
 N2 --> N3
 N3 --> N4
```

</details>

Divide and conquer needs more than recursive syntax. I need a way to split work, a proof that the parts are independent, and a way to recover the whole answer. Quick sort spends its linear work making the split. Once both sides are sorted, their value relation already connects them.

## Recognition and preconditions

A pivot divides every occurrence into less, equal or greater. All smaller keys must precede all equal keys, and all equal keys must precede all greater keys in a sorted answer. Therefore the two unfinished sides can be solved independently. A nonempty equal band guarantees both sides shrink. This is not how a sorted-array merge works, since that algorithm assumes its children already sorted before its main linear pass.

## Template implementation

The complete [partition template](four-region-partitioning.md#template-implementation-and-worked-example) contains `sort`, `divide` and every helper. `divide` obtains the equal band, recursively solves only the smaller side and updates lo or hi to handle the larger side in the current frame. It does not rely on Java eliminating a tail call.

```java
private static void divide(int[] a, int lo, int hi) {
        while (hi - lo > 1) {
            Band b = partition(a, lo, hi, lo + (hi - lo) / 2);
            if (b.lessEnd() - lo < hi - b.greaterStart()) {
                divide(a, lo, b.lessEnd()); lo = b.greaterStart();
            } else {
                divide(a, b.greaterStart(), hi); hi = b.lessEnd();
            }
        }
    }
```

This method belongs to the linked complete class. Its partition helper returns the exact half-open band used below, so it is not a standalone fragment with an unspecified boundary.

For `[3,1,3,5,2,3]`, partition leaves `[1,2]`, equal `[3,3,3]`, and `[5]`. Solve `[1,2]`, which becomes `[1]`, equal `[2]`, empty right. Both leaves need no further work. The concatenation of these consecutive array regions is the sorted answer. No array concatenation is performed by the implementation.

## Correctness and termination

Use induction on range length. Length 0 or 1 is sorted. Partition preserves occurrences and establishes strict cross-region order. Induction sorts each shorter side. The equal band is already ordered because all keys match. Joining the regions requires no further comparisons. Termination follows from strict reduction; partition itself terminates because its unknown region shrinks every iteration.

## Derive time and stack separately

With balanced distinct-key splits, T(n)=2 T(n/2)+Theta(n), giving Theta(n log n). Repeated extreme splits give T(n)=T(n-1)+Theta(n), giving Theta(n squared). Random active pivots give expected O(n log n), not a worst-case replacement for the latter recurrence. An all-equal input stops after one Theta(n) partition.

For nested calls, the chosen smaller side has fewer than half the previous values once the equal band is excluded. After d levels it has at most n/2^d values. That bounds simultaneous nontrivial frames by O(log n). The larger-side loop can still repeat n-1 times in one frame and scan quadratic total values. Stack safety and time safety are separate properties.

## Where it fails or changes

Do not recur into `[lo,lt]` with inclusive bounds when the partition returned half-open bands. Including equal values repeatedly can prevent reduction. Do not claim O(log n) stack for code that recursively invokes both children, even if it calls the smaller one first. A trace that copies complete arrays is extra output storage, not the ordinary algorithm's auxiliary bound.

[Merge sort](../07-sorting-algorithms/notes/04-merge-sort.md) offers stable O(n log n) work with a linear buffer. [Insertion sort](../07-sorting-algorithms/notes/03-insertion-sort.md) can fit tiny or almost sorted inputs. Quickselect follows just one side and remains a separate source row. [315](../solutions/smaller-right-stable-partition-315.md) uses stable value partitioning and an additional counting proof, not the unstable ordinary-sort template.

## Practice and revision

First predict the equal band in the [ledger](../worked-examples/quick-partition-ledger.md). Then explain why neither side needs a final merge. In [practice](../problem-sets/quick-partition-practice.md), identify which problems stop after one partition and which need independent child work. Check the descending-first-pivot test for a concrete quadratic-work/one-frame witness.

Sources [Princeton](https://algs4.cs.princeton.edu/23quicksort/) and [Open Data Structures](https://opendatastructures.org/ods-java/11_1_Comparison_Based_Sorti.html). The explicit smaller-side frame bound is derived here for the implementation actually shipped.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
