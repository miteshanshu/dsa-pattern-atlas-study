[Queue](../README.md) | [Repository root](../../README.md)

# 752. Open the Lock

## What the problem asks

Four wheels start at `0000`, each turn moves one wheel one slot with wrapping, some codes are dead ends, and the question is the fewest turns to reach the target, or `-1` when it cannot be reached.

The official contract is at https://leetcode.com/problems/open-the-lock/ and its examples answer `6` for the target `0202` with five dead ends, `1` for `0009`, and `-1` when every neighbour of `8888` is blocked.

## Three hints, in order

- The states one turn away from a code are its four wheels each turned up and down, so the codes form a graph to walk breadth-first.
- Walk it one level at a time, with a line for the current level and a set of codes already seen, because the same code is reached from several directions.
- A dead end is never entered, and a dead end at the start means the lock never turns at all.

## The solution

```java
    public int openLock(String[] deadends, String target) {
        Set<String> blocked = new HashSet<>();
        for (String dead : deadends) {
            blocked.add(dead);
        }
        if (blocked.contains("0000")) {
            return -1;
        }
        Set<String> seen = new HashSet<>();
        Deque<String> line = new ArrayDeque<>();
        seen.add("0000");
        line.add("0000");
        int turns = 0;
        while (!line.isEmpty()) {
            int width = line.size();
            for (int i = 0; i < width; i++) {
                String state = line.poll();
                if (state.equals(target)) {
                    return turns;
                }
                for (int wheel = 0; wheel < 4; wheel++) {
                    for (int step = -1; step <= 1; step += 2) {
                        String next = turn(state, wheel, step);
                        if (blocked.contains(next) || !seen.add(next)) {
                            continue;
                        }
                        line.add(next);
                    }
                }
            }
            turns++;
        }
        return -1;
    }
```

The width is read before the level is processed, so every code in one level is handled before the turn count rises. The seen set is filled as codes are added, which keeps a code from being queued twice.

## What it costs

- At most ten thousand codes, so linear in the number of states.
- Eight neighbours per code, so eight constant checks each.
- A set holding every visited code, so linear space.

## What the tests check

- All three official examples, the blocked start, and the target that is already open.
- Forty random dead-end sets, each compared against a separate level-by-level walk.


![Diagram: turn one wheel each way](../diagrams/gb-solution-752.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start at 0000"]
 A --> B["Turn one wheel each way"]
 B --> C["Count the turns"]
```

</details>
