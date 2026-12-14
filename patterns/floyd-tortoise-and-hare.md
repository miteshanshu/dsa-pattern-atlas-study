# Floyd's Tortoise and Hare

[Linked List](../14-linked-list/README.md) | [Main lesson](../14-linked-list/notes/10-detect-cycle.md) | [Root](../README.md)

## Central idea and why it works

Walk a sequence with two references, one taking a single step per round and one taking two. If the sequence ends, the faster reference reaches the end first and the walk stops. If the sequence returns to a state it has already visited, the faster reference enters the repeated part first and then goes round it at twice the speed, so the distance between the two shrinks by one state per round inside a part of fixed size. That distance cannot shrink forever without reaching zero, so the two references stand on the same state. A meeting proves repetition, and running out proves that there is none.

The same two phases answer more than the yes or no. Keeping the meeting state, sending one reference back to the start and advancing both one step at a time brings them together at the first repeated state. Standing on the meeting state and walking round until it returns counts the repeated part. Neither phase needs to mark anything or remember anything.

## Recognition and preconditions

Use it when an input defines a successor, the successor is deterministic, and the walk stays inside a finite set of states. Typical shapes are a chain of nodes whose next references may loop, a number whose next value is a function of its digits, and an array of indices where every value is a legal index.

Three conditions are worth checking before writing the loop.

- The successor is a function: the same state always leads to the same next state. A walk that depends on a counter or on random choice is not covered.
- The state space is finite, so a walk that never ends must repeat. A walk that grows without bound never meets and never ends, and the loop runs forever.
- The walk can be advanced one step and two steps cheaply, and comparing two states is cheap. On a chain this means comparing nodes rather than values, because two nodes can hold the same number and remain different nodes.

The technique answers a question about shape. It does not answer which value repeats in a chain that was given a value twice, unless the chain's shape is the question, and it does not name the first repeat without the second phase.

![Diagram: Tortoise and hare](diagrams/floyd-tortoise-and-hare.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A repeated state"]
 A --> B["Tortoise one step"]
 B --> C["Hare two steps"]
 C --> D["They meet on the loop"]
 D --> E["Walk from head and meet"]
 E --> F["Entry is the repeat"]
```

</details>

## Template implementation

```java
    public static boolean hasCycle(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }
```

The loop tests the fast reference and its next reference before either is followed, which is why a chain of one node makes no step and a chain that ends is never read past its end. Keep the compiled class that owns this method: the template is checked as an exact excerpt of that source, and its meetPoint, cycleStart and cycleLength calls share the same first phase.

## Invariant and proof

Before every round, the fast reference has taken twice as many steps as the slow one, and both started at the same state. Inside a repeated part of size m, let the fast reference be d states ahead of the slow one, counted forward round the part. One round moves the slow reference one state and the fast reference two, so the lead becomes d plus one, read modulo m. Because the step is exactly one and m is fixed, the lead visits every value from zero to m minus one, so it reaches zero and the two references meet.

The second phase's claim is separate. Let the walk reach the repeated part after t steps from the start, and let the meeting happen after k slow steps. Because the fast reference covered twice the distance and both stand on the same state, k is a multiple of m once the tail is accounted for, so a reference walking from the start and a reference walking from the meeting state arrive at the part's first state on the same step. The checked implementation is exercised on a chain of every length from one to twelve with the loop placed at every position, including no loop at all, and against a reference that knows where the loop was placed.

## Detailed dry run

The chain three, one, four, one, five, with the last node pointing back at the second node, walks like this. Both references start on the three. Round one: the tortoise moves to the one, the hare to the four. Round two: the tortoise moves to the four, the hare past the five and round to the one. Round three: the tortoise moves to the second one, a different node from the first one, and the hare moves to the four. Round four: the tortoise moves to the five, the hare from the four to the second one and then to the five. They meet on the five, after four tortoise steps and eight hare steps.

The start phase then puts one reference back on the three and walks both one step at a time: the three and the five are different, the one and the second one are the same node, so the loop starts at the one. Walking round from the meeting state counts four states. On the same chain without a loop the walk stops after two tortoise steps and four hare steps, because the hare leaves the chain.

## Complexity and storage model

Time is linear in the distance walked before the meeting, which is at most the length of the tail plus the length of the repeated part, and the second phase adds one more pass of the same size. Space is two references, whatever the input's size. The alternative forms cost one flag or one set entry per state, and both name the first repeated state without a second phase.

## Failure cases and alternatives

- Comparing values instead of states. Two different nodes holding the same number are not a repeat, and a value comparison reports a loop where there is none.
- Following the fast reference before testing it. A chain of one node then fails on a missing reference instead of answering no.
- Starting the two references on different states. A meeting still happens when there is a loop, but the meeting state and the counts change, and the second phase's arithmetic assumes a common start.
- An unbounded walk. If the successor can grow without limit, no repetition is guaranteed and the walk never stops. The happy number walk escapes this because the square sum of any value below the int limit is small, so the reachable set is finite and small.
- A chain that is being changed by another thread. The walk reads each reference as it follows it, so a concurrent change can turn a straight chain into a loop or the reverse.
- A question the walk cannot answer. Naming the repeated value in an array of duplicates, or the first repeated state without the second phase, needs more than the two-rate walk alone.

## Practice and revision

The chapter's practice route applies this walk to a number sequence in 202 Happy Number, and uses the same habit of marking inside the input for 565 Array Nesting and 645 Set Mismatch. Revision questions worth answering from memory: why the fast reference cannot pass the slow one without meeting it, why the loop tests two references before stepping, what the second phase would return on a chain whose loop starts at its first node, and what the walk costs when the chain is one node long.
