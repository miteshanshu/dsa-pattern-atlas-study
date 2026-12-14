# Binary search over a capacity with a greedy feasibility test

## Central idea and why it works

A family of questions asks for the smallest capacity that still gets the work done: the fewest pages a student must be allowed so that a shelf of books can be handed out to a fixed number of students, the smallest bag limit that fits a delivery into a fixed number of trips, the shortest time that clears a queue. The candidates are capacities, they form a range fixed by the input, and the question comes with a test that answers yes or no about one candidate. Above some capacity the test answers yes for every candidate, below it no, so the range is ordered by the test rather than by a stored value, and the halving walk finds the smallest yes.

What makes this a separate technique from a plain search on a predicate is the test itself. The test is not a lookup or a comparison; it is a packing. Given a capacity, the cheapest way to check whether the work fits is to walk the items in their given order and fill the current group until the next item would overflow, then open a new group. That pass is greedy and it is exact, because the order is fixed: no item can be moved to an earlier group that already refused it, and opening a new group earlier only ever costs more groups, never fewer. So one linear pass answers the feasibility question, and the search over capacities costs a linear pass per halving.

Two facts have to hold for the answer to be right. The first is monotonicity: raising the capacity never increases the number of groups the greedy pass needs, because every group it could fill at the smaller capacity it can still fill at the larger one. The second is that the greedy count is the minimum possible count for that capacity. Both are worth stating in the solution, because a wrong feasibility test is the failure mode of this technique: the search then returns a number that is internally consistent and wrong.

## Recognition clues and preconditions

The statement asks to minimise a maximum, or to maximise a minimum, over a split or a schedule, and it names a count that must not be exceeded: students, trips, workers, machines, days. The items keep their order, or the statement makes clear that a group is a contiguous run. There is a capacity that obviously works, such as the total of everything, and a capacity below which nothing works, such as the largest single item.

If the items may be reordered freely, the packing is not a greedy run any more and the technique does not apply as written. If the count of groups is fixed and the order is free, the answer is usually a different problem entirely. If the feasibility test itself is expensive, the total cost is the test times the logarithm of the range, which is still fine for a linear test and is the reason this technique is worth using.

## The greedy test

The test has three parts, and each has a case that must be handled rather than assumed. A single item larger than the capacity makes the capacity impossible no matter how many groups are allowed, and that has to be reported instead of counted. The first item of every group is free, so the count starts at one, not zero. And the running load is reset to the item that opened the new group, not to zero, because that item is already in the group.

The search then runs over the range from the largest item to the total. Both ends are known to be meaningful: the largest item is the smallest capacity that could ever hold one item, and the total is the capacity that needs exactly one group. The search keeps the smallest capacity the test accepts, so it is the minimum reading of the boundary, and the answer is that capacity.

## Complexity and when to choose it

The test costs one pass over the items, so the search costs the number of items times the logarithm of the range of capacities, and the range is bounded by the total, which is at most the number of items times the largest item. Memory is constant beyond the input. That is what makes this the standard answer for packing questions with counts in the hundreds of thousands.

Choose it when the answer is a capacity and a single pass can decide whether a capacity works. When the test needs a second structure, such as a prefix sum or a sorted copy, build that structure once before the search rather than inside it.

## Template implementation

```java
    /**
     * Students needed when no student may take more than {@code limit} pages, or -1 when one book is already
     * larger than the limit.
     */
    public static int studentsNeeded(int[] books, long limit) {
        if (limit <= 0) {
            return -1;
        }
        int students = 1;
        long load = 0;
        for (int pages : books) {
            if (pages > limit) {
                return -1;
            }
            if (load + pages <= limit) {
                load += pages;
            } else {
                students++;
                load = pages;
            }
        }
        return students;
    }
```

## Pitfalls

Counting the first group as zero, or resetting the load to zero instead of to the item that opened the group, gives a count that is one or one item off, and the search then returns a capacity that is wrong by exactly the size of that item. Returning a group count for an impossible capacity instead of a clear refusal lets the search accept a capacity that cannot hold the largest item. Summing the load in a 32-bit integer overflows on a long shelf, which turns a feasible capacity into a negative one. And writing the test twice, once for the search and once for the answer, is how the two drift apart: keep one test and let the search call it.

![Diagram: binary search over a capacity with a greedy feasibility test](diagrams/binary-search-greedy-feasibility.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Books in order, one capacity] --> B[Open a group, load zero]
    B --> C{Next book fits the capacity?}
    C -->|yes| D[Add it to this group]
    C -->|no| E[Open a new group with it]
    D --> F{Books left?}
    E --> F
    F -->|yes| C
    F -->|no| G{Groups used at most allowed?}
    G --> H[Capacity is feasible]
```

</details>

## Where to read next

- [Allocate minimum pages](../23-advanced-binary-search/notes/04-allocate-minimum-pages.md)
- [The greedy count and the search together](../23-advanced-binary-search/explanations/amp-greedy-test.md)
- [Binary search on a monotone predicate](monotonic-feasibility-predicate.md)
- [Chapter 23](../23-advanced-binary-search/README.md)
