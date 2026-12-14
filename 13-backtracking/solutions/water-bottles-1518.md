# 1518 Water Bottles

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

You start with numBottles full bottles of water. You may trade numExchange empty bottles for one full bottle. Return the number of bottles you can drink. The limits are 1 to 100 bottles and an exchange of 2 to 100.

![Diagram: Water bottles](../diagrams/combination-sum-solution-1518.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Full bottles"] --> B
 B["Drink them all"] --> C
 C["Add the empties"] --> D
 D["Trade while possible"] --> E
 E["New full bottles"] --> F
 F["Repeat until none left"]
```

</details>

## Approach

Keep three numbers: how many bottles have been drunk, how many are full, and how many are empty. Drink every full bottle, which moves them to the empty pile, then trade as many groups of numExchange empties as the pile allows. The trade gives full bottles and leaves the remainder empty. Repeat while there is a full bottle.

```java
/** Exact judge adapter for LeetCode 1518. */
class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int drunk = 0;
        int full = numBottles;
        int empty = 0;
        while (full > 0) {
            drunk += full;
            empty += full;
            full = empty / numExchange;
            empty = empty % numExchange;
        }
        return drunk;
    }
}
```

## Why it is correct

Every bottle that becomes full is drunk exactly once, because the loop drinks all the full bottles before it trades. The empties are the only thing that is traded, and a trade is only made when the pile holds at least numExchange of them, so no bottle is drunk twice and none is skipped. The loop ends when no full bottle is left, and at that point no trade is possible either, because a trade needs empties and every empty came from a bottle that was drunk. So the count is the number of bottles the process can produce.

## Cost

Each pass of the loop drinks at least one bottle and trades away at least numExchange empties, and every trade adds one bottle for numExchange empties, so the total number of bottles is at most the starting bottles times numExchange divided by numExchange minus one, and the loop runs once per trade. The space is three integers.

## Edges

A bottle count of 1 with any exchange gives 1, because one empty bottle is never enough for a trade. An exchange of 2 is the most generous trade, and 9 bottles with an exchange of 3 gives 13, as the first official example says. 15 bottles with an exchange of 4 gives 19, as the second says.

## What is checked

The tests compare the class against the two official examples and against a literal simulation that drinks one bottle at a time and trades one group at a time, on 200 random cases inside the limits. No online judge verdict is claimed.
