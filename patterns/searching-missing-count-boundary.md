# Search the first missing-count threshold

[Searching](../06-searching-algorithms/README.md) | [Repository](../README.md)

![Diagram: Search the first missing-count threshold](diagrams/searching-missing-count-boundary.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Strictly increasing positive values"] --> B["At index i
missing is value minus i minus 1"]
 B --> C["Count below k
Boundary is after middle"]
 B --> D["Count at least k
Boundary is at or before middle"]
 C --> E["Half-open interval shrinks"]
 D --> E
 E --> F["low equals high
Return k plus low"]
```

</details>

## Recognition and preconditions

Use this pattern when a sorted, distinct positive subset lets one index reveal how many positive values are absent before it. The question asks for an absent rank, not an exact stored target. Start by deriving the universe and the count. Strictly increasing positive values and constant-time stable indexed reads are essential to this implementation. Duplicates or a shifted origin need a different derivation.

The [main lesson](../06-searching-algorithms/notes/15-find-kth-missing-positive.md) derives missing(i)=a[i]-i-1. Its increment is a[i+1]-a[i]-1>=0, so the threshold missing(i)>=k is monotone even on plateaus. A jump can skip k; search the first count at least k, not an equal count.

## Template implementation and contract

This is the exact compiled query helper. The array ordering is a precondition, not validated inside the loop. It records actual probes only when supplied a list, and returns the insertion boundary alongside the reconstructed value. The complete public API and record definitions are in the main lesson and linked library.

```java
    private static Trace search(int[] values, int k, List<Probe> probes) {
        requireQuery(values, k);
        int low = 0, high = values.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            int value = values[middle];
            long missing = (long) value - middle - 1;
            boolean enough = missing >= k;
            if (probes != null)
                probes.add(new Probe(low, high, middle, value, missing, enough));
            if (enough) high = middle;
            else low = middle + 1;
        }
        return new Trace((long) k + low, low, probes == null ? List.of() : probes);
    }
```

## Invariant, termination and reconstruction

Before each probe, every real index below low has count<k. Every real index at least high has count>=k. The unknown interval is [low, high). The middle is always a real index because low<high<=n. A false predicate removes middle and everything earlier; a true one keeps middle as a possible boundary but removes everything later. Width strictly falls, so termination cannot depend on finding exact equality.

When low=high=b, the neighboring inequalities put a[b-1]<k+b<a[b] whenever those neighbors exist. Thus k+b is absent and has b stored values below it. Its missing rank is exactly k. The [worked trace](../worked-examples/kth-missing-five-probes.md) shows b=4, k=5 and answer 9.

## Costs and alternatives

Query time is O(log(n+1)) and ordinary state is constant. Trace output is logarithmic retained space. A checked snapshot costs linear preparation and storage; claiming logarithmic end-to-end validation would hide work. Gap skipping is a useful O(n) alternative and oracle for huge numeric gaps. Enumerating candidate integers is simpler for tiny test universes but can be slow when the answer is large. A set handles unsorted membership, but does not make this index-count proof valid without sorting and deduplication under a new contract.

## Variants and mistakes

A non-one origin changes the count formula. Multiple missing queries can reuse one prepared snapshot. A dynamic array with updates would need a different maintained rank structure; this lesson does not implement one. Boundary 0 means every selected missing value is before the first stored value. Boundary n means selection reaches the infinite missing tail. Empty generic input returns k directly. See [contract comparison](../comparisons/missing-positive-contracts.md), [practice](../problem-sets/kth-missing-positive.md) and [solution](../solutions/kth-missing-positive-1539.md).
