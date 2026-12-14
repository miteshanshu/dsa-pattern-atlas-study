# Find Duplicates

I first ask what the answer should contain. "A duplicate exists", "the first repeated arrival", "every repeated value once", and "how many copies each repeated value has" are different requests. A set can answer the first one. A frequency map retains enough information for the last one. Neither collection chooses the output order for me.

[Hashing chapter](../README.md) | [Repository](../../README.md) | [Practice](../problem-sets/find-duplicates-practice.md)

This is source row 08.04, with HashSet and Frequency Map in the original order. Read [set membership](02-hashset-basics.md), [map lookup](01-hashmap-basics.md) and [frequency counting](03-frequency-counting.md) first. The two detailed patterns here are [seen and reported sets](../patterns/duplicate-seen-and-reported.md) and [frequency transitions](../patterns/duplicate-frequency-transitions.md).

## Choose the duplicate contract

Use [8, 3, 3, 8, 3,-1,-1]. The earliest repeated arrival is 3 at index 2, matching index 1. The values that repeat, in second-arrival order, are [3, 8,-1]. A report in first-arrival order is [8, 3,-1]. Final counts are 8:2, 3:3,-1:2. These are all valid reports, but they answer different contracts.

"First duplicate" is ambiguous. The smallest repeated value here is-1. The repeated value whose first occurrence is earliest is 8. The value whose second occurrence is earliest is 3. I must settle this before implementing the method. The library names its contract explicitly: firstByMap and firstByScan return the earliest repeated arrival, paired with that value's earliest previous index.

The general library accepts any int values, rejects a null array, handles an empty array and never changes the input. Optional.empty means no repeated arrival. Result lists are detached and unmodifiable. There is no shared state between calls.

## Start with earlier positions

For right=0, 1,..., compare values [right] with positions 0 through right-1. The first equality proves a duplicate. Iterate right first so the returned repeat has the earliest repeated arrival. Iterate left from zero so its first index is earliest too.

This scans at most n*(n-1)/2 pairs. With no duplicate, every pair must be checked, giving O(n^2) time. An immediate repeat takes constant time. The method needs O(1) auxiliary storage and does not sort or mutate anything. It is a useful independent check for a faster method because it does not use hashing.

Comparing each pair and printing on every match is a different operation. For [5, 5, 5], there are three equal index pairs, two extra arrivals and one distinct repeated value. A correct duplicate report must not mix those counts.

## HashSet: remember what has appeared

Before processing position i, let seen contain exactly the distinct values at positions below i. If seen.add(values [i]) returns true, this value has not appeared earlier. If it returns false, an equal value was already present, so a duplicate exists. The check and insertion happen in one call.

For a yes/no request I return immediately on the first false result. This is safe because one witness settles existence. If the caller asks for all repeated values, an early return would lose later duplicates.

To report every repeated value once, keep a second set called reported and an answer list. When seen.add fails, add to reported. Only append to the list if that second insertion succeeds. The third and fourth copy fail both insertions, so they do not create another output entry.

The list records second-arrival order. Iterating a HashSet afterward does not reproduce that order. HashSet does not promise insertion order or sorted order.

