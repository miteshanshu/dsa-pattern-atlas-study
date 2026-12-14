# The other three answers

## The busiest moment

The earliest moment at which the largest count is reached is read in the same pass, by recording the moment the count first rises to a new maximum.

```java
    /** The earliest moment at which the most events run at once. */
    public static int maxConcurrentMoment(int[][] events) {
        int best = 0;
        int running = 0;
        int moment = 0;
        for (int[] event : boundaryEvents(events)) {
            running += event[1];
            if (running > best) {
                best = running;
                moment = event[0];
            }
        }
        return moment;
    }
```

## The count at one moment

The count at a named moment is the running count after every event up to that moment, which is the same pass stopped early.

```java
    /** How many events run at one moment. */
    public static int countAt(int[][] events, int moment) {
        int running = 0;
        for (int[] event : boundaryEvents(events)) {
            if (event[0] > moment) {
                break;
            }
            running += event[1];
        }
        return running;
    }
```

## The first moment a target is reached

When a question asks when enough events run at once, the pass can stop at the first count that reaches the target, and report that no such moment exists when the pass ends.

```java
    /** The earliest moment at which at least the target number run at once, or minus one when it never happens. */
    public static int firstMomentReaching(int[][] events, int target) {
        int running = 0;
        for (int[] event : boundaryEvents(events)) {
            running += event[1];
            if (running >= target) {
                return event[0];
            }
        }
        return -1;
    }
```

## Why they never disagree

All four answers come from the same running count, so the busiest moment always carries the maximum, and the first moment a target equal to the maximum is reached is always the busiest moment. The tests check exactly those two facts on two hundred random lists.

## What it costs

Each of the three is one pass, and the profile is one pass plus one step per instant.

![Diagram: the other three answers](../diagrams/cnc-readings.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The maximum] --> B[The earliest moment of it]
    B[The earliest moment of it] --> C[The count at one moment]
    C[The count at one moment] --> D[The first moment a target is reached]
```

</details>
