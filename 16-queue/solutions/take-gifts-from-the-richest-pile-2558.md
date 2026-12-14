[Queue](../README.md) | [Repository root](../../README.md)

# 2558. Take Gifts From the Richest Pile

## What the problem asks

Every second the pile with the most gifts is chosen and replaced by the floor of its square root. After `k` seconds, answer how many gifts remain in all the piles together.

The official contract is at https://leetcode.com/problems/take-gifts-from-the-richest-pile/ and its examples answer `29` for `25`, `64`, `9`, `4`, `100` with four seconds, and `4` for four piles of one with four seconds.

## Three hints, in order

- The largest pile is wanted at every step, so a container that answers its extreme value in constant time is the one to use.
- The largest value is the root of a max heap, and the replacement is smaller than what it replaces.
- The total is summed at the end rather than tracked during the loop, because every second changes one pile by an amount that is not known until the root is read.

## The solution

```java
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> piles = new PriorityQueue<>(Collections.reverseOrder());
        for (int gift : gifts) {
            piles.add(gift);
        }
        for (int second = 0; second < k; second++) {
            if (piles.isEmpty()) {
                break;
            }
            int largest = piles.poll();
            piles.add((int) Math.sqrt(largest));
        }
        long total = 0;
        while (!piles.isEmpty()) {
            total += piles.poll();
        }
        return total;
    }
```

The heap is built from the whole array, so its root is the largest pile before the first second starts. Each second polls that root, replaces it with its square root and offers the replacement back, which is one poll and one offer. The total is a long, because a pile of a thousand squared is a million and the sum of a thousand such piles does not fit in an int.

## What it costs

- Building the heap is one offer per pile, each costing at most the height of the tree.
- Each second is one poll and one offer, so the whole run is `k` pairs of logarithmic calls.
- The heap holds one entry per pile, and no array is copied.

## What the tests check

- Both official examples.
- A hundred and fifty random arrays of up to six piles with up to nine seconds, each compared against a slow simulation that scans for the largest pile every second.


![Diagram: a max heap of piles](../diagrams/hp-solution-2558.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keep a max heap of piles"]
 A --> B["Each second replaces the root"]
 B --> C["Sum what is left"]
```

</details>
