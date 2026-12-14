# Merge pointers, prove the write cannot destroy a read

[Chapter](../README.md) | [Repository](../../README.md)

The pointer comparison answers which key belongs next. It does not answer where that key can safely be written. I settle both questions before using a merge loop.

## Fresh output

The [standalone template](../notes/12-merge-two-sorted-arrays.md) writes to a new array. No write touches left or right. Even left==right is safe because it is two logical read-only inputs, so every occurrence is emitted twice. This is not an accidental deduplication contract.

The prefix invariant is out [0..k)=stableMerge(left [0..i),right [0..j)) with k=i+j. Compare heads only while both exist. Forward ties take left. The output reference belongs to the caller and is mutable; it is a detached result, not an immutable snapshot object.

## Spare-tail backward merge

Let destination contain m meaningful sorted keys and at least n spare slots. Source has n meaningful sorted keys in a distinct array. Use i=m-1,j=n-1,k=m+n-1. Before each write, destination[k+1..m+n) contains the final largest keys. Remaining left keys are destination [0..i]; remaining right keys are source [0..j]. The next largest key is at one tail.

While j>=0, k-i=j+1>0. A left selection decreases k and i together, leaving the gap unchanged. A right selection decreases k and j, reducing the gap by one. Therefore a write stays strictly to the right of unread destination keys while right input remains. Once j=-1, k=i and the untouched left prefix is already final. If i=-1 first, keep copying source. Equal tails choose right to preserve left-before-right source order.

A gap equation is a proof about indices, not a claim that every selected item came from source. The [operation ledger](../worked-examples/merge-frontier-ledger.md) shows both kinds of step.

## Checked library and all-or-nothing validation

[MergeFrontiers](../src/main/java/atlas/twopointers/MergeFrontiers.java) rejects nulls, negative sizes, sizes beyond arrays, insufficient destination capacity and destination==source. It uses n>destination.length-m after validating m, avoiding m+n overflow in the capacity check. It validates the meaningful prefixes before its first write. Bad data cannot leave a half-merged destination. Caller suffix data after m+n is preserved.

The smallest Java template deliberately trusts sorted input. Production checks and judge promises are different interfaces. The native 88 solution follows its official valid-input contract rather than pretending to be this defensive library.

## Stable identity, not only equal numbers

With L4a,L4b and R4a,R4b, stable forward order is L4a,L4b,R4a,R4b. A backward merge must place R4b,R4a,L4b,L4a in that order of writes. The final left-to-right result is still stable. Primitive equal ints cannot show a stability error, so the library includes immutable Item records and reference-identity tests. Equal-key order within each original array also survives.

## What this does not solve

A destination whose unread ranges overlap both inputs is outside this contract. Two adjacent sorted ranges inside one full array cannot use the same spare-tail proof because no n-slot gap exists. A buffer, rotation-based technique or another verified in-place algorithm is needed. Fresh output permits read-only aliasing; destructive merge rejects aliasing even when a particular empty-prefix shape might happen to be harmless.

Sorted streams with side effects or concurrent mutation also need stronger ownership rules. The Java library does not promise concurrent safety. Comparison callbacks, external iterators and streaming I/O are outside this primitive-array implementation.

## Cost and pattern choice

The merge loop is linear and has constant auxiliary state. Fresh output costs linear returned space. Spare-tail merge uses caller storage, not a magically free output. Checked validation remains linear even when no moves are needed. The correct shifting baseline is O(m+n+mn), not an unsafe overwrite disguised as a baseline.

Use [merge practice](../problem-sets/merge-frontier-practice.md) after proving the destination and tie rules. [The comparison](../comparisons/merge-frontiers-versus-other-pointers.md) explains when smaller-head movement is a final-output argument and when a different proof is needed.


## Diagram

![Diagram: merge-frontier-ownership](../diagrams/merge-frontier-ownership.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph F["Alternative: fresh output"]
 F1["Read two independent heads"] --> F2["Write to detached array<br/>Unread inputs untouched"]
 end
 subgraph B["Alternative: supplied tail space"]
 B1["i=m-1, j=n-1<br/>k=m+n-1"] --> B2["While j remains<br/>k-i=j+1 is positive"]
 B2 --> B3["Write larger tail<br/>Right wins ties"]
 end
 F2 ~~~ B1
```

</details>


## Template implementation

This is the standalone fresh-output contract. The checked library and backward write contract above are separate interfaces.

```java
/** Java 17. Inputs are nonnull, nondecreasing arrays; both are read-only. */
public final class StableMergePointers {
    private StableMergePointers() {}

    public static int[] merge(int[] left, int[] right) {
        int[] out = new int[Math.addExact(left.length, right.length)];
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) out[k++] = left[i++];
            else out[k++] = right[j++];
        }
        while (i < left.length) out[k++] = left[i++];
        while (j < right.length) out[k++] = right[j++];
        return out;
    }
}
```
