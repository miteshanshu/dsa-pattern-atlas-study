[Queue](../README.md) | [Repository root](../../README.md)

# 853. Car Fleet

## What the problem asks

Cars sit at starting miles on a road to a target, each with its own speed, and no car can pass another. The question is how many groups arrive at the target together.

The official contract is at https://leetcode.com/problems/car-fleet/ and its examples answer `3`, `1` and `1`.

## Three hints, in order

- A car can only be blocked by a car in front of it, so the cars have to be visited from the target backwards.
- A car that would arrive no later than the group ahead of it is part of that group, because it catches up.
- So the answer is the number of cars whose arrival time is later than the slowest group ahead of them.

## The solution

```java
    public int carFleet(int target, int[] position, int[] speed) {
        int count = position.length;
        Integer[] order = new Integer[count];
        for (int i = 0; i < count; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> position[b] - position[a]);
        int fleets = 0;
        double slowest = 0.0;
        for (int i : order) {
            double arrival = (double) (target - position[i]) / speed[i];
            if (arrival > slowest) {
                fleets++;
                slowest = arrival;
            }
        }
        return fleets;
    }
```

The slowest arrival time seen so far is the group in front, so one number replaces a stack of groups. A car that arrives later than that number cannot catch it and starts a group of its own.

## What it costs

- One sort of the cars, which dominates the cost.
- One pass over the cars after the sort.
- A double per car, so constant extra space beyond the order array.

## What the tests check

- All three official examples.
- A car that catches up and a car that does not, on the same two starting miles.
- A single car.


![Diagram: sort, compare, count](../diagrams/sw-solution-853.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort by position"]
 A --> B["Compare arrival times"]
 B --> C["Count the new fleets"]
```

</details>
