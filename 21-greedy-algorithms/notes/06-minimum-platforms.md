[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 6. Minimum Platforms

## The problem in one line

Every train holds a platform from its arrival until its departure, so the fewest platforms is the largest number of trains standing at the station at the same instant, and two sorted lists of times give that number without ever pairing a train with a platform.

## The readings

| Reading | How it counts | Steps on the lesson |
| --- | --- | --- |
| two pointers | both lists sorted, one pointer each | 10 |
| an event list | one event per endpoint, sorted | 12 |
| a bucket per instant | a mark at every arrival and after every departure | 2001 |

All three give the same number. The first is the row's reading: sort the arrivals, sort the departures, and walk the two lists together, raising the count when the next arrival comes before the next departure and lowering it when the departure comes first.

The row's own comparison is the tie. A train that departs at the same instant another arrives is still at the station under one reading of a timetable and gone under the other, and the two readings differ by one character in the comparison, not by an argument.

## On the lesson runs

| Case | Platforms |
| --- | --- |
| the lesson timetable | 3 |
| one train | 1 |
| three trains in one window | 3 |
| no trains | 0 |

| Case | Two pointers | Events | Buckets |
| --- | --- | --- | --- |
| the lesson timetable | 10 | 12 | 2001 |
| a thousand trains | 1967 | 2000 | 1061 |

The lesson timetable is six trains at 900, 940, 950, 1100, 1500 and 1800, leaving at 910, 1200, 1120, 1130, 1900 and 2000. Three of them stand at the station together in the morning, and nothing later in the day needs a fourth platform.

The bucket reading shows its cost plainly here: it reads every instant from zero to the last departure, so six trains cost 2001 steps. On the thousand-train run it costs 1061, because the clock only reaches 1060, and it beats both other readings. What decides the bucket reading is the width of the clock, not the number of trains.

## The tie

The pair that turns on it is a train arriving at 910 while another leaves at 910. Under the plain reading the arriving train needs a platform of its own, so the answer is 2; under the handover reading the departing train frees its platform at the instant it leaves, so the answer is 1. Both are printed by the demo, and [the page on the tie](../explanations/mnp-ties.md) is where the two are told apart.

## The code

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

## What it costs

Two sorts cost the trains times the logarithm of the trains, and the sweep after them is one step per pointer move, so at most twice the trains. On a thousand trains the sweep took 1967 steps, three fewer than the two thousand events, because the loop stops once the last train has arrived and the last departures are never read. The event list needs twice the trains of space, and the bucket reading needs one slot per instant of the clock.

![Diagram: Sort the endpoints and sweep the two lists](../diagrams/06-minimum-platforms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the arrivals and the departures] --> B[Sweep both lists with two pointers]
  B[Sweep both lists with two pointers] --> C[An arrival takes a platform]
  C[An arrival takes a platform] --> D[A departure frees one]
  D[A departure frees one] --> E[Keep the largest count]
```

</details>

## Where to read next

- [Why a count of the trains present is enough](../explanations/mnp-sweep.md)
- [A departure at the arrival instant](../explanations/mnp-ties.md)
- [Four ways to count the same instant](../comparisons/mnp-forms.md)
- [The ledger of this row](../worked-examples/mnp-ledger.md)
- [Practice route: a painting and a garden](../problem-sets/mnp-practice.md)
- [Sorting + Two Pointers / Sweep Line](../../patterns/endpoint-sweep-counting.md)
