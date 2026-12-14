# Interval sorting

## Central idea and why it works

An interval problem usually becomes easy the moment the list is sorted, and the choice of key is the whole technique. Sorting on the right end answers questions about how many intervals fit: the interval that ends first leaves the most room, so keeping it cannot be worse than keeping any other, and the argument repeats on what is left.

Sorting on the left end answers questions about coverage and containment: a covering interval always starts no later than the interval it covers, so one scan that carries the largest right end counts the survivors.

The two keys are the same technique read from opposite ends, and a problem usually names which one it wants by asking either how many fit or how much is covered.

## Complexity and when to choose it

The sort dominates, so the time is that of sorting the list, and the scan after it is linear. The extra space is the copy the sort is made on when the input must not be reordered, otherwise a single carried value.

Reach for it when the answer depends on an order among intervals rather than on the values inside them: fitting the most, removing the fewest, counting overlaps, or covering every interval with as few points as possible. When the intervals carry weights, the same sort becomes the outer loop of a dynamic program instead.

## Template implementation

```java
    /** The same count by sorting on the left end and pulling the right end in when the next interval overlaps. */
    public static int eraseByStart(int[][] intervals) {
        int[][] sorted = Arrays.copyOf(intervals, intervals.length);
        Arrays.sort(sorted, Comparator.<int[]>comparingInt(a -> a[0]).thenComparingInt(a -> a[1]));
        int removed = 0;
        boolean started = false;
        int currentEnd = 0;
        for (int[] interval : sorted) {
            if (started && interval[0] < currentEnd) {
                removed++;
                currentEnd = Math.min(currentEnd, interval[1]);
            } else {
                currentEnd = interval[1];
                started = true;
            }
        }
        return removed;
    }
```

## Pitfalls

- The touching rule has to be decided before the code is written. An interval that starts exactly where another ends is clear for fitting problems and inside for covering problems, and the comparison differs by one character.
- Sorting the input in place changes the caller's array. Copy first unless the contract says otherwise.
- Equal ends and equal intervals need a stated tie-break. Any tie-break gives the same count, but the tests should say which one the code uses.

## Where to read next

- [Non-Overlapping Intervals](../21-greedy-algorithms/notes/15-non-overlapping-intervals.md)
- [Why the count is the same from either side](../21-greedy-algorithms/explanations/nov-removals.md)
- [The three readings](../21-greedy-algorithms/comparisons/nov-forms.md)
- [Chapter 21](../21-greedy-algorithms/README.md)

![Diagram: interval sorting](diagrams/interval-sorting.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort the intervals] --> B[Right end for fitting]
    B --> C[Left end for covering]
    C --> D[Carry one point or the largest end]
```

</details>
