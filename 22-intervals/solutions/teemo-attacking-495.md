# 495. Teemo Attacking

![Diagram: counting covered seconds once](../diagrams/isb-solution-495.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Walk the attack times in order] --> B[Each attack covers its own duration]
    B[Each attack covers its own duration] --> C[The next attack cuts it short]
    C[The next attack cuts it short] --> D[Add the smaller of the two]
    D[Add the smaller of the two] --> E[The last attack adds all of it]
```

</details>

## The statement

Attack times in increasing order and a duration. Each attack covers that many seconds from its time, and the answer is the total number of seconds covered at least once.

## Hints

1. Two attacks that land inside the other's stretch overlap, and the overlap is counted once.
2. The stretch of an attack runs from its time to the next attack's time, or the full duration when the next one is further away.
3. The last attack always adds its full duration.

## The solution

```java
    /** Total poisoned time, counting each second once even when the attacks overlap. */
    public static int findPoisonedDuration(int[] timeSeries, int duration) {
        if (timeSeries == null || timeSeries.length == 0 || duration <= 0) {
            return 0;
        }
        int total = 0;
        for (int i = 0; i < timeSeries.length; i++) {
            if (i + 1 < timeSeries.length) {
                total += Math.min(duration, timeSeries[i + 1] - timeSeries[i]);
            } else {
                total += duration;
            }
        }
        return total;
    }
```

## What it costs

One pass over the attack times and two numbers, so the times once and no extra space.

## Why the next attack is the only one that matters

The times are increasing, so an attack can only be cut short by the one that follows it; anything later lands further away and cannot overlap it first. That is why the smaller of the duration and the gap is the whole contribution.

## Where to read next

- [The practice route](../problem-sets/isb-practice.md)
- [The stabbing rule](../explanations/isb-points.md)
