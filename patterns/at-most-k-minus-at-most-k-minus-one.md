# At Most K Minus At Most K-1

[Sliding Window](../10-sliding-window/README.md) | [Repository root](../README.md)

## Recognition and conditions

I use this transformation when the requested answer counts ranges with an integer statistic exactly equal to K. It partitions a fixed universe of candidates into nested cumulative sets. For distinct types, removing a prefix cannot add a type and extending a too-many-types range cannot repair it. Those extra facts justify a moving at-most window. The exact source occurrence is [Atlas 10.10](../10-sliding-window/notes/10-exactly-k-distinct-elements.md).

The subtraction identity is algebraic. It can remain true when a window implementation fails. A signed sum is the main warning: later negative values can repair a discarded over-budget start. Choose a correct cumulative counter before subtracting. A real-valued threshold difference K minus K-1 need not isolate equality.

## Derive the count

AtMost(K) includes ranges with K distinct types and ranges with fewer. AtMost(K-1) is exactly the second group. Subtract its cardinality. For one right endpoint, the corresponding suffixes of starts begin at leftK and leftFewer. Their difference is the half-open band [leftK, leftFewer). Add its width once. Two independent complete scans and fused frontiers implement the same partition.

## Template implementation

This is the unchanged private scan from the [complete tested core](../10-sliding-window/src/main/java/atlas/window/ExactDistinctWindow.java). Its Step and Scan records and add/remove helpers are in that class, fully embedded in the [main source note](../10-sliding-window/notes/10-exactly-k-distinct-elements.md). Public entry points reject null arrays and negative targets. The [standalone ExactDistinct](../10-sliding-window/native/exact-distinct-template/ExactDistinct.java) compiles independently with only package/class changes.

```java
    private static Scan scan(int[] values, int k, int cap) {
        List<Step> steps = new ArrayList<>();
        if (k == 0) {
            for (int right = 0; right < values.length; right++)
                if (steps.size() < cap)
                    steps.add(new Step(right, values[right], right + 1, right + 1, 0, 0));
            return new Scan(0, List.copyOf(steps));
        }
        Map<Integer,Integer> wide = new HashMap<>();
        Map<Integer,Integer> narrow = new HashMap<>();
        int leftK = 0, leftFewer = 0;
        long total = 0;
        for (int right = 0; right < values.length; right++) {
            add(wide, values[right]);
            add(narrow, values[right]);
            while (wide.size() > k) remove(wide, values[leftK++]);
            while (narrow.size() > k - 1) remove(narrow, values[leftFewer++]);
            int contribution = leftFewer - leftK;
            total += contribution;
            if (steps.size() < cap)
                steps.add(new Step(right, values[right], leftK, leftFewer, contribution, total));
        }
        return new Scan(total, List.copyOf(steps));
    }
```

## Invariant and correctness

Each map describes exactly its own current range and stores only positive frequencies. When a start is discarded, it contains too many types. Extension never erases those types, so it remains invalid. Repair therefore stops at the earliest valid start, not just some valid start. The at-most-K-1 suffix of starts is contained in the at-most-K suffix. Removing it leaves exactly K. Every subarray has one right endpoint, so summing band widths counts each one once.

K zero has no nonempty exact ranges. Its trace band is empty at right+1. This special branch avoids inventing a valid negative-support window. A trace cap limits retained events, not the number of input reads.

## Worked example and dry run

For [1, 2, 1, 2, 3], K 2, the wide left boundaries are 0, 0, 0, 0, 3. Narrow boundaries are 0, 1, 2, 3, 4. Differences 0, 1, 2, 3, 1 total seven. At right 3, starts 0 through 2 qualify. Start 3 has one type, so adding the whole window length four would be wrong. The [actual ledger](../10-sliding-window/worked-examples/exact-distinct-ledger.md) includes stdout and complete start enumeration checks.

## Costs, variants and failure conditions

The [baseline](../10-sliding-window/patterns/exact-distinct-baseline.md) costs expected O(n squared). Two cumulative passes and fused frontiers cost expected O(n), assuming suitable hash dispersion. Two maps do not make the asymptotic cost worse. Transient keys per map are bounded mathematically by min(n,K+1). Counts use long. Trace adds an input copy and retained immutable events, as the [contract](../10-sliding-window/patterns/exact-distinct-contract.md) details.

A direct one-map redundant-prefix variant is also correct with its extra invariant; saying exactly K can never use one window would be too strong. The [choice guide](../10-sliding-window/comparisons/exact-distinct-counting-choices.md) compares all four methods. Do not subtract longest lengths or witnesses. A subsequence is not a contiguous window. An unrelated per-query interval order may require another data structure.

## Practice and revision

The [practice route](../10-sliding-window/problem-sets/exact-distinct-practice.md) has verified Medium 1248 and 930, plus Hard 992, increasing hints and separate original solutions. They use odd occurrences, binary weight and distinct support respectively. Explain why at-most-zero is empty for distinct values but can include many binary all-zero ranges. Explain why zero keys must be removed and why both left boundaries are minimal. These practice transfers do not complete later source rows.

## Visual explanation

![Diagram: At Most K Minus At Most K-1](../10-sliding-window/diagrams/at-most-k-minus-at-most-k-minus-one.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Exact integer-valued count"] --> B["Same candidate universe"]
 B --> C["At most K"]
 B --> D["At most K-1"]
 C --> E["Subtract nested set sizes"]
 D --> E
 E --> F["Choose a correct cumulative counter"]
 F --> G["Window only with safe discard proof"]
```

</details>
