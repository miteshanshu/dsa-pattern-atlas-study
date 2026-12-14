# Binary search discards only what order rules out

[Searching](../README.md) · [Repository](../../README.md) · [Linear search](01-linear-search.md)

A sorted array lets one comparison answer more than one position. If the middle value is smaller than the target, every value before it is also too small. That is the reason to move right. The midpoint formula does not create that reason. Order does.

Source 06.02 maps two techniques here, [Divide and Conquer](../../patterns/binary-search-divide-and-conquer.md) and [Sorted Search Space](../../patterns/binary-search-sorted-space.md). The first explains reducing one surviving subproblem. The second explains why that reduction is legal. Later source rows give iterative, recursive and boundary searches their own full notes. This introduction does not mark those rows complete.

## Why this exists and what I need first

A scan handles arbitrary order but can need n equality tests for one absent target. On an already sorted random-access array, binary search keeps a candidate interval and removes about half after a failed middle test. It is useful for repeated lookups in stable ordered data and for ordered domains where a comparison tells which side can still contain an answer.

Read [sequential traversal](../../patterns/sequential-traversal-search.md), [arrays](../../04-arrays/README.md) and [complexity](../../02-time-and-space-complexity/README.md) first. An index is not a value. An inclusive interval [low,high] includes both ends. A matching index here means any position whose value equals target. The absence result is -1, which is outside every valid array index.

## Start from the scan

The straightforward method examines positions 0 through n - 1 and returns on equality. If the loop finishes, every position has failed. It costs O(n) time in the worst case and O(1) auxiliary space. It also works on unsorted input and preserves original coordinates.

The improvement removes repeated tests only when sorted order supplies information about untested positions. For sorted values [-7,-2,0,4,4,9,15] and target 9, the middle index 3 stores 4. All indices 0..3 contain values at most 4, so none can be 9. Search only 4..6. Its middle index 5 stores 9. Two probes find the answer.

## A candidate interval is a claim

At the start of each iteration, if a match exists, at least one match remains inside [low,high]. Initially the whole array is inside. The core assumes nondecreasing order and does not scan to verify it.

If values[middle] is less than target, then values[i] <= values[middle] < target for every i <= middle. Removing low..middle cannot remove a match. If values[middle] is greater, values[i] >= values[middle] > target for every i >= middle. Removing middle..high is safe. Equality ends this any-match task immediately.

After either failed test, the middle is excluded. The interval gets strictly shorter. When low exceeds high, no candidates remain. The invariant then proves absence. A one-element interval still needs a comparison, so the loop condition is low <= high, not low < high.

