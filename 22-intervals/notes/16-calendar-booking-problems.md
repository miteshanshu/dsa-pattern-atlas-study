# 16. Calendar Booking Problems

## The problem in one line

A calendar takes bookings, each a half-open range of days, and no two may overlap. Can this request be accepted, and how many bookings are in force at the busiest moment?

## The convention first

The row uses half-open ranges, so a booking that ends at day 20 leaves day 20 free for one that starts there. That is why the neighbour test compares ends with starts using the same rule, and why a booking from 20 to 30 fits between 10 to 20 and 30 to 40.

## Two questions, three readings

One request is decided by an ordered map keyed by start: the floor entry must end by the request's start and the ceiling entry must start no earlier than the request's end. The busiest moment is decided by a sweep over the boundaries, or by a segment tree that adds one over each booked range and reads its root.

```java
    /** Whether a booking can be accepted alongside the ones already taken, whose ranges are sorted and disjoint. */
    public static boolean canBook(int[][] booked, int[] request) {
        TreeMap<Integer, Integer> byStart = new TreeMap<>();
        for (int[] interval : booked) {
            byStart.put(interval[0], interval[1]);
        }
        Map.Entry<Integer, Integer> before = byStart.floorEntry(request[0]);
        if (before != null && before.getValue() > request[0]) {
            return false;
        }
        Map.Entry<Integer, Integer> after = byStart.ceilingEntry(request[0]);
        return after == null || request[1] <= after.getKey();
    }
```

```java
    /** The most bookings in force at any one moment. */
    public static int maxConcurrent(int[][] bookings) {
        int[][] events = new int[bookings.length * 2][];
        for (int i = 0; i < bookings.length; i++) {
            events[2 * i] = new int[] {bookings[i][0], 1};
            events[2 * i + 1] = new int[] {bookings[i][1], -1};
        }
        Arrays.sort(events, Comparator.<int[]>comparingInt(a -> a[0]).thenComparingInt(a -> a[1]));
        int running = 0;
        int best = 0;
        for (int[] event : events) {
            running += event[1];
            best = Math.max(best, running);
        }
        return best;
    }
```

## On the lesson runs

A calendar holding 10 to 20 and 30 to 40 refuses 15 to 25, accepts 20 to 30, refuses 25 to 35, accepts 0 to 10 and accepts 40 to 50. Three bookings 1 to 3, 2 to 4 and 3 to 5 put two in force at once, three copies of 2 to 4 put three in force, two bookings apart put one in force, and an empty calendar puts none.

## The same count from a tree

The segment tree adds one to every day a booking covers and reads the largest value anywhere:

```java
    /** The most bookings in force at any one moment, read from a range-add tree instead of a sweep. */
    public static int maxConcurrentByTree(int days, int[][] bookings) {
        RangeAddMaxTree tree = new RangeAddMaxTree(days);
        for (int[] booking : bookings) {
            tree.add(booking[0], booking[1] - 1, 1);
        }
        return tree.max();
    }
```

```java
    /** Add a value to every day from left to right, both included. */
    public void add(int left, int right, int value) {
        add(1, 0, size - 1, left, right, value);
    }
```

## What it costs

The map answers one request in the logarithm of the accepted bookings, because a sorted map's neighbour lookups are logarithmic. The sweep costs the sort of two events per booking. The tree costs the logarithm of the days per booking, which is worth it when the days are many and the bookings arrive one at a time.

## What the count does not answer

The count says how many bookings overlap, never whether a particular request fits, and the map answers the request without any count at all. A calendar that must answer both needs both readings, or a tree that carries the count.

![Diagram: calendar booking](../diagrams/16-calendar-booking-problems.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[A booking is a half-open range] --> B[An ordered map keyed by start]
    B[An ordered map keyed by start] --> C[Look at the two neighbours]
    C[Look at the two neighbours] --> D[Free means accept]
    D[Free means accept] --> E[Overlap counts need a sweep]
```

</details>
