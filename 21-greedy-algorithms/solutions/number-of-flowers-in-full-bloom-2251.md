[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 2251. Number of Flowers in Full Bloom

## The statement

Every flower is in bloom from its first day to its last, both included, and people arrive one at a time on given days. Return, for each person in the order they were given, how many flowers are in bloom on the day they arrive.

## Hints

1. A flower counts for a person when it has started by that day and has not ended before it, so the answer is a count of starts minus a count of endings.
2. Both of those counts are answers to a question about a sorted list, which a binary search answers in a logarithm.
3. The end is included, so a flower whose last day is the arrival day still counts, and only the ends strictly before the day are subtracted.

## The solution

```java
package atlas.greedy;

import java.util.Arrays;

/** LeetCode 2251. Number of Flowers in Full Bloom. */
public final class Q2251 {

    private Q2251() {
    }

    /**
     * Returns, for every person, how many flowers are in bloom at the time they arrive.
     *
     * @param flowers the first and the last instant of every flower's bloom, both included
     * @param people the instant each person arrives
     * @return one count per person, in the order the people were given
     */
    public static int[] fullBloomFlowers(int[][] flowers, int[] people) {
        int[] starts = new int[flowers.length];
        int[] ends = new int[flowers.length];
        for (int i = 0; i < flowers.length; i++) {
            starts[i] = flowers[i][0];
            ends[i] = flowers[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
        int[] answer = new int[people.length];
        for (int i = 0; i < people.length; i++) {
            answer[i] = countAtMost(starts, people[i]) - countBefore(ends, people[i]);
        }
        return answer;
    }

    /** How many entries are at most the given time. */
    private static int countAtMost(int[] sorted, int time) {
        int low = 0;
        int high = sorted.length;
        while (low < high) {
            int middle = (low + high) >>> 1;
            if (sorted[middle] <= time) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low;
    }

    /** How many entries are strictly before the given time. */
    private static int countBefore(int[] sorted, int time) {
        int low = 0;
        int high = sorted.length;
        while (low < high) {
            int middle = (low + high) >>> 1;
            if (sorted[middle] < time) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low;
    }
}
```

## What it costs

Two sorts of the flowers and two binary searches per person, so the flowers and the people each cost a logarithm, and the whole reading is the sorts plus the searches. Two arrays of the flowers and one array of answers are the extra space.

## On the official examples

- Flowers from 1 to 6, 3 to 7, 9 to 12 and 4 to 13, with people at 2, 3, 7 and 11: the counts are 1, 2, 2 and 2.
- Flowers from 1 to 10 and from 3 to 3, with people at 3, 3 and 2: the counts are 2, 2 and 1, because the one-day flower is in bloom on day 3 and not on day 2.

## Why the ends are counted strictly

The statement says a flower is in bloom from its first day to its last, both included. A person arriving on the last day therefore sees it, so the flower has to survive the subtraction. Counting the starts at or before the day and subtracting the ends strictly before it leaves exactly the flowers that have started and have not yet finished, which is the count asked for.

Change the subtraction to ends at or before the day and the one-day flower in the second example disappears on the day it blooms, and the answer becomes 1, 1 and 1. That is the same one-character mistake the row's own sweep warns about, seen from the other side.

## Why the people are not sorted

The answer is one count per person in the order the people were given, so the reading walks the people as they come and never reorders them. Sorting them with their positions would work too, and it is what to do when the number of people is large enough for the sort to be worth it, but the searches already cost a logarithm each and the order is easier to keep straight without it.

![Diagram: Count the starts and subtract the ends](../diagrams/mnp-solution-2251.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the starts and the ends] --> B[Count the starts at or before the arrival]
  B[Count the starts at or before the arrival] --> C[Count the ends strictly before it]
  C[Count the ends strictly before it] --> D[The difference is in bloom]
```

</details>

## Where to read next

- [Sorting + Two Pointers / Sweep Line](../../patterns/endpoint-sweep-counting.md)
- [Describe the Painting](describe-the-painting-1943.md)
- [A departure at the arrival instant](../explanations/mnp-ties.md)
- [The row that teaches the reading](../notes/06-minimum-platforms.md)
