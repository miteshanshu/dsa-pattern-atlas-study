[Queue](../README.md) | [Repository root](../../README.md)

# 1642. Furthest Building You Can Reach

## What the problem asks

Buildings stand in a line. Going up costs either bricks or one ladder, and going down costs nothing. With a fixed number of bricks and ladders, answer the index of the furthest building the walk reaches.

The official contract is at https://leetcode.com/problems/furthest-building-you-can-reach/ and its examples answer `4`, `7` and `3`.

## Three hints, in order

- A drop costs nothing, so only the climbs are decisions.
- A ladder is worth spending on a large climb, and bricks on a small one, so the climbs already paid with ladders should be the largest ones seen so far.
- The cheapest way to keep the largest climbs is a min heap of the climbs that the ladders pay for, with its size capped at the number of ladders.

## The solution

```java
    public int furthestBuilding(int[] heights, int bricks, int ladders) {
        PriorityQueue<Integer> laddersUsed = new PriorityQueue<>();
        for (int i = 0; i + 1 < heights.length; i++) {
            int climb = heights[i + 1] - heights[i];
            if (climb <= 0) {
                continue;
            }
            laddersUsed.add(climb);
            if (laddersUsed.size() > ladders) {
                bricks -= laddersUsed.poll();
            }
            if (bricks < 0) {
                return i;
            }
        }
        return heights.length - 1;
    }
```

Every climb goes into the heap first, and the heap is then cut back to the ladder count by handing its smallest climb to the bricks. That single step is the greedy choice: the ladders keep the largest climbs seen so far, and the bricks pay the smallest. When the bricks go negative, the next building is out of reach, and the index before it is the answer.

## What it costs

- Each climb is one offer and at most one poll, so the whole walk is logarithmic per climb.
- The heap holds at most one entry per ladder.
- Nothing is sorted and no prefix is recomputed.

## What the tests check

- All three official examples.
- A hundred and fifty random height arrays of up to eight buildings with random bricks and up to two ladders, each compared against a budget check that sorts every prefix and pays all but the largest climbs with bricks.


![Diagram: a min heap of ladder climbs](../diagrams/hp-solution-1642.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keep a min heap of ladder climbs"]
 A --> B["Pay the smallest with bricks"]
 B --> C["Stop when bricks run out"]
```

</details>
