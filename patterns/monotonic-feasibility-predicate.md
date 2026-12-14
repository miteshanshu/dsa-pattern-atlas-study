# Binary search on a monotone predicate

## Central idea and why it works

Some questions ask for a number rather than a position: the largest pile each child can get, the smallest load a store must carry, the least time that finishes the work. The candidates form a range fixed by the statement, and the question comes with a test that answers yes or no about one candidate. When that test answers the same way for every candidate above the answer, the range is ordered by the test instead of by a stored value, and the halving walk of an ordinary binary search finds the boundary where the answer changes. That boundary is the answer.

The reason the walk is exact is the same reason a search in a sorted array is exact. At every step the middle candidate is tested and one half is thrown away, and the half thrown away is the half that cannot hold the answer because the test has already answered the same way for all of it. Without the monotone promise the discarded half can hold the answer and the walk returns a number with no argument behind it, so the predicate is stated first and the proof that it never flips back is part of the answer.

The same predicate answers two questions. The smallest passing candidate is a minimum, which a cost, a capacity or a time wants. The largest passing candidate is a maximum, which a size or a distance wants. The two loops are the same loop with the sides swapped, and each keeps its own sentinel for the case where no candidate passes: one past the top of the range for the minimum, one below the bottom for the maximum.

## Recognition clues and preconditions

Choose it when the answer is a single number, the statement bounds that number, and a candidate can be judged by a count or a scan that is cheaper than trying every candidate. The clues in the wording are "the largest size such that", "the smallest capacity such that", "the least time such that", and a limit on how many pieces, stores, children or days are allowed.

It is not the reading for a question whose answer is a position in a stored array, which the searching chapter owns, and it is not the reading for a question where a larger candidate can pass and fail and pass again, where the monotone promise fails and only a full search or a different idea answers.

## Complexity and when to choose it

The work is the probes times the cost of one test. A range of n candidates costs about the logarithm of n probes, so a range of a billion costs thirty, and the test decides the rest: a test that walks a list of length m makes the whole reading m times thirty rather than m times the range. The space is a handful of variables, and the range is never built.

## Template implementation

```java
    /**
     * The smallest x in [low, high] whose predicate is true, or high + 1 when no value is feasible.
     * The predicate must be monotone: once it is true at some x it stays true above x.
     */
    public static int firstTrue(int low, int high, IntPredicate predicate) {
        int lo = low;
        int hi = high;
        int answer = high + 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (predicate.test(mid)) {
                answer = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }
        return answer;
    }
```

## Pitfalls

- Searching a range that does not contain the answer, usually because the top was set to the number of items rather than to the largest item.
- Writing a test that is not monotone, which returns an answer that looks fine and is wrong.
- Halving with the sum of the ends, which overflows once both ends are large.
- Returning the last middle instead of the kept answer, which reports a candidate that was never tested when nothing passes.
- Forgetting the sentinel, so the case with no passing candidate reads as the bottom or the top of the range.
- Counting in an int when the count is a sum of large piles.

## Where to read next

- [Binary Search on Answer](../23-advanced-binary-search/notes/01-binary-search-on-answer.md), the row that uses it
- [The predicate is the answer](../23-advanced-binary-search/explanations/bsa-predicate.md)
- [The two directions and their sentinels](../23-advanced-binary-search/explanations/bsa-directions.md)

![Diagram: binary search on a monotone predicate](diagrams/monotonic-feasibility-predicate.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The answer is one number in a range] --> B[Write a test for one candidate]
    B[Write a test for one candidate] --> C[Prove the test never flips back]
    C[Prove the test never flips back] --> D[Halve the range and keep the true side]
    D[Halve the range and keep the true side] --> E[The boundary is the answer]
```

</details>
