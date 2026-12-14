[Patterns](../README.md) | [Repository root](../README.md)

# Sorting + Two Pointers / Sweep Line

![Diagram: sort the endpoints and sweep the two lists](diagrams/endpoint-sweep-counting.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the start times and the end times] --> B[Sweep with one pointer each]
  B[Sweep with one pointer each] --> C[An open interval raises the count]
  C[An open interval raises the count] --> D[A closed one lowers it]
  D[A closed one lowers it] --> E[The largest count is the answer]
```

</details>

## Central idea and why it works

Many questions about overlapping intervals are questions about how many are open at once. The answer is the largest count, and the count only changes at an endpoint: an interval opening raises it and an interval closing lowers it. So sort the opening times and the closing times apart, walk the two lists with one pointer each, and keep the largest count.

The reading is safe because the count is what decides. If the number open at any instant never exceeds some number, that many places are enough, since each arrival can take any place free at the moment it arrives and the count says one is free. Nothing else can do better, because at the worst instant that many intervals are open and each needs a place of its own.

The two lists never have to be paired with each other. An opening time says when the next place is needed and a closing time says when one frees, and every place is the same as every other, so sorting the two lists apart is enough. That is exactly what stops this reading from answering a question about assignment, which is where a heap of end times takes over.

## Complexity and when to choose it

Two sorts cost the intervals times the logarithm of the intervals, and the sweep after them is one step per pointer move. Extra space is one array per list.

Choose this reading when the answer is a count or a maximum, when the intervals are given as two lists or as pairs, and when nothing has to be assigned. When the question is which interval takes which place, or when a count is needed at many different instants, the same events are better kept as an event list or answered with a binary search over the sorted lists, and the chapter 21 row on minimum platforms works through all four.

## Template implementation

```java
    /** Sorts both endpoint lists and sweeps them, taking an arrival before a departure at a tie. */
    public static Run byTwoPointers(int[] arrivals, int[] departures) {
        int[] sortedArrivals = arrivals.clone();
        int[] sortedDepartures = departures.clone();
        Arrays.sort(sortedArrivals);
        Arrays.sort(sortedDepartures);
        int next = 0;
        int leaving = 0;
        int platforms = 0;
        int best = 0;
        int steps = 0;
        while (next < sortedArrivals.length) {
            steps++;
            if (leaving < sortedDepartures.length && sortedDepartures[leaving] < sortedArrivals[next]) {
                platforms--;
                leaving++;
            } else {
                platforms++;
                if (platforms > best) {
                    best = platforms;
                }
                next++;
            }
        }
        return new Run(best, steps);
    }
```

## Pitfalls

- Getting the boundary wrong. A closing at the same instant as an opening either frees the place first or does not, and the statement decides which; the two readings differ by one comparison.
- Counting the closing before the opening when the intervals are closed at both ends. The touching pair then reads as one interval when it is two.
- Watching every instant instead of every endpoint. It gives the same answer and costs the width of the clock.
- Sorting only one list. The pointer walk needs both in order, and an unsorted list silently gives a smaller count.
- Reading the count as an assignment. The reading says how many places are needed, never which interval takes which.

## Where to read next

- [Minimum Platforms](../21-greedy-algorithms/notes/06-minimum-platforms.md)
- [Why a count of the trains present is enough](../21-greedy-algorithms/explanations/mnp-sweep.md)
- [A departure at the arrival instant](../21-greedy-algorithms/explanations/mnp-ties.md)
- [Describe the Painting](../21-greedy-algorithms/solutions/describe-the-painting-1943.md)
- [Min Heap Interval Sorting](min-heap-interval-sorting.md)