![Diagram: A seen hit becomes output only once](../diagrams/04-find-duplicates.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read 8 then 3<br/>Seen 8,3; report empty"] --> B["Read 3 again<br/>Seen hit; report 3"]
 B --> C["Read 8 again<br/>Seen hit; report 3,8"]
 C --> D["Read 3 third time<br/>Already reported; no append"]
 D --> E["Read -1 twice<br/>Report 3,8,-1"]
```

</details>

## Frequency Map: remember how many

Let counts [x] be the number of occurrences of x in the processed prefix. A missing key means zero. Each arrival changes exactly one count by one. Appending only when the new count equals 2 reports each repeated value once, in the same second-arrival order as the two-set method.

Appending whenever count>1 is wrong for a distinct-values report. On [3, 3, 3], that appends 3 twice. Using count==2 recognises the transition from not repeated to repeated, rather than every later state.

If the final counts are required, finish the entire scan. The library uses LinkedHashMap for repeatedCounts, then filters entries whose count exceeds one. LinkedHashMap keeps first-insertion order, and increasing an existing count does not insert the key again. This deliberately produces first-arrival order, unlike the transition-based output. The difference is visible on [8, 3, 3, 8].

For one Java int [] scan, an int count cannot exceed the array length, which is itself int-bounded. This does not justify int counters in an unbounded event stream. A streaming counter needs a separately specified count range and overflow policy.

## Java implementation

The complete implementation is in [FindDuplicates.java](../src/main/java/atlas/hashing/FindDuplicates.java). This is the exact set-reporting method from that class.

```java
    public static List<Integer> distinctRepeatedBySets(int[] values) {
        Objects.requireNonNull(values, "values");
        Set<Integer> seen = new HashSet<>();
        Set<Integer> reported = new HashSet<>();
        List<Integer> answer = new ArrayList<>();
        for (int value : values) {
            if (!seen.add(value) && reported.add(value)) answer.add(value);
        }
        return List.copyOf(answer);
    }
```

Run [FindDuplicatesDemo](../src/main/java/atlas/hashing/FindDuplicatesDemo.java) after compiling the module. It prints the first repeated arrival, existence, second-arrival list and first-arrival count list for the same input. [Tests](../src/test/java/atlas/hashing/FindDuplicatesTest.java) compare the methods with independent earlier-position and full-count scans on 5000 seeded inputs.

## Dry run without hiding order

Start with empty seen, reported and answer. Read 8: seen accepts it. Read 3: seen accepts it. Read 3 again: seen rejects it, reported accepts it, answer becomes [3]. Read 8 again: seen rejects it, reported accepts it, answer becomes [3, 8]. Read 3 again: both sets reject it, so answer stays [3, 8]. Read-1: seen accepts it. Read-1 again: the answer becomes [3, 8,-1].

The frequency path reaches counts 8:2, 3:3,-1:2. It emits 3 when its count becomes 2, 8 when its count becomes 2 and -1 when its count becomes 2. Its final LinkedHashMap report instead visits 8 before 3 because 8 was inserted first. See the [state ledger](../worked-examples/duplicate-output-ledger.md) for each contract side by side.

## Why the fast methods work

The seen invariant holds initially because both the prefix and set are empty. A successful insertion adds precisely the new prefix value. A failed insertion means an equal earlier value exists. Nothing else changes the set, so the invariant survives each step.

The reported invariant is that a value is present exactly when its second arrival has already been processed. The second arrival inserts it once. Further arrivals cannot insert it again. Therefore the answer contains every repeated value exactly once and in the order those second arrivals occur.

The count invariant also starts with zero everywhere. Incrementing the arriving key preserves exact prefix multiplicities. A count reaches 2 once and only once in an insertion-only scan. Filtering final counts above 1 is therefore equivalent to reporting repeated values, but the chosen map iteration order controls the final report order.

## Complexity and tradeoffs

Under well-dispersed hashing, the set and map scans take expected O(n) time. They are not a worst-case constant-time lookup guarantee. A resize can make one operation expensive, and collisions can slow lookups. Integer equality still decides whether two keys are the same. Sharing a bucket does not make unequal keys duplicates.

Let d be the distinct value count and r the number of distinct repeated values. Existence uses O(d) auxiliary set space in the worst case, although an early repeat can stop much sooner. Two-set reporting retains O(d+r) state plus O(r) output. Since r<=d, this is O(d) auxiliary space overall. Frequency reporting retains O(d) map entries plus O(r) output. List.copyOf creates a detached result list, so there can briefly be two O(r) list representations.

A sort-and-scan alternative takes O(n log n) time. It can avoid a hash table, but sorting the original array changes it and loses original positional order. Sorting a copy needs O(n) copy space. Its "first duplicate" normally means sorted order unless original indices are explicitly retained. See [the comparison](../comparisons/duplicate-sets-counts-and-domain-marking.md).

## Where the patterns stop fitting

An exact HashSet lookup cannot answer "is some earlier value within distance t of this value?" A near value need not be equal. [Contains Duplicate III](../solutions/duplicate-range-220.md) adds both index and value bounds, so it needs an active window and an ordered or bucketed range structure.

A single global seen set also cannot answer a recent-window question after old values expire. A frequency map can remove an expired copy while retaining another active copy. Removing a key unconditionally loses that multiplicity. This is a boundary of the current insertion-only template, not permission to reuse it unchanged for deletions.

If input values are guaranteed to lie in 1 through n, the array can encode visitation in its own signs. [Find All Duplicates in an Array](../solutions/duplicates-442.md) requires constant auxiliary space, so a HashMap solution is only a baseline, not the final answer to that problem's full constraints. The specialised implementation temporarily changes signs and restores them. It is not valid for arbitrary negative integers.

## Edge cases and common mistakes

An empty array has no repeated value. A singleton cannot repeat within itself. Check before using the current arrival as previous evidence. All-equal input produces one distinct repeated value, not n-1 values. Negative values, zero and both integer extremes work as keys without offsets or absolute values.

Do not use hashCode alone as an equality test. Do not depend on HashMap or HashSet iteration order. Do not change fields used for equality or hashing while a custom object is stored as a key. Do not use a shared mutable set inside a parallel stream as if it were a sequential scan. The implementation here uses local state and ordinary loops.

## Practice and revision

[Practice](../problem-sets/find-duplicates-practice.md) includes 217 Easy, 442 Medium and 220 Hard, with separate original implementations and explanations. The difficulty labels and constraints were checked against the official statements. Only the source row 08.04 is reviewed by this batch; related later rows are not completed by these examples.

Before coding, state the equality rule, output shape and output order. Then decide whether membership is sufficient or counts are needed. Prove the prefix invariant. If the input has stronger bounds, ask whether those bounds can replace the hash table.

Interview checks: Why does the outer index matter in firstByScan? Why does count==2 avoid repeated output? How can [8, 3, 3, 8] separate first-arrival and second-arrival order? Why can a set stop early for existence but not final counts? What changes when old arrivals expire? Why is a sign-marking solution invalid for arbitrary ints?

## Sources

Java 17 HashSet, HashMap and LinkedHashMap define collection behaviour. Independent [lookup teaching](https://www.eetcode.com/learn/solution_types/general-lookup-deduplication), [duplicate reporting](https://howtodoinjava.com/java/stream/stream-find-remove-duplicates/) and [community discussion](https://stackoverflow.com/questions/27677256/java-8-streams-to-find-the-duplicate-elements) were read as cross-checks, not copied as implementations. The source ledger records the contracts and cautions used.

## Complete library source

```java
package atlas.hashing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/** Read-only integer input. Report order is part of each method's contract. */
public final class FindDuplicates {
    private FindDuplicates() { }
    public record Repeat(int value, int firstIndex, int repeatedIndex) { }
    public record Count(int value, int copies) { }

    /** Earliest repeated arrival, paired with its earliest previous position. */
    public static Optional<Repeat> firstByScan(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int right = 0; right < values.length; right++) {
            for (int left = 0; left < right; left++) {
                if (values[left] == values[right]) {
                    return Optional.of(new Repeat(values[right], left, right));
                }
            }
        }
        return Optional.empty();
    }
    /** Membership alone answers existence without retaining multiplicities. */
    public static boolean anyBySet(int[] values) {
        Objects.requireNonNull(values, "values");
        Set<Integer> seen = new HashSet<>();
        for (int value : values) if (!seen.add(value)) return true;
        return false;
    }
    /** A map retains the index that a plain membership set cannot return. */
    public static Optional<Repeat> firstByMap(int[] values) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Integer> first = new HashMap<>();
        for (int i = 0; i < values.length; i++) {
            Integer old = first.putIfAbsent(values[i], i);
            if (old != null) return Optional.of(new Repeat(values[i], old, i));
        }
        return Optional.empty();
    }
    /** Each repeated value once, ordered by its second arrival. */
    public static List<Integer> distinctRepeatedBySets(int[] values) {
        Objects.requireNonNull(values, "values");
        Set<Integer> seen = new HashSet<>();
        Set<Integer> reported = new HashSet<>();
        List<Integer> answer = new ArrayList<>();
        for (int value : values) {
            if (!seen.add(value) && reported.add(value)) answer.add(value);
        }
        return List.copyOf(answer);
    }
    /** Same second-arrival order, recording only the count transition 1 to 2. */
    public static List<Integer> distinctRepeatedByCounts(int[] values) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Integer> counts = new HashMap<>();
        List<Integer> answer = new ArrayList<>();
        for (int value : values) {
            int next = counts.getOrDefault(value, 0) + 1;
            counts.put(value, next);
            if (next == 2) answer.add(value);
        }
        return List.copyOf(answer);
    }
    /** Final repeated counts, ordered by first arrival, not second arrival. */
    public static List<Count> repeatedCounts(int[] values) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Integer> counts = new LinkedHashMap<>();
        for (int value : values) counts.merge(value, 1, Integer::sum);
        List<Count> answer = new ArrayList<>();
        for (var entry : counts.entrySet()) {
            if (entry.getValue() > 1) {
                answer.add(new Count(entry.getKey(), entry.getValue()));
            }
        }
        return List.copyOf(answer);
    }
}
```
