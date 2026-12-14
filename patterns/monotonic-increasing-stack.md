# Monotonic Increasing Stack

[Stack](../15-stack/README.md) | [Main lesson](../15-stack/notes/06-next-smaller-element.md) | [Root](../README.md)

## Central idea and why it works

A stack of positions whose values increase from the bottom to the top holds exactly the positions still waiting for a smaller value, with the largest waiter on top. An arriving value answers every waiter it is smaller than, which are the ones on top, and then waits itself.

The order is what makes one comparison enough per pop, and the pops are what maintain the order. Nothing is sorted and nothing is searched.

![Diagram: Values wait in increasing order](diagrams/monotonic-increasing-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values wait in increasing order"]
 A --> B["A smaller value pops them"]
 B --> C["Each position pushed once"]
 C --> D["Popped once at most"]
```

</details>

## Recognition and preconditions

Use this when each position needs the first smaller value or position to one side, or a count that depends on what a value beats.

- The answer depends on the future, so either walk from the side the answer lies on or carry the waiters while walking the other way.
- The comparison is strictly smaller when equal values must not answer each other, which is the usual case.
- Positions answer places, runs or counts answer numbers, and a run is what a count of subarrays needs.
- Each position is pushed once, so the total pops are bounded by the length and the pass is linear.
- A length limit, as in the competitive subsequence, adds a condition on when a pop is still affordable.

## Template implementation

The row's own pass: a stack of positions, a pop for every waiter the arriving value beats, and a push for the arrival.

```java
    public static NsResult stack(int[] a) {
        int n = a.length;
        int[] answers = new int[n];
        Arrays.fill(answers, -1);
        Deque<Integer> waiting = new ArrayDeque<>();
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = 0; i < n; i++) {
            reads++;
            while (!waiting.isEmpty() && a[waiting.peek()] > a[i]) {
                answers[waiting.pop()] = i;
                pops++;
            }
            waiting.push(i);
            pushes++;
        }
        return new NsResult(answers, reads, pushes, pops);
    }
```

## Complexity and when to choose it

One read, one push and at most one pop per position, so the time is the length of the array and the space is the largest number of waiters, which is the length for a rising array.

Choose it when the question is about the first smaller value to the right. Choose the decreasing stack for greater values, a pass from the other side for the previous smaller value, and a stack of runs when the answer counts subarrays rather than reporting positions.

## Where it goes wrong

- Popping with greater than or equal, which answers positions that should stay unanswered.
- Comparing the arriving value with the whole stack instead of the top, which is quadratic.
- Keeping the value when the answer has to say where, or keeping the position when a count of runs is what is needed.
- Popping a waiter that has not been beaten, which leaves the stack out of order and later answers wrong.
- Forgetting the length limit when the answer has to be a fixed size, which is the competitive subsequence's extra rule.
