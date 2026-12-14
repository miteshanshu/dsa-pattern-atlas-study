# Fenwick Tree, count a strict prefix of suffix ranks

[Arrays](../04-arrays/README.md) | [Count Inversions](../04-arrays/notes/32-count-inversions.md) | [Root](../README.md)

## Central idea and recognition clues

Scan one side of an index relation away. When I process i from right to left, all stored positions already satisfy j > i. The remaining question is how many stored values are smaller than input[i]. A frequency prefix over ordered values answers that question.

This fits static arrays, per-index right-smaller counts, and other scan-ordered frequency comparisons. Equality membership alone is not enough. A HashSet loses repeated positions, while an ordinary HashMap has no logarithmic ordered-prefix query. A balanced tree must maintain subtree frequencies to answer order statistics efficiently; a TreeMap by itself does not provide that aggregate.

## Preconditions and coordinate compression

All update values are known before the scan, so sort a private copy and compact equal values. The sorted unique array defines dense ranks. Comparisons preserve order, not numeric distances: -100 and 100 can be neighboring ranks. Equal values get the same rank. The input supports all int values because there is no value+offset arithmetic and no subtract-to-compare operation.

Compression does not make this a general unbounded streaming API. A new value outside the prepared coordinate universe would need a new rank scheme or another data structure. The offline universe is a load-bearing precondition.

## Why it works

Before iteration i the tree has one occurrence for each original position after i. Querying ranks [0,rank) includes exactly suffix values strictly smaller than input[i]. Add one at rank after the query to make the invariant true for i-1. Induction from the empty suffix proves each answer. Summing per-index answers counts every inversion by its earlier endpoint once.

The zero-based Fenwick cell p stores the frequency sum from p & (p+1) through p. A prefix query adds that disjoint block and clears the trailing one-run to move before it. Repeating reaches -1. Updates jump to p | (p+1), the next containing block. Query clears binary structure; update increases the containing block size, so each uses logarithmic steps. The next<=p guard prevents integer-wrap nontermination at a theoretical extreme index; ordinary allocated arrays stop at their length first.

These exact methods belong in [InversionCounts](../04-arrays/src/main/java/atlas/arrays/InversionCounts.java), with its Objects import and private sortAndCount method from the [merge guide](modified-merge-sort-inversions.md). The complete class is the runnable source. The coordinate sort deliberately uses that merge routine for its worst-case bound.

## Template implementation

```java
    public static long byFenwick(int[] input) {
        int[] smaller = smallerToRight(input);
        long count = 0;
        for (int value : smaller) count += value;
        return count;
    }

    /** Each result[i] counts indices j > i with input[j] < input[i]. */
    public static int[] smallerToRight(int[] input) {
        Objects.requireNonNull(input, "input");
        int[] ranks = input.clone();
        sortAndCount(ranks, new int[ranks.length], 0, ranks.length);
        int distinct = 0;
        for (int value : ranks) {
            if (distinct == 0 || value != ranks[distinct - 1]) {
                ranks[distinct++] = value;
            }
        }
        // Zero-based Fenwick storage needs no length+1 allocation.
        int[] tree = new int[distinct];
        int[] answer = new int[input.length];
        for (int i = input.length - 1; i >= 0; i--) {
            int rank = lowerBound(ranks, distinct, input[i]);
            int total = 0;
            for (int p = rank - 1; p >= 0; p = (p & (p + 1)) - 1) {
                total += tree[p];
            }
            answer[i] = total;
            // Query first: the tree represents exactly the suffix after i.
            for (int p = rank; p < tree.length; ) {
                tree[p]++;
                int next = p | (p + 1);
                if (next <= p) break;
                p = next;
            }
        }
        return answer;
    }

    private static int lowerBound(int[] sorted, int size, int target) {
        int lo = 0;
        int hi = size;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (sorted[mid] < target) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }
```

## Worked example and dry run

Use [3,1,2,1]. Coordinates [1,2,3] have ranks [0,1,2]. Read from the end. Contributions are 0 for the last 1, 1 for 2, 0 for the earlier 1 and 3 for 3. After those four updates the stored frequencies by rank are [2,1,1]. The output is indexed in original order: [3,0,1,0].

The strict prefix matters twice. Both ones are stored at rank 0, but querying below rank 0 is empty. When processing 3, both occurrences count, because they correspond to two different later positions. Deduplicating coordinates must not deduplicate the frequency events.

![Diagram: fenwick-strict-suffix](diagrams/fenwick-strict-suffix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Coordinates 1, 2, 3 map to ranks 0, 1, 2"] --> B["Scan original 3, 1, 2, 1 backwards"]
 B --> C["Last 1: query below rank 0 gives 0<br/>Then record one 1"]
 C --> D["2: query below rank 1 gives 1<br/>Then record one 2"]
 D --> E["Earlier 1: strict prefix empty gives 0<br/>Then record second 1"]
 E --> F["3: lower ranks contain 1, 1, 2<br/>Contribution 3; total 4"]
```

</details>

[Editable source](diagrams/fenwick-strict-suffix.mmd).

## Complexity and storage

Let u be the distinct count. Coordinate sorting costs O(n log(n+1)); compaction costs O(n). Each position uses binary search and two tree traversals in O(log(u+1)). Total worst-case time is O(n log(n+1)). Coordinates, sorting buffer and result are linear in n, and the tree is linear in u. Peak auxiliary storage is O(n), with an O(n) returned result. byFenwick currently retains that result while summing; it is not a constant-output-workspace implementation.

A frequency tree node contains at most n events, and one answer is at most n-1, so int cells and outputs suffice. The sum needs long. Sorting buffer and coordinate allocations can fail under memory pressure. The asymptotic bound does not promise that any particular input size fits a judge.

## Variants, common mistakes and failure conditions

A left-to-right scan can count earlier greater values as seenCount - prefixThroughCurrentRank. That version includes equal ranks in the subtracted prefix to exclude them from greater. Mixing its formula with the right-to-left strict prefix is a common duplicate bug.

Query-before-update documents the suffix boundary clearly. One-based Fenwick updates cannot start at rank zero; zero has low bit zero and would not advance. This implementation is consistently zero-based instead. Counting reverse pairs or value intervals changes the threshold lookup. Arbitrary position updates require more state than one static sweep. The tree here does not maintain dynamic inversions.

## Practice, alternatives and related patterns

[LeetCode right-smaller practice](../problem-sets/inversion-counts-and-right-smaller.md) exposes the per-index output directly. The [merge comparison](../comparisons/merge-count-vs-fenwick.md) explains when sorting halves is simpler. The [worked trace](../worked-examples/inversions-halves-and-ranks.md) separates mathematical frequencies from the tree's block representation.


## Sources

The [Fenwick reference](https://cp-algorithms.com/data_structures/fenwick.html) explains sum-query and update blocks in both indexing conventions. The [Swiss Olympiad explanation](https://soi.ch/wiki/fenwick-trees/) connects prefix counts with a known compressed coordinate universe. This zero-based Java implementation and suffix invariant are independently written. See the source ledger for snippet caveats.
