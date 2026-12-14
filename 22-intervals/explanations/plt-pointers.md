# The two pointers reading

## The rule

Sort the arrivals and the departures apart, then walk them with one pointer each. The next arrival needs a platform, and every departure that falls at or before that arrival frees one first. The largest count over the walk is the answer.

```java
    /** The same count by walking the arrivals and the departures, sorted apart, with one pointer each and the handover rule. */
    public static int minPlatformsByPointers(int[] arrivals, int[] departures) {
        int[] byArrival = arrivals.clone();
        int[] byDeparture = departures.clone();
        Arrays.sort(byArrival);
        Arrays.sort(byDeparture);
        int standing = 0;
        int platforms = 0;
        int left = 0;
        for (int next = 0; next < byArrival.length; next++) {
            while (left < byDeparture.length && byDeparture[left] <= byArrival[next]) {
                standing--;
                left++;
            }
            standing++;
            platforms = Math.max(platforms, standing);
        }
        return platforms;
    }
```

## Why it is the same count

The walk visits the same instants in the same order as the event list, with the departure rule written as a comparison instead of as a sort order. So it reaches the same largest count, and the tests check that on two hundred random timetables.

## Why the two lists never have to be paired

Every platform is the same as every other, so a train never needs a particular one. An arrival says a platform is needed and a departure says one is free, and nothing has to be matched, which is exactly why a count is enough here and why an assignment question would need a different reading.

## The comparison

The walk frees a platform when a departure is at or before the arrival, which is the handover rule. Reading it as strictly before gives the arrival-first count instead, and the difference shows up exactly on timetables where one train leaves as another arrives.

## What it costs

Two sorts and one walk, with no heap and no extra structure beyond the two sorted copies.

![Diagram: the two pointers reading](../diagrams/plt-pointers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort arrivals and departures] --> B[Walk with one pointer each]
    B[Walk with one pointer each] --> C[A departure frees at or before]
    C[A departure frees at or before] --> D[The largest count wins]
```

</details>
