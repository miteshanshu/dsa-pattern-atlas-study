[Linked List](../README.md) | [Repository root](../../README.md)

# 1560 Most Visited Sector in a Circular Track

## What the problem asks

A circular track has n sectors numbered one to n. A marathon runs m rounds, and each round starts at one sector and ends at another, walking in ascending order and wrapping past n. The answer is the sectors visited the most times, in ascending order. The official statement is at https://leetcode.com/problems/most-visited-sector-in-a-circular-track/ and the method name mostVisited is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The walk never goes backwards, so a round from one sector to another passes through every sector between them, wrapping at n.

</details>

<details>
<summary>Hint two</summary>

A count array of n plus one entries can hold the visits, and the next sector after n is one.

</details>

<details>
<summary>Hint three</summary>

Only the sectors that end a round and the ones passed through need counting, and the answer is every sector whose count equals the largest count, read in ascending order.

</details>

## The approach

One count array holds the visits. The first sector is counted once, then each round walks from its start to its end one sector at a time, counting every sector it lands on, wrapping from n to one. The largest count is found in a second pass and every sector holding it is collected in ascending order.

![Diagram: Step round the ring](../diagrams/rt-solution-1560.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count each sector"]
 A --> B["Step round the ring"]
 B --> C["Wrap after n"]
 C --> D["Answer the highest"]
```

</details>

## The code

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> mostVisited(int n, int[] rounds) {
        int[] visits = new int[n + 1];
        visits[rounds[0]]++;
        for (int i = 1; i < rounds.length; i++) {
            int sector = rounds[i - 1];
            while (sector != rounds[i]) {
                sector = sector % n + 1;
                visits[sector]++;
            }
        }
        int best = 0;
        for (int sector = 1; sector <= n; sector++) {
            best = Math.max(best, visits[sector]);
        }
        List<Integer> answer = new ArrayList<>();
        for (int sector = 1; sector <= n; sector++) {
            if (visits[sector] == best) {
                answer.add(sector);
            }
        }
        return answer;
    }
}
```

## Cost

The walk visits at most m times n sectors, which the constraints bound at a hundred rounds of a hundred sectors, so the time is small and the count array is the only extra space. The answer is collected in ascending order, so no sort is needed.

## What the tests check

All three official examples, a single round in each direction, and two hundred random marathons against an independent shortcut: the answer is the sectors from the first round's start to the last round's end, wrapping, because every other sector is passed through one time fewer.

## Where it fits the row

This is the row's ring without the cut. The row closes a chain into a ring so that walking past the end arrives at the head; here the ring is given, and walking past sector n arrives at sector one. What the row adds is the decision about where to open the ring again, which this problem never has to make.
