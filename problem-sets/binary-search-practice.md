# Binary-search practice starts with the answer contract

[Repository](../README.md) · [Searching](../06-searching-algorithms/README.md) · [Binary search](../06-searching-algorithms/notes/02-binary-search.md)

These two free Easy problems were checked from their full official statements and Java signatures on 24 November 2026. They practise exact lookup over an explicit array and directional search over an implicit numeric domain. They are not claimed as online accepted submissions. Local tests verify original adapters, not a user's personal solving history.

![Diagram: binary search practice](diagrams/binary-search-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["704: explicit sorted unique array"] --> B["Read nums at middle<br/>Return its index or -1"]
 B --> C["374: implicit number range 1..n"]
 C --> D["Call stable guess oracle<br/>Return the picked number"]
 D --> E["Both eliminate an impossible side<br/>using one directional observation"]
 E --> F["Keep each problem signature<br/>and absence contract separate"]
```

</details>

## Easy 704, Binary Search

[Official problem](https://leetcode.com/problems/binary-search/). The array is ascending and unique, length 1..10000. Each value and target is strictly between - 10000 and 10000. Return the index or -1, and meet O(log n) time. The signature is `public int search(int[] nums,int target)` inside Solution.

The important clues are the supplied order and the logarithmic requirement. A scan is a useful membership oracle but does not meet the required worst-case time. Sorting is unnecessary and can change coordinates. The task asks for exact equality, not an insertion point.

### Hints in order

First write what indices can still contain target. Next inspect the middle of that interval and use ascending order to justify the whole side you remove. Finally keep both endpoints inclusive, remove middle after failure and stop when low>high.

### Separate original solution

Start low 0,high=n - 1. Middle=low+(high-low)/2. Equality returns middle. A smaller value sets low=middle+1. A larger value sets high=middle -1. The matching-position invariant and strict shrink prove correctness and termination. At most floor(log2(n))+1 probes give O(log n) time and O(1) space.

For [-1,0,3,5,9,12],target 9, observe index 2,value 3, then index 4,value 9 and return 4. For target 2, observe 2,value 3, then 0,value -1, then 1,value 0. Low becomes 2 above high 1, so return - 1. Both match the official examples.

[Standalone Solution.java](../06-searching-algorithms/judge/binary-search/Solution.java) assumes the official valid input and contains no package or project dependency. [The checked wrapper](../06-searching-algorithms/src/main/java/atlas/searching/BinarySearchJudge.java) validates the full domain before delegating. Its O(n) validation means the wrapper is not the judge's O(log n) implementation. Do not submit that wrapper as if its cost were logarithmic.

## Easy 374, Guess Number Higher or Lower

[Official problem](https://leetcode.com/problems/guess-number-higher-or-lower/). A fixed picked number lies in 1..n, with 1<=n<=2^31-1. `guess(num)` returns -1 when num is too high, 1 when too low and 0 on equality. Return the picked number using `public int guessNumber(int n)` in `public class Solution extends GuessGame`.

There is no input array to allocate or sort. The ordered candidate space is the numeric interval itself. A linear sequence of guesses may make n calls. Binary search uses the oracle to remove the impossible half, O(log n) calls and O(1) auxiliary space when each oracle call is O(1).

### Hints in order

Keep every not-yet-ruled-out number within inclusive bounds. Read the API sign from the official description before choosing an update. Use long arithmetic for the bounds, including middle+1, so the maximum official n never wraps.

### Separate original solution

Set long low=1,high=n. Compute a safe middle and cast it to int only while inside the official numeric range. Call guess once. Zero returns middle. Positive 1 means the picked number is larger, so set low=(long)middle+1. Negative 1 means it is smaller, so set high=(long)middle -1. A truthful fixed oracle always keeps the picked value inside. Therefore a legal game finds equality before exhaustion.

For n 10, pick 6, guess 5 hears 1, then guess 8 hears -1, then guess 6 hears 0. Return 6. For n 1, pick 1 the first guess 1 succeeds. For n 2, pick 1 the first guess 1 succeeds too. These are the three official examples. For n=Integer.MAX_VALUE, even the largest pick needs at most 31 calls.

[Standalone Solution.java](../06-searching-algorithms/judge/guess-number-higher-or-lower/Solution.java) relies on the platform-provided GuessGame class. It is compiled in isolation with a local test double, not bundled into the normal Maven source tree. [The generic callback version](../06-searching-algorithms/src/main/java/atlas/searching/BinarySearch.java) accepts IntUnaryOperator for runnable local tests. It rejects invalid response values or exhausted searches but cannot authenticate a dishonest callback that returns 0 incorrectly.

## Why no Medium or Hard task is forced here

Both verified tasks fit this foundational source row. Duplicates, rotated arrays, first/last boundaries, insertion positions and answer optimisation deserve their own contracts, so their source rows remain planned. A difficulty heading without a fitting verified task would not teach more.

## Test and revision plan

Compare array membership with a scan, but do not require the same duplicate position outside 704's unique domain. Test empty generic input separately from 704's nonempty official domain. Check singleton hits and misses, two-element shrink, negative values, duplicates, immutable traces and integer extremes. For 374, use a stable callback with Integer.compare(pick,guess), count calls and test both endpoints of the maximum domain. The [JUnit sources](../06-searching-algorithms/src/test/java/atlas/searching/BinarySearchTest.java) and [official-domain tests](../06-searching-algorithms/src/test/java/atlas/searching/BinarySearchJudgeTest.java) cover these concerns.

If a test fails, identify whether it broke the order promise, the discard proof, strict progress, arithmetic, or the output contract. Changing a loop condition without knowing which obligation failed can hide the bug on one input and create it on another. Revisit [the worked trace](../worked-examples/binary-search-candidate-interval.md) when the bounds are unclear.