![Diagram: 02 binary search](../diagrams/02-binary-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted -7,-2,0,4,4,9,15<br/>target 9; candidates 0..6"] --> B["Middle index 3 has value 4"]
 B --> C["All indices 0..3 have value at most 4<br/>Discard them, not just index 3"]
 C --> D["Candidates 4..6<br/>middle index 5 has value 9"]
 D --> E["Return index 5<br/>Only one surviving subproblem was searched"]
```

</details>

The successful path above contains only one recursive-size subproblem at each stage. Binary search is often taught under divide and conquer, but unlike merge sort it does not solve both halves or merge two answers. More specifically, it is also called decrease and conquer. The source mapping is retained without suggesting two recursive calls are required.

## Actual dry runs

For target 9, the probes are (low 0,high 6,middle 3,value 4), then (4,6,5,9). Return 5. For absent target 3, they are (0,6,3,4), then (0,2,1,-2), then (2,2,2,0). The last failure sets low 3 while high remains 2. Return - 1.

For target 4 in the same array, the first middle already matches. Return 3 even though index 4 also matches. This is valid because the contract asks for any match. It does not prove the first or last occurrence. Boundary searches keep searching after equality and need their own invariant. They remain separate source rows.

The [worked trace](../../worked-examples/binary-search-candidate-interval.md) checks the discarded regions and shows an unsorted counterexample.

## Runnable Java and contracts

[BinarySearch.java](../src/main/java/atlas/searching/BinarySearch.java) has the exact implementation below. `anyIndex` accepts an empty array, duplicates, negative values and both integer extremes, provided the array is nondecreasing. Null input throws NullPointerException. It never changes the array. A duplicate result is any matching position, not necessarily the first.

`checkedIndex` first checks every adjacent pair and throws IllegalArgumentException for descending order. That makes it O(n) time overall. `inspect` follows the same core while recording immutable interval/value snapshots. The input must remain stable during a call. Neither the core nor the snapshots provide thread-safety for concurrent mutation.

```java
package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.IntUnaryOperator;

/** Search over a nondecreasing random-access array, without changing it. */
public final class BinarySearch {
    private BinarySearch() { }

    /** Inclusive candidate interval, sampled before the comparison. */
    public record Probe(int low, int high, int middle, int value) { }
    public record SearchTrace(int index, List<Probe> probes) {
        public SearchTrace { probes = List.copyOf(probes); }
    }

    /** Precondition: values is nondecreasing. Any matching index is valid. */
    public static int anyIndex(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        return search(values, target, null);
    }

    /** Order validation costs O(n); the search that follows costs O(log(n+1)). */
    public static int checkedIndex(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++) {
            if (values[i - 1] > values[i])
                throw new IllegalArgumentException("values must be nondecreasing");
        }
        return search(values, target, null);
    }

    /** Same precondition as anyIndex; observations are immutable snapshots. */
    public static SearchTrace inspect(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        List<Probe> probes = new ArrayList<>();
        int answer = search(values, target, probes);
        return new SearchTrace(answer, probes);
    }

    private static int search(int[] values, int target, List<Probe> probes) {
        int low = 0, high = values.length - 1;
        while (low <= high) {
            int middle = low + (high - low) / 2;
            int value = values[middle];
            if (probes != null) probes.add(new Probe(low, high, middle, value));
            if (value == target) return middle;
            if (value < target) low = middle + 1;
            else high = middle - 1;
        }
        return -1;
    }

    /** Stable oracle: -1 means guess too high; +1 too low; 0 equal. */
    public static int guessNumber(int n, IntUnaryOperator oracle) {
        Objects.requireNonNull(oracle, "oracle");
        if (n < 1) throw new IllegalArgumentException("n must be positive");
        // Long bounds also make exhaustion safe for an inconsistent oracle at MAX_VALUE.
        long low = 1, high = n;
        while (low <= high) {
            int middle = (int) (low + (high - low) / 2);
            int relation = oracle.applyAsInt(middle);
            if (relation == 0) return middle;
            if (relation == 1) low = (long) middle + 1;
            else if (relation == -1) high = (long) middle - 1;
            else throw new IllegalArgumentException("oracle must return -1, 0 or 1");
        }
        throw new IllegalArgumentException("oracle did not identify a value in 1..n");
    }
}
```

`low + (high-low)/2` is safe here because valid array indices satisfy 0 <= low <= high <= n - 1 whenever the expression is evaluated. The difference is nonnegative and the result stays between the two bounds. The formula is not a universal fix for arbitrary signed endpoints whose subtraction can itself overflow. The virtual 1..n practice method uses long bounds, including long before adding 1, so even an inconsistent oracle that always says too low exhausts safely at Integer.MAX_VALUE.

A stable number oracle returns 1 when the guess is too low, -1 when too high, and 0 on equality. Not the other way around. The generic oracle method detects out-of-range responses and exhaustion. It cannot prove an arbitrary callback is truthful merely because it eventually returns 0. Oracle consistency is a precondition, not something a successful call certifies.

## Complexity comes from the remaining size

For n >0, after one failed probe at most floor(n/2) candidates remain. After k failures at most floor(n/2^k) remain. At most floor(log2(n))+1 probes are needed, including a successful final equality test when present. The empty array needs zero probes. Best case is one probe for a nonempty array when the initial middle matches. Worst case is O(log(n+1)) time and O(1) auxiliary space for `anyIndex`.

A probe means one middle-value observation. Java can perform an equality test and a less-than test within that probe, so a probe count is not an exact count of primitive comparisons. `inspect` records O(log(n+1)) probes, plus an immutable list copy. Its time remains logarithmic and its auxiliary/result storage is logarithmic. The constructor copies externally supplied probe lists too.

Order checking costs O(n). Copying and sorting arbitrary input costs O(n) extra storage and O(n log n) sorting time before lookup, and the returned index then belongs to the sorted copy. That can be the wrong answer for an original-index task. On linked data, reaching each midpoint may itself be expensive. The logarithmic array bound assumes O(1) random access and comparison.

## Pattern recognition and choice

Ask what a failed middle comparison proves about untested positions. Already sorted values and a fixed target are a strong fit. A stable higher/lower number oracle supplies the same directional information without an array. An arbitrary predicate that alternates true,false,true does not justify discarding a half. A rotated array does not have one globally sorted order; it needs additional reasoning taught later.

One unsorted query often stays a scan. Many lookups can justify sorting once or building a hash index, depending on ordering, duplicates, memory and coordinate requirements. [The comparison](../../comparisons/binary-search-order-preprocessing-and-answer.md) separates exact-value search from boundary and answer-space tasks. A large input is not itself a proof that binary search applies.

## Edge cases and mistakes

Empty input starts low 0,high -1 and returns -1 without reading any element. For one value, equality returns 0, otherwise the interval becomes empty. Two values expose bugs that keep the same interval. Values at Integer.MIN_VALUE and MAX_VALUE are compared directly, never subtracted for sign. All-equal arrays return one matching position or reject the entire interval over several probes for an absent target.

Do not set low=middle after a failed comparison with inclusive bounds. It can repeat forever on two candidates. Do not mix inclusive high with the update high=middle from a different boundary template. Do not sort the caller's array as a hidden repair. Do not call a validation wrapper logarithmic. Do not promise a first duplicate from an any-match algorithm. Do not convert Java's negative Arrays.binarySearch result into our -1 result without understanding its insertion-point encoding.

## Practice and separate solutions

[Verified practice](../../problem-sets/binary-search-practice.md) contains 704 Binary Search and 374 Guess Number Higher or Lower, both free Easy tasks when checked on 24 November 2026. It includes increasing hints, original solutions, official domains and standalone Java adapters. No Medium or Hard task is inserted just to fill a heading. Broader variants have their own source rows.

Run `mvn -pl 06-searching-algorithms -am test` from the root. Run `java -cp 06-searching-algorithms/target/classes atlas.searching.BinarySearchDemo` for both array traces and the number oracle example. [JUnit tests](../src/test/java/atlas/searching/BinarySearchTest.java) test membership, interval updates, shrink bounds, extreme arithmetic, snapshots and invalid inputs.

## Revision and interview checks

What ordering fact proves a whole discarded region cannot contain target? Why must the tested middle leave after failure? What does equality allow for any-match search that it does not allow for first occurrence? Why can O(n) validation dominate O(log n) lookup? Why does sorting create a new coordinate system? What changes when accessing the midpoint costs more than O(1)? Explain those before memorising a loop.

The invariant preserves possible matches, strict shrink guarantees termination, and an empty candidate interval proves absence. Related starting points are [linear search](01-linear-search.md), [the divide guide](../../patterns/binary-search-divide-and-conquer.md) and [the sorted-space guide](../../patterns/binary-search-sorted-space.md). Later iterative, recursive, lower-bound, upper-bound and answer-space source entries remain planned until separately reviewed.
