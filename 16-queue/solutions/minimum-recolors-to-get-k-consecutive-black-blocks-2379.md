[Queue](../README.md) | [Repository root](../../README.md)

# 2379. Minimum Recolors to Get K Consecutive Black Blocks

## What the problem asks

A row of black and white blocks is given, and white blocks may be recolored one at a time. The question is the fewest recolors that leave `k` black blocks in a row.

The official contract is at https://leetcode.com/problems/minimum-recolors-to-get-k-consecutive-black-blocks/ and its examples answer `3` and `0`.

## Three hints, in order

- The `k` black blocks have to come from some window of `k` positions in the row.
- Recoloring that window costs exactly the number of white blocks inside it.
- So the answer is the smallest white count over every window of `k`.

## The solution

```java
    public int minimumRecolors(String blocks, int k) {
        int white = 0;
        for (int i = 0; i < k; i++) {
            if (blocks.charAt(i) == 'W') {
                white++;
            }
        }
        int best = white;
        for (int start = k; start < blocks.length(); start++) {
            if (blocks.charAt(start - k) == 'W') {
                white--;
            }
            if (blocks.charAt(start) == 'W') {
                white++;
            }
            best = Math.min(best, white);
        }
        return best;
    }
```

The first window is counted directly, and every later window is the previous one with one block removed at the back and one added at the front.

## What it costs

- One pass over the row, so linear in its length.
- One counter for the window's white blocks.
- No second scan of any window, which is what keeps it linear.

## What the tests check

- Both official examples.
- A single block, a row that is already black, a row where every block is white, and an alternating row.


![Diagram: count, slide, keep the fewest](../diagrams/sw-min-solution-2379.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count white blocks"]
 A --> B["Slide the window"]
 B --> C["Keep the fewest"]
```

</details>
