[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 1815. Maximum Number of Groups Getting Fresh Donuts

Hard. A shop bakes donuts in batches of batchSize and serves a whole batch before the next one, so a group is happy when it arrives as a batch is finished. Each group of size g takes g donuts. The question is the largest number of happy groups over every order in which the groups can be served.

## The examples

- Batch of three with groups one, two, three, four, five, six answers four.
- Batch of four with groups one, three, two, five, two, two, one, six answers four.

## The solution

Only the remainder of each group size by the batch size matters, so count how many groups fall in each remainder. A group whose remainder is zero always finds the counter empty and is happy. Two groups whose remainders add to the batch size make exactly one happy group between them, so pair them greedily, which is always best because a pair of remainders costs nothing. What is left cannot be paired, and that remainder of the problem is searched: place one group of each remaining remainder, count a happy group whenever the running total is divisible by the batch size, and remember the best value of each state so two orders that leave the same counts are only searched once.

## What it costs

The counting is linear in the number of groups. The search runs over the counts of the remainders, which is far smaller than the number of orders, and the memory is one entry per state visited. The statement bounds the batch size at nine and the group count at thirty.

## How it relates to the row

It is bucket assignment where the buckets are batches and the state is a count of remainders rather than a list of bucket sums. The pruning is the lesson's third rule in another form: two states that can only lead to the same future are the same state, so the walk remembers one answer instead of visiting both.

![Diagram: Remainders and memory](../diagrams/bucket-assignment-solution-1815.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count remainders"] --> B["Zero remainder: all happy"]
 B --> C["Pairs that add to a batch"]
 C --> D["Rest: search and remember"]
 D --> E["Same counts, same future"]
```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

Two groups with the same remainder are interchangeable, and a group whose size is a multiple of the batch size is always happy. Count remainders before you search.

</details>

<details>
<summary>Hint 2</summary>

Two remainders that add to the batch size give one happy group between them, and pairing them never costs a happy group later. Take those pairs out before searching.

</details>

<details>
<summary>Hint 3</summary>

What is left is decided by the counts of each remainder and the running total, not by the order. Remember the best answer for each pair of those and the search collapses.

</details>

## The accepted source

The class is kept in the chapter at native/maximum-number-of-groups-getting-fresh-donuts/DonutRemainders.java, and the judge adapter is judge/maximum-number-of-groups-getting-fresh-donuts/Solution.java.

```java
import java.util.HashMap;

class Solution {
    private int batchSize;
    private int[] counts;
    private HashMap<Long, Integer> memo;

    public int maxHappyGroups(int batchSize, int[] groups) {
        this.batchSize = batchSize;
        counts = new int[batchSize];
        for (int size : groups) {
            counts[size % batchSize]++;
        }
        int happy = counts[0];
        for (int i = 1; i * 2 < batchSize; i++) {
            int pairs = Math.min(counts[i], counts[batchSize - i]);
            happy += pairs;
            counts[i] -= pairs;
            counts[batchSize - i] -= pairs;
        }
        if (batchSize % 2 == 0) {
            happy += counts[batchSize / 2] / 2;
            counts[batchSize / 2] %= 2;
        }
        memo = new HashMap<>();
        return happy + best(0);
    }

    private int best(int remainder) {
        long key = encode() * 16L + remainder;
        Integer cached = memo.get(key);
        if (cached != null) {
            return cached;
        }
        int top = 0;
        for (int i = 1; i < batchSize; i++) {
            if (counts[i] == 0) {
                continue;
            }
            counts[i]--;
            int gain = (remainder == 0 ? 1 : 0) + best((remainder + i) % batchSize);
            counts[i]++;
            if (gain > top) {
                top = gain;
            }
        }
        memo.put(key, top);
        return top;
    }

    private long encode() {
        long key = 0L;
        for (int i = 0; i < batchSize; i++) {
            key = key * 31L + counts[i];
        }
        return key;
    }
}
```
