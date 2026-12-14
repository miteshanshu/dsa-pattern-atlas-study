# Divide and conquer with only one surviving half

[Repository](../README.md) · [Searching](../06-searching-algorithms/README.md) · [Binary search](../06-searching-algorithms/notes/02-binary-search.md)

The useful question is not whether I can divide the input. I can divide any array. The question is whether one comparison proves an entire part cannot contain the answer. Binary search gets its speed by never solving that discarded part.

## Recognition and preconditions

A fixed target in an ordered random-access array is the standard case. An oracle that consistently reports higher or lower is another. I need a total comparison that agrees with the ordering, stable input during the call and a contract for what equality means. For an array lookup here, duplicates are allowed and any equality is enough. For a boundary query, the equality action changes.

The source calls this Divide and Conquer. Binary search has a divide step and a one-subproblem conquer step, but no two-answer combine step. Decrease and conquer is a more specific description. This distinction matters when writing a recurrence. The running time is T(n)=T(floor(n/2))+O(1), not 2T(n/2)+O(1).

![Diagram: binary search divide and conquer](diagrams/binary-search-divide-and-conquer.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["7 candidates"] --> B["Probe the middle once"]
 B --> C["Discard 4 candidates<br/>by sorted-order proof"]
 C --> D["Search only 3 candidates"]
 D --> E["One subproblem, not two<br/>T(n) = T(floor n/2) + constant"]
 E --> F["No combine step<br/>No visit to the discarded half"]
```

</details>

## Template implementation

```java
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
```

This is the exact interval-search helper in the compiled library. The public methods reject null first and pass either a probe list or null. Passing null records nothing. The full class and imports are linked above. This helper is not a standalone judge submission.

## Why the template works

Use the exact [compiled Java core](../06-searching-algorithms/src/main/java/atlas/searching/BinarySearch.java). Initially low=0 and high=n - 1. While low<=high, inspect middle=low+(high-low)/2. Return middle on equality. A smaller middle value removes all candidates through middle. A larger value removes all candidates starting at middle. Return - 1 only after low>high.

There are two independent obligations. The discard rule must preserve at least one match if one existed. The new interval must be strictly smaller. A valid discard with no progress can loop forever. A shrinking interval with an unjustified discard can terminate with the wrong answer. The proof needs both.

For [-7,-2,0,4,4,9,15],target 9, the first call conceptually keeps indices 4..6 after inspecting 3. The second probe finds 5. There is no recursive exploration of 0..2 waiting to happen. On target 3, retain 0..2, then 2..2, then nothing. The [full trace](../worked-examples/binary-search-candidate-interval.md) shows every state.

## Cost and implementation variants

Every level has at most half as many candidates, so n>0 needs at most floor(log2(n))+1 probes. The iterative core stores only bounds and the current value, O(1) auxiliary space. A recursive version normally retains O(log n) stack frames in Java. Java does not promise tail-call elimination. Recursion is not needed to receive the logarithmic time benefit.

The traced library method stores O(log(n+1)) immutable observations. Do not use its storage bound for the untraced method. Counting probes is also different from counting Java comparisons, because equality and direction can each be tested.

Exact-value, first-occurrence, lower-bound and answer-space searches share the idea of safe elimination but not one interchangeable exit condition. Returning at equality is correct only for this any-match contract. Solving both halves without justification turns the method back toward linear work. Computing a midpoint from an overflowing sum can break even a sound mathematical proof.

## Failure cases and alternatives

For unsorted [5,1,4],target 5, the middle 1 is smaller than 5. Removing the left half loses 5. Division alone has not helped. A scan remains correct. Sorting can restore order but costs work and changes indices. A hash index suits repeated equality membership when sorted order is not needed, at a memory/preprocessing cost. The [sorted-space guide](binary-search-sorted-space.md) treats that decision separately.

## Practice and checks

[704](https://leetcode.com/problems/binary-search/) searches an explicit sorted array. [374](https://leetcode.com/problems/guess-number-higher-or-lower/) makes the surviving side depend on an oracle response. Their [practice page](../problem-sets/binary-search-practice.md) has original explanations and adapters. Neither requires searching both halves.

Can I justify the discarded half without looking at its elements? Does the midpoint leave after failure? How does n become at most floor(n/2)? Where would a recursive implementation store its pending work? Those answers explain the pattern rather than just its name. Later source rows on iterative and recursive implementations remain separately planned.
