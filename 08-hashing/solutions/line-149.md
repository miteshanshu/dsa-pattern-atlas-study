# 149 Max Points on a Line: canonical direction per anchor

[Hashing](../README.md) | [Repository](../../README.md)

The [official problem](https://leetcode.com/problems/max-points-on-a-line/) is Hard. Find the maximum number of points on one straight line. It has 1..300 unique points with coordinates in[-10000,10000]. It does not ask for approximate visual alignment.

Read [composite normalization](../patterns/composite-key-equality.md). The important key is an exact unoriented direction relative to one anchor. Equal directions at different anchors do not automatically describe one global line.

![Diagram: 149 Max Points on a Line: canonical direction per anchor](../diagrams/line-149.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Choose one anchor] --> B[Read later point]
 B --> C{Zero displacement?}
 C -->|yes| D[Count duplicate copy]
 C -->|no| E[Reduce dy,dx by gcd]
 E --> F[Fix one sign convention]
 F --> G[Count direction for this anchor]
 G --> H[Best group plus duplicate copies]
```

</details>

[Editable source](../diagrams/line-149.mmd).

## Baseline

Choose each pair of distinct coordinates, then test every point for collinearity by cross products. This is O(n cubed) tests and O(1) auxiliary scalar state in the official bounded domain. The independent local oracle uses BigInteger cross products because extension tests include full int extremes, where products of differences can overflow long.

## Group from one anchor

For anchor i and later point j, compute dx=xj-xi and dy=yj-yi in long, widening before subtraction. Reduce both by gcd(abs(dx), abs(dy)). Flip both signs if dx<0, or if dx=0 and dy<0. Then vertical directions become (1,0), horizontal directions (0,1), and opposite rays on the same line share a key.

For fixed anchor, equal normalized directions mean proportional displacement vectors, so those points lie on the same line through that anchor. Conversely, collinear nonduplicate points produce the same canonical direction. Count each direction, add the anchor, and keep the largest.

Why inspect only j>i? Every optimal line has a smallest input index. At that anchor, all other points on the line are later, so its full size is counted. Other anchors may see a subset, but cannot erase that maximum. Rebuild the map for every anchor; keeping counts between anchors mixes different lines.

The code also supports duplicate coordinates as a local extension. Zero displacement has no direction, so count duplicate copies separately in same. They belong to every direction through the anchor. After scanning later points, add same to the largest direction count. The official statement itself promises uniqueness.

## Complete native Java 17

```java
class Solution {
    public int maxPoints(int[][] points) {
        int best = 0;
        for (int i = 0; i < points.length; i++) {
            java.util.Map<Direction,Integer> count = new java.util.HashMap<>();
            int same = 1, largest = 0;
            for (int j = i+1; j < points.length; j++) {
                long dx = (long)points[j][0]-points[i][0];
                long dy = (long)points[j][1]-points[i][1];
                if (dx == 0 && dy == 0) { same++; continue; }
                long g = gcd(Math.abs(dx),Math.abs(dy)); dx /= g; dy /= g;
                if (dx < 0 || (dx == 0 && dy < 0)) { dx = -dx; dy = -dy; }
                Direction key = new Direction(dy,dx);
                int total = count.getOrDefault(key,0)+1;
                count.put(key,total); largest = Math.max(largest,total);
            }
            best = Math.max(best,same+largest);
        }
        return best;
    }
    private static long gcd(long a, long b) {
        while (b != 0) { long next = a%b; a = b; b = next; }
        return a;
    }
    private record Direction(long dy, long dx) { }
}
```

The [native judge file](../judge/line-149/Solution.java) and [exact adapter](../src/main/java/atlas/hashing/adapters/custom/Line149.java) use local maps and no global answer state. A record of two reduced longs is exact; its possibly colliding hash does not replace equality.

## Dry run

At anchor (1,1), points (3,2) and (5,3) give (dy, dx)=(1,2) and (2,4). Gcd reduction makes both (1,2), so that line currently has 3 points including the anchor. Point (-1,0) gives (-1,-2), then sign fixing also gives (1,2), raising the count to 4. Point (1,9) gives vertical (1,0) and belongs to another group.

For the official six-point example, the four input points (3,2),(4,1),(2,3),(1,4) all satisfy x+y=5. They form the best group of 4.

## Cost and arithmetic

There are O(n squared) anchor-point pairs. Each gcd takes O(log D) remainder steps for coordinate-difference magnitude D. Hash operations have expected constant-time behavior under adequate dispersion. Expected time is O(n squared log D), or expected O(n squared) when the fixed bounded numeric domain is treated as constant cost. One anchor map retains O(n) directions. The input is not sorted or mutated.

With full int-coordinate extensions, a difference magnitude is at most 4294967295, so long subtraction and abs are safe. No production cross product is needed. This avoids a product that could overflow long. It does not make arbitrary long-coordinate subtraction or Math.abs(Long.MIN_VALUE) safe.

## Mistakes and revision

A floating slope can round ratios and needs special vertical handling. Reducing without a sign convention splits opposite rays. Dividing before handling dx=dy=0 causes zero-gcd trouble. Adding only 1 ignores duplicate copies in the extension. Normalizing just the slope globally merges parallel lines.

Tests compare 3000 small random point sets with exact BigInteger cross products, including duplicates, repeated calls and no mutation. They also check 300 collinear points, full-int extremes and the official example. Empty input returns 0 as an extension. Null/malformed rows are outside the native official contract. No online verdict is claimed.

Why can later-index-only counting still find the optimum? Why are opposite rays equivalent here but not in a robot heading? Why does a direction key need a fresh map per anchor? The [practice route](../problem-sets/custom-key-practice.md) lets me work through these before seeing the implementation.
