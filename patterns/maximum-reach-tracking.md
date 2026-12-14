[Patterns](../README.md) | [Repository root](../README.md)

# Maximum Reach Tracking

![Diagram: track the furthest index reachable and walk forward](diagrams/maximum-reach-tracking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[From an index you may land inside a stretch] --> B[Track the furthest index reachable]
  B[Track the furthest index reachable] --> C[Walk forward while the walk stays inside it]
  C[Walk forward while the walk stays inside it] --> D[Stop when it passes the reach]
  D[Stop when it passes the reach] --> E[The last index decides]
```

</details>

## Central idea and why it works

Some questions about a sequence ask whether a position can be reached at all, and the thing being carried is not a path but the furthest point the reading can get to. From an index the reading may land anywhere up to that index plus its reach, so the set of reachable indexes is a stretch that begins at the first. Its end is one number, and one number is all the reading needs.

The walk then reads the array from the front, raising the number with each index it passes, and stops the moment it arrives at an index past the number. Every index inside the stretch is reachable, so its promise is available and reading it can only help; every index outside is unreachable, so nothing it promises is available and the answer is settled. That is why the walk never has to choose a jump: the choice is invisible to the answer.

## Complexity and when to choose it

One pass and one number: the indexes once, no extra space. Choose it whenever a jump can land anywhere inside its range, so that the reachable set stays a stretch. It answers two questions with the same walk, whether a target is reachable and how far the reading gets, and the second is the number itself.

It does not survive a smallest jump length, a blocked position, or any rule that puts holes in the reachable set. Then a flag per index is needed, and the cheapest way to decide each flag is usually a count of reachable positions inside a sliding window, which is the window reading this guide's row pairs with it.

## Template implementation

```java
    /** Walks the array once, keeping the furthest index reachable and stopping when the walk passes it. */
    public static Run canReach(int[] jumps) {
        if (jumps.length <= 1) {
            return new Run(true, 0, 0);
        }
        int last = jumps.length - 1;
        int reach = 0;
        int steps = 0;
        for (int at = 0; at < jumps.length; at++) {
            if (at > reach) {
                return new Run(false, reach, steps);
            }
            steps++;
            int landing = at + jumps[at];
            if (landing > reach) {
                reach = landing;
            }
            if (reach >= last) {
                return new Run(true, reach, steps);
            }
        }
        return new Run(reach >= last, reach, steps);
    }
```

## Pitfalls

- Reading the array to the end when the answer is already settled, in either direction.
- Confusing the furthest reach with the answer. A reach past the last index does not by itself say the last index was reached, and the two readings print different numbers on the same array.
- Forgetting that an index at the edge of the reach is inside it, and an index one past it is not.
- Carrying the single number into a problem with a smallest jump length, where the reachable set has holes.
- Reading only the indexes a chosen path would land on. The walk deliberately reads every index inside the reach, and skipping some of them loses promises the answer needed.

## Where to read next

- [Jump Game I](../21-greedy-algorithms/notes/07-jump-game-i.md)
- [Why one number is enough](../21-greedy-algorithms/explanations/jmp-reach.md)
- [When the reachable set is not a stretch](../21-greedy-algorithms/explanations/jmp-window.md)
- [Jump Game](../21-greedy-algorithms/solutions/jump-game-55.md)
- [Jump Game VII](../21-greedy-algorithms/solutions/jump-game-vii-1871.md)
