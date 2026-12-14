[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 841. Keys and Rooms

Medium. Every room is locked except room zero, and each room holds keys to other rooms. The answer is whether every room can be opened.

## The solution

Room zero is seen. The walk takes a room, looks at each key it holds and opens the room the key names if it has not been opened, marking it before the walk enters it. When the walk ends, every room that was marked is reachable, and the answer is whether all of them are.

The mark goes on before the walk and not after, which is the difference between a graph walk and a tree walk. A room can be named by several keys, so the check has to happen at the door.

## What it costs

Each room is entered once and its keys are read once, so the work is the number of rooms plus the number of keys and the memory is one boolean per room plus the recursion, whose depth is at most the number of rooms.

## How it relates to the row

The row's visited matrix answers the same question inside the maze: which cells can be reached. Here there is nothing to undo, because the walk never needs a second path to the same room. The lesson's undo exists for the question of how many paths there are, not for whether one exists.

![Diagram: Keys and rooms](../diagrams/rat-in-a-maze-solution-841.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Open room zero"] --> B["Read its keys"]
 B --> C["Open an unopened room"]
 C --> D["Mark it before entering"]
 D --> E["Count the rooms opened"]
```

</details>

## The accepted source

```java
import java.util.List;

class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] seen = new boolean[rooms.size()];
        seen[0] = true;
        walk(rooms, 0, seen);
        for (boolean room : seen) {
            if (!room) {
                return false;
            }
        }
        return true;
    }

    private void walk(List<List<Integer>> rooms, int room, boolean[] seen) {
        for (int key : rooms.get(room)) {
            if (!seen[key]) {
                seen[key] = true;
                walk(rooms, key, seen);
            }
        }
    }
}
```
