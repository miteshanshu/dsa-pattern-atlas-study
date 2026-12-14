# Longest Consecutive Sequence

[Hashing](../README.md) | [Repository](../../README.md) | Coverage

![Diagram: Longest Consecutive Sequence](../diagrams/10-longest-consecutive-sequence.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Distinct values: 1, 2, 3, 4, 100, 200"] --> B["Starts: 1, 100, 200<br/>Their predecessors are absent"]
 B --> C["From 1: extend to 2, 3, 4<br/>One run of length 4"]
 C --> D["From 100 and 200: stop<br/>Two singleton runs"]
 D --> E["Interior values never restart<br/>Longest length is 4"]
```

</details>

The values must be consecutive. Their positions do not have to be. In `[100,4,200,1,3,2]`, the values 1,2,3,4 form a run of length four even though the input is unsorted. A duplicate does not add another value to that run. This is source row 08.10 on PDF page 6, mapped to HashSet + Sequence Start Detection.

I first decide what information the answer needs. Input positions and arrival order do not matter here. Frequencies do not matter either. That makes a set a useful representation. If the question instead asks for a contiguous subarray, an increasing subsequence in input order, or the number of occurrences of two neighboring values, this representation discards information the answer needs.

Read [HashSet basics](02-hashset-basics.md) and [HashMap basics](01-hashmap-basics.md) first. The earlier [128 solution](../solutions/set-consecutive-128.md) is reused unchanged. Its appearance as practice did not complete this later source row. This note develops the recognition, alternatives and proof separately.

## Begin with repeated searching

A direct approach chooses every source value as a potential start, repeatedly searches the input for its successor, and keeps the largest length. Search uses a linear scan. With n distinct consecutive values, trying every start performs a quadratic number of successor searches, each costing up to linear time. The bound can therefore be cubic. It needs only constant working state if no sequence is materialized, but this is not a practical general solution.

Replacing each search with expected constant-time membership is an improvement, but it does not fix repeated expansion. Starting from every value of a run of length d still walks roughly d+(d-1)+...+1 values. That is quadratic even when every lookup is cheap. The second optimization must remove repeated starts, not merely speed up their lookups.

## A sorted copy gives a useful baseline

Clone the array, sort the clone, then compare distinct neighbors. Equal neighbors are skipped without resetting the current length. A difference of one extends the run. A larger gap starts a new run of length one. Empty input returns zero.

For `[3,1,2,2,8]`, the sorted copy is `[1,2,2,3,8]`. Length changes through 1,2,2,3,1, while the best remains three after the gap. The second 2 neither helps nor hurts. The caller's array is unchanged because sorting acts on a clone.

The implementation compares the difference in long. Subtracting two ints before widening can already overflow. The sorting baseline takes O(n log n) time and O(n) auxiliary space for the copy, including enough room to absorb the sort's smaller working storage. An in-place alternative changes the mutation contract and is not the method implemented here.

## Find the one start that owns each run

Build a set of the distinct values. A value x starts a run exactly when x-1 is absent. If the predecessor exists, skip expansion. Otherwise keep moving a cursor upward while its successor is present. Track the longest measured run.

For the running example, the distinct starts are 1,100,200. Starting at 1 visits 2,3,4 and stops before 5. Starting at 100 stops before 101. Starting at 200 stops before 201. Values 2,3,4 cannot start another scan because each has a predecessor.

HashSet iteration order is unspecified. A trace can use a chosen order for explanation, but correctness cannot depend on that order. Each complete run contributes one fixed length, and taking the maximum is independent of visitation order.

## Why one expansion per run is enough

Partition the distinct values into maximal consecutive components. Every component has one smallest value. That value passes the missing-predecessor test, and every other member fails it. Starting at the minimum advances through every value in its component until the first missing successor. It cannot stop early because consecutive interior successors are present. It cannot leave the component because the first value beyond its end is absent.

Every component is therefore measured once and completely. The maximum of those lengths is the requested answer. During an expansion, the cursor is present and the current length equals the number of visited component members. Incrementing after a successful successor lookup preserves that invariant. Termination follows because the finite set cannot contain arbitrarily many larger ints, and the explicit MAX guard prevents wraparound.

Let d be the number of distinct values and r the number of runs. There are exactly d-r successful cursor extensions across every expansion combined. Each run of length k contributes k-1. This is an aggregate proof, not a claim that one while loop is constant time. The instrumented Measurement record exposes this equality so tests can check it independently of elapsed time.

## Duplicates can break an otherwise convincing proof

Iterate the set, not the original array. Consider m copies of zero followed by 1 through m. Zero is a valid start every time it appears in an array loop. Expanding from each copy traverses the same length-m run repeatedly, producing quadratic work even though the predecessor check is present.

A set outer loop sees zero once. In the compiled stress test, 100000 extra copies of zero coexist with one 100000-value run. There is still one start and exactly 99999 successful extensions. Removing duplicates is part of the complexity argument, not just an input cleanup step.

## Runnable Java 17

The compiled class contains the sorted-copy baseline and the start-only implementation. Both reject null, return zero for empty input and preserve the caller's array. The library supports all signed int values, which is broader than the current LeetCode 128 input-value constraint.

```java
package atlas.hashing;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/** Consecutive values, regardless of their positions in the source array. */
public final class ConsecutiveRuns {
    private ConsecutiveRuns() {}
    public record Measurement(int longest, int distinct, int starts, long successfulExtensions) {}

    public static int bySortingCopy(int[] input) {
        Objects.requireNonNull(input, "input");
        if (input.length == 0) return 0;
        int[] sorted = input.clone();
        Arrays.sort(sorted);
        int best = 1, length = 1;
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i] == sorted[i - 1]) continue;
            length = (long) sorted[i] - sorted[i - 1] == 1 ? length + 1 : 1;
            best = Math.max(best, length);
        }
        return best;
    }

    public static int bySequenceStarts(int[] input) {
        return measure(input).longest();
    }

    public static Measurement measure(int[] input) {
        Objects.requireNonNull(input, "input");
        Set<Integer> values = new HashSet<>();
        for (int value : input) values.add(value);
        int best = 0, starts = 0;
        long extensions = 0;
        for (int value : values) {
            if (value != Integer.MIN_VALUE && values.contains(value - 1)) continue;
            starts++;
            int cursor = value, length = 1;
            while (cursor != Integer.MAX_VALUE && values.contains(cursor + 1)) {
                cursor++;
                length++;
                extensions++;
            }
            best = Math.max(best, length);
        }
        return new Measurement(best, values.size(), starts, extensions);
    }
}
```

Run `mvn -pl 08-hashing -am clean verify` from the repository root, then `java -cp 08-hashing/target/classes atlas.hashing.ConsecutiveRunsDemo`. The demo reports lengths and exact extension counts without claiming a particular hash iteration order.

The compiled demo prints:

```text
[100, 4, 200, 1, 3, 2] -> Measurement[longest=4, distinct=6, starts=3, successfulExtensions=3]
sorted-copy length: 4
[1, 0, 1, 2] -> Measurement[longest=3, distinct=3, starts=1, successfulExtensions=2]
sorted-copy length: 3
[] -> Measurement[longest=0, distinct=0, starts=0, successfulExtensions=0]
sorted-copy length: 0
[2147483647, -2147483648] -> Measurement[longest=1, distinct=2, starts=2, successfulExtensions=0]
sorted-copy length: 1
```

## Guard the mathematical integer line

Integer.MIN_VALUE has no smaller representable int. Treat it as a possible start without calculating value-1. Integer.MAX_VALUE has no larger representable int. Stop expansion there without calculating cursor+1.

Without these guards, `[Integer.MIN_VALUE,Integer.MAX_VALUE]` can be joined through signed wraparound even though the two mathematical values are far apart. A long difference in the sorting baseline and guarded int increments in the set implementation preserve the same integer-line meaning.

The run length fits int because the input itself has an int-indexed array length. Successful extension accounting uses long for a clear operation-counter contract, but the answer cannot exceed the number of source elements. Allocation can still fail for inputs too large for available memory.

## State the hash-table assumptions

Set construction performs n insertions. Start detection performs at most d predecessor lookups. Expansion performs d-r successful successor lookups and at most one failed or guarded termination per run. Under bounded Integer hash/equality cost and properly dispersed hashes, the total expected hash-table work is O(n), with growth amortized across insertions. This is not an unconditional adversarial worst-case linear guarantee.

Java 17 documents HashSet iteration as proportional to size plus backing capacity C. A more explicit traversal term is O(d+C). This implementation constructs a fresh default set and does not request a huge initial capacity or retain a formerly huge, mostly emptied table. Under its ordinary geometrically grown table model, C is proportional to the live distinct population plus a fixed minimum, so the usual expected O(n) description fits. Reusing an arbitrarily oversized set would require retaining C in the bound.

Auxiliary storage is O(d+C) for the membership structure, conventionally O(d+1) here. Boxing and bucket storage have real overhead. The Measurement record itself uses constant space. No sequence output list is allocated. Sorting can be easier to reason about for modest inputs, but it does not satisfy an explicit linear-time requirement.

## Recognize where the pattern stops applying

The clues are an unsorted batch, consecutive integer values, ignored positions, and a longest distinct run. The missing-predecessor condition creates disjoint work units. It is not a sliding-window condition because no input-position window defines a value component.

For Longest Harmonious Subsequence 594, duplicates do count and the maximum minus minimum must be exactly one. A frequency map adds the counts of two present neighboring values. A singleton value group is not harmonious by itself. For Data Stream as Disjoint Intervals 352, the output changes after insertions and must contain sorted intervals. Rebuilding all batch runs after every insertion misses the intended incremental structure. An ordered interval map preserves only disjoint maximal components and merges neighboring intervals locally.

The [practice route](../problem-sets/consecutive-sequence-practice.md) separates those objectives. The [comparison](../comparisons/consecutive-values-counts-and-streams.md) compares sorting, batch membership, count maps and online intervals. The dedicated [start-detection pattern](../patterns/sequence-start-detection.md) develops the ownership argument and failure conditions. The [worked ledger](../worked-examples/consecutive-start-ledger.md) traces actual values, boundaries and extension counts.

## Edge cases and revision

Empty input has no run. One distinct value has length one regardless of duplicates. Negative values work exactly like positive values. Sorted and reverse-sorted arrays have the same answer. A gap splits components. Adjacent extreme values form valid short runs, but opposite int extremes do not connect. Null is rejected. Neither method mutates the input.

Do not extend from every interior value, iterate duplicate starts, infer set order from a sample, or claim each whole inner loop is constant. Do not count occurrences when the answer counts distinct values. Do not sort the original array while promising it stays unchanged.

## Interview questions with answers

**Why does the predecessor test prove correctness?** Every finite consecutive component has exactly one minimum. Only that member starts expansion.

**Why does a nested loop stay linear in aggregate?** A successful extension belongs to exactly one component scan. The total is d-r, not d extensions for every outer iteration.

**Does the same proof hold for an array outer loop?** Not with repeated starts. The same component can be expanded once per duplicate of its minimum.

**Can a set answer a longest increasing subsequence question?** No. It discards the position order that the subsequence must preserve.

**Why mention capacity?** HashSet iteration scans allocated buckets as well as live elements. A general preexisting oversized set changes that cost.

**What changes online?** The maintained state must merge neighboring components as values arrive. The batch scan is not automatically an incremental algorithm.

Related: [HashSet contract](02-hashset-basics.md), [earlier 128 explanation](../solutions/set-consecutive-128.md), [parent chapter](../README.md). Practice use does not complete later interval or subsequence source rows.

## Source checks and disagreements

The current official problem contracts and Java 17 API sections below were checked on 26 November 2026. The explanations and code here are original. Independent sources help locate failure cases, not supply a copied proof.

LeetCode, Longest Consecutive Sequence 128, Medium, free. https://leetcode.com/problems/longest-consecutive-sequence/ Current original statement and Java starter read from official GraphQL on 26 November. Empty permitted, length at most 100000, values between -10^9 and 10^9. High confidence. Core batch contract and all three official examples.

LeetCode, Longest Harmonious Subsequence 594, Easy, free. https://leetcode.com/problems/longest-harmonious-subsequence/ Current statement and Java starter read. Exactly one max-minus-min difference; multiplicity matters; length 1 through 20000. High confidence. Counterpoint practice, not an equivalent longest distinct-run question.

LeetCode, Data Stream as Disjoint Intervals 352, Hard, free. https://leetcode.com/problems/data-stream-as-disjoint-intervals/ Current stateful SummaryRanges starter, example and full constraints read. Values 0 through 10000, at most 30000 calls total, at most 100 getIntervals calls. High confidence. Online merging practice with output sorted by start.

Oracle Java SE 17, HashSet API. https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/HashSet.html Conditional constant basic operation performance, unspecified iteration order, size-plus-capacity iteration and default capacity/load factor. High confidence. Do not erase capacity from a general existing-set traversal.

Oracle Java SE 17, TreeMap API. https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/TreeMap.html Guaranteed logarithmic basic get/put/remove; floorEntry and ceilingEntry definitions inspected. High confidence. Ordered interval implementation, not the batch hash-set proof. Output copying remains linear in number of intervals.

Naveed Tawargeri, datastructures.in, Longest Consecutive Sequence in O(n) With a HashSet, posted 21 October 2026, updated 18 November 2026. https://www.datastructures.in/hashing/longest-consecutive-sequence Read full tutorial. Useful discussion of distinct starts, duplicate outer-loop risk and int boundaries. Medium confidence overall: source code for sorted baseline lacks a full-int overflow guard, and broad claims about in-place sort auxiliary storage or impossibility of other constant-space approaches are not adopted. Original code and proof developed independently.

Ravi, Java9R, Longest Consecutive Sequence, last updated 17 October 2026. https://java9r.in/roadmap/dsa/longest-consecutive-sequence/ Read tutorial and implementation. Low confidence for linear proof: its source-array outer loop repeats a run for duplicated starts despite claiming each run expands once. Its unguarded int operations also do not support the wider signed-int domain. Keep as a documented disagreement, not an implementation template. Unrelated Java-version claims on its page not used.

Stack Overflow, question 67649664, asked 22 May 2021. https://stackoverflow.com/questions/67649664/why-least-consecutive-subsequence-algorithm-have-on-running-time-complexity Read question and both answers. Low confidence in first answer: constant-time body operations do not make the entire while loop constant-time. Second answer gives the component charging intuition but does not repair duplicated starts in the posted source-array loop. Used to identify an explanation trap, not as proof.
