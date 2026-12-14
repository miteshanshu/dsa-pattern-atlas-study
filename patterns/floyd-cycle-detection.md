# Floyd's Cycle Detection

[Linked List](../14-linked-list/README.md) | [Main lesson](../14-linked-list/notes/11-find-cycle-starting-point.md) | [Root](../README.md)

## Central idea and why it works

Two references walk one successor, the slower taking one step and the faster two. If the walk never ends, the faster reference enters the repeated part first and closes on the slower one until they stand on the same state. That meeting is the first phase, and it is the row before this one.

This guide is about the second phase: from the meeting, the repeated part's first state can be found without storage. Put one reference back at the start and leave the other on the meeting state, then advance both one step at a time. They arrive together at the first repeated state.

## Recognition and preconditions

Use the second phase when the first phase has already met, the successor is deterministic, and the question is where the walk starts repeating rather than whether it does. Typical shapes are a chain whose last reference points back into it, an array of indices where each value is a legal index, and a number sequence with a finite reachable set.

- The first phase must have produced a meeting. Without one there is no entry and the call answers nothing.
- The two references move one step each in the second phase. Moving them at different rates breaks the equal distance argument.
- States are compared by identity, not by the value they hold. Two nodes holding the same number are two states.
- The walk must be free of concurrent changes, because the second phase reads references the first phase did not.

![Diagram: Cycle detection](diagrams/floyd-cycle-detection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two rates meet inside"]
 A --> B["Distance to entry is equal"]
 B --> C["Walk from head and meet"]
 C --> D["Entry is the repeated state"]
```

</details>

## Template implementation

```java
    public static Node cycleStart(Node head) {
        Node meet = meetPoint(head);
        if (meet == null) return null;
        Node fromHead = head;
        Node fromMeet = meet;
        while (fromHead != fromMeet) {
            fromHead = fromHead.next;
            fromMeet = fromMeet.next;
        }
        return fromHead;
    }
```

Keep the compiled class that owns this method and its meetPoint helper: the template is checked as an exact excerpt of that source.

## Invariant and proof

Let the tail hold t states before the repeated part and let the part hold m. At the meeting the slow reference has walked t plus r states and the fast one twice that, so t plus r is a multiple of m once the fast reference's extra turns are counted. The meeting state is therefore t steps short of the entry, counted forward round the part, and the start is t steps short of the entry by definition. Walking both one step at a time keeps the distance equal, so both arrive at the entry on step t.

The checked implementation is exercised on a chain of every length from one to twelve with the repeated part at every position, including none, and against a reference that knows where the join was made.

## Detailed dry run

The chain three, two, zero, minus four with the last node pointing at the second node: the first phase meets on the minus four after three tortoise steps and six hare steps. The second phase puts one reference on the three and leaves one on the minus four; one step later they both stand on the two, which is the entry. The second phase's step count is one, the tail's length, and walking round from the meeting state counts three, the part's length.

## Complexity and storage model

Time is the distance to the meeting plus the tail, which is at most the length of the tail plus one turn of the part, and space is two references. Marking states or storing them costs one unit per state and names the entry in a single pass.

## Failure cases and alternatives

- Treating the meeting state as the entry. It is inside the part but usually not its first state.
- Advancing the two references at different rates in the second phase, which breaks the equal distance claim.
- Comparing values instead of states, which reports an entry where two states hold the same number.
- Running the second phase when the first phase never met, where there is nothing to return.
- Using the walk on a successor that can grow without bound, where no meeting is guaranteed.

## Practice and revision

The chapter's practice route applies the cycle structure to 1806 and 2127 and says plainly that neither needs the second phase, because the problems that ask for the entry itself are already used in the repositories. Revision questions: why the two distances are equal, what the second phase returns when the part starts at the first state, how the tail's length is read from the step count, and why a value comparison is not a state comparison.
