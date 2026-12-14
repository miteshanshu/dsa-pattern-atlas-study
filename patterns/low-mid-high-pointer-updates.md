# Derive pointer updates from the candidate interval

[Repository](../README.md) · [Iterative search](../06-searching-algorithms/notes/03-iterative-binary-search.md)

Low, middle and high are coordinates with meanings, not a template to paste. Before using this pattern, state the candidate set, the comparison that eliminates candidates and the postcondition on exit. Here the answer is any exact matching index or -1.

## What stays true

All matches in the selected sorted range remain in the current candidates until equality returns. For closed candidates [low, high], high is live. For half-open candidates [low, high), high is already outside. Both conventions describe the same set when the half-open high equals the closed high+1.

![Diagram: Deriving the interval update](diagrams/low-mid-high-pointer-updates.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
%%{init: {"themeVariables":{"fontSize":"24px"},"flowchart":{"padding":24,"wrappingWidth":320}}}%%
flowchart TD
 A["Decide what high means"] --> B["Closed: high included
Half-open: high excluded"]
 B --> C["Both: middle too small
Move low to middle + 1"]
 C --> D["Closed: middle too large
Move high to middle - 1"]
 D --> E["Half-open: middle too large
Move high to middle"]
 E --> F["Same discarded positions
Different boundary coordinates"]
 F --> G["Equality returns a match
Empty candidates return minus one"]
```

</details>

If the middle value is too small, both conventions remove every index through middle, so both set low=middle+1. If it is too large, closed candidates end at middle-1. Half-open candidates end just before middle, so their high becomes middle. The different arithmetic describes the same removal. Equality returns immediately in both implementations.

## Prove movement, not only order

For a closed range of length m>0 with lower midpoint, a failed left or right update leaves at most floor(m/2) cells. For half-open candidates, the middle can be the upper of two cells, but each failed update still leaves at most floor(m/2). Every failure strictly decreases the nonnegative size. Empty candidates prove absence because the invariant excluded no match.

For [1,3], target 3 and closed bounds 0,1, middle 0 is too small. low=middle does not decrease the interval and repeats the same work forever. low=middle+1 leaves singleton 1,1 and finds 3. If target 0 is smaller than a singleton, high=middle leaves it unchanged; high=middle-1 empties it. Use tiny counterexamples to reject a faulty update before running large cases.

## Implementation and observation

[The library](../06-searching-algorithms/src/main/java/atlas/searching/IterativeBinarySearch.java) has complete loops for both conventions and a transition-recording closed loop. The core uses no recursion, input copies or auxiliary collections. The diagnostic method intentionally records immutable Step objects. Each failed step's next bounds become the following step's input bounds.

For selected values [-8,-3,0,5,12] at original indices 1..5, target 4 follows (1,5, middle 3, value 0), then (4,5, middle 4, value 5), then empty (4,3). There is no candidate at the final low even though 4 is a legal array index. This distinction prevents an insertion coordinate from becoming a fabricated match.

The exact tested closed-loop helper below carries each bound and records transitions only when requested. The range checks happen before this helper. The half-open implementation is in the linked complete library.

## Template implementation

```java
private static int closedCore(int[] a, int from, int to, int target, List<Step> steps) {
        int low = from, high = to - 1;
        while (low <= high) {
            int middle = low + (high - low) / 2;
            int value = a[middle];
            if (value == target) {
                if (steps != null) steps.add(new Step(low, high, middle, value,
                        Decision.FOUND, low, high));
                return middle;
            }
            if (value < target) {
                int nextLow = middle + 1;
                if (steps != null) steps.add(new Step(low, high, middle, value,
                        Decision.RIGHT, nextLow, high));
                low = nextLow;
            } else {
                int nextHigh = middle - 1;
                if (steps != null) steps.add(new Step(low, high, middle, value,
                        Decision.LEFT, low, nextHigh));
                high = nextHigh;
            }
        }
        return -1;
    }
```

## Preconditions and alternatives

The selected range must be stable, nondecreasing and random-access. Duplicate values are allowed; equality may choose any one. Sorted values outside the selected range are unnecessary. An order-checking wrapper adds linear work. If order is unknown and there is only one query, a scan can be simpler. If many changing keys need lookup, a different data structure may fit.

Do not infer a leftmost answer from an any-match proof. A lower-bound predicate partitions the search differently and uses its converged boundary as the answer. Recursive search can keep the same comparison proof but stores state on the call stack. Those related source rows remain separate. [Practice 704](../problem-sets/iterative-binary-search-practice.md) is the direct exact-match exercise for this mapping.

## Revision checks

Name which bound is excluded. Show what a less-than comparison rules out. Trace the two-element case. Prove the interval size decreases. Explain the miss result. If any one is unclear, changing the guard alone will not repair the algorithm.
