# 874 Walking Robot Simulation: exact obstacle coordinates

[Hashing](../README.md) | [Repository](../../README.md)

The [official description](https://leetcode.com/problems/walking-robot-simulation/description/) is Medium. Start at (0,0), facing north. Command-1 turns right,-2 turns left, and 1..9 moves forward one unit at a time. A blocked next cell ends that movement command, not the whole simulation. Return the largest squared distance reached.

The official domain has at most 10000 commands and 10000 obstacles, obstacle coordinates within [-30000,30000], and an answer below 2^31. An obstacle at the origin does not prevent starting there, but prevents entering it again. Read [exact packing](../patterns/pair-state-encoding.md) and [representation choices](../comparisons/records-packing-fingerprints.md).

![Diagram: 874 Walking Robot Simulation: exact obstacle coordinates](../diagrams/robot-874.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Forward command] --> B[Compute next unit cell]
 B --> C{Blocked packed cell?}
 C -->|yes| D[End this move only]
 C -->|no| E[Enter cell and update best]
 E --> F{More steps?}
 F -->|yes| B
 F -->|no| G[Read next command]
```

</details>

[Editable source](../diagrams/robot-874.mmd).

## Baseline and reason to encode

Scan every obstacle before each attempted unit step. With O obstacles and S attempted steps, this costs O(commands+S*O) time, O(1) extra state beyond input. It is the independent test oracle. Direction changes use rotated heading vectors there rather than the production direction index.

An exact set of coordinate pairs replaces the repeated obstacle scan. Coordinates remain ordered. The key for (2,4) must differ from (4,2). Save the upper 32 bits of x and masked lower 32 bits of y. The inverse proof in the encoding guide covers every signed int pair; there is no guessed coordinate multiplier.

## Simulation invariant

At each command boundary, x, y is the robot's last permitted cell and direction is its current heading. A turn changes only direction. For movement, compute the next cell, test membership, and update x, y only if unblocked. If blocked, break only the unit-step loop. The next command still executes.

Check the starting best distance 0. After every successful unit step, update the maximum. This directly checks every visited point. It is safe without relying on a separate argument about segment endpoints. Checking an obstacle only at the command destination could jump over a blocker.

## Complete native Java 17

```java
class Solution {
    public int robotSim(int[] commands, int[][] obstacles) {
        java.util.Set<Long> blocked = new java.util.HashSet<>();
        for (int[] p : obstacles) blocked.add(key(p[0],p[1]));
        int[] dx = {0,1,0,-1}, dy = {1,0,-1,0};
        int direction = 0, x = 0, y = 0;
        long best = 0;
        for (int command : commands) {
            if (command == -1) direction = (direction+1)%4;
            else if (command == -2) direction = (direction+3)%4;
            else for (int step = 0; step < command; step++) {
                int nx = x+dx[direction], ny = y+dy[direction];
                if (blocked.contains(key(nx,ny))) break;
                x = nx; y = ny;
                best = Math.max(best,(long)x*x+(long)y*y);
            }
        }
        return Math.toIntExact(best);
    }
    private static long key(int x, int y) { return ((long)x << 32) | (y & 0xffff_ffffL); }
}
```

The [ordinary judge class](../judge/robot-874/Solution.java) and [exact adapter](../src/main/java/atlas/hashing/adapters/custom/Robot874.java) keep all state local. This implementation assumes official valid commands and row shapes, rather than inventing behavior for invalid commands.

## Dry run with a blocker

Commands [4,-1,4,-2,4], obstacle (2,4). Move north to (0,4), best 16. Turn east. First step reaches (1,4), best 17. Next cell (2,4) is blocked, so stay (1,4) and stop this move. Turn north. Four steps reach (1,8), best 65.

For [6,-1,-1,6] with obstacle (0,0), moving north reaches (0,6). Two right turns face south. Five allowed steps return to (0,1); the next step into the origin is blocked. Best remains 36. No special removal of the origin obstacle is needed because the algorithm checks destinations, not the initial cell.

## Bounds and cost

Total allowed forward units are at most 90000. Thus x and y and their one-step candidates fit int in this official workflow. Cast before squaring: `(long)x*x+(long)y*y`. The long intermediate safely handles these bounded coordinates; the official answer guarantee makes Math.toIntExact appropriate. Arbitrary int-coordinate squares can exceed signed long when added, so this is not a general unrestricted distance API.

With M commands, O obstacles and S attempted unit steps, expected time is O(O+M+S), assuming adequate set dispersion, and storage O(O). Since every forward command requests at most 9 steps, S<=9 M, so expected O(O+M) here. Without that command bound, a claim independent of movement length would be false. Hash-table worst-case costs are not assumed constant for adversarial distributions.

## Failure checks and revision

Do not use x*constant+y without a range proof. Do not shift an int by 32 before widening. Mask negative y before OR. Left turn is (direction+3)%4 with directions north, east, south, west. A break must not exit the command loop. Keep a long intermediate even though the official return is int.

Tests compare 3000 random command/obstacle cases with linear membership search, repeat calls and input snapshots. Boundary checks include 46340 northward distance with square 2147395600 and the origin obstacle. Local tests are not online acceptance.

What information does a coordinate key retain? Why are unordered pairs wrong here? Why does origin handling work without a special branch? How would huge movement commands change the algorithm? See the [practice route](../problem-sets/custom-key-practice.md) and compare [normalized directions](line-149.md), which intentionally forget magnitude and orientation.
