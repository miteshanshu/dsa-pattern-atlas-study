# Recursive State Reduction

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Describe the task as a state, such as a count and the roles of some parts. Find a smaller state of the same form from which the answer to the state is made. A call solves the state by calling for the smaller states, and a base case answers the smallest state without a call. In Tower of Hanoi the state is the number of disks and the roles of the three pegs, and a state with `n` disks is made from two states with `n - 1` disks and one move between them. The roles change between the two calls, and that is what makes each call a task of the same form. Correctness follows by induction on the size: the base case is right, and if the smaller states are right, the answer built from them is right.

## Recognition clues, uses and preconditions

Choose this when a statement can be said again for a smaller input with one or two parameters changed, such as which part plays which role, or which direction a pass runs. Clues are a count that doubles, halves or drops by one, a puzzle with parts that swap roles, and a position in a structure built by copying. The preconditions are that the smaller state really has the same form, that every call has the information to build the smaller state, and that the size reaches the base case. Without a change in the parameters the call is plain recursion on a smaller size, which the [recursive reduction guide](recursive-reduction.md) covers.

## Implementation contract

The template lists the moves of a Tower of Hanoi for 0 to 20 disks in the order of the calls, each as the disk and the two pegs, and counts the moves for 0 to 62 disks. It rejects a disk count outside the range and pegs that are not different with an `IllegalArgumentException`. It keeps no board, and the tests replay every move on a board to check it.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.List;

/** Template: recursive state reduction. The state is the number of disks and the roles of the three pegs. A call for n disks makes two calls for n - 1 disks with the roles changed, and makes one move between them. */
public final class RecursiveStateReductionTemplate {
    /** The most disks accepted for a move list, so the 2^n - 1 moves stay small. */
    public static final int MAX_DISKS = 20;

    private RecursiveStateReductionTemplate() { }

    /** Every move, as "disk from>to", in the order the calls make them. */
    public static List<String> moves(int disks, char from, char to, char via) {
        if (disks < 0 || disks > MAX_DISKS) throw new IllegalArgumentException("disks out of range: " + disks);
        if (from == to || from == via || to == via) throw new IllegalArgumentException("pegs must differ");
        List<String> out = new ArrayList<>();
        move(disks, from, to, via, out);
        return out;
    }

    private static void move(int n, char from, char to, char via, List<String> out) {
        if (n == 0) return;
        move(n - 1, from, via, to, out);
        out.add(n + " " + from + ">" + to);
        move(n - 1, via, to, from, out);
    }

    /** The fewest moves, 2^n - 1, for up to 62 disks. */
    public static long moveCount(int disks) {
        if (disks < 0 || disks > 62) throw new IllegalArgumentException("disks out of range: " + disks);
        return (1L << disks) - 1;
    }
}
```

## Cost and limits

`n` disks make `2^n - 1` moves and `2^(n + 1) - 1` calls, so 7 and 15 for 3 disks, and 1048575 and 2097151 for 20. The stack is at most `n + 1` calls deep, and the list of moves is the large part. A reduction that makes one call, as in problems 3304, 390 and 3307 of the practice set, makes about `log n` calls and is as deep.

![Diagram: the pattern](../12-recursion/diagrams/recursive-state-reduction-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Say the task as a state"] --> B
 B["Find a smaller state, roles changed"] --> C
 C["Call for each smaller state"] --> D
 D["Build the answer from the answers"] --> E
 E["The base case needs no call"]
```

</details>

## Where it is used

The lesson [Tower of Hanoi](../12-recursion/notes/13-tower-of-hanoi.md) walks the proof, the contract and the mistakes. Problems 3304, 390 and 3307 practice the shape of the reduction with one call each. The guides [Recursive reduction](recursive-reduction.md) and [Halving the search space](halving-search-space.md) treat the nearest forms, where only the size changes.
