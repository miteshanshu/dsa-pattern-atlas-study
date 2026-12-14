# Monotonic Decreasing Stack

[Stack](../15-stack/README.md) | [Main lesson](../15-stack/notes/05-next-greater-element.md) | [Root](../README.md)

## Central idea and why it works

A stack of positions whose values decrease from the bottom to the top holds exactly the positions still waiting for a greater value, with the smallest waiter on top. An arriving value answers every waiter it is greater than, which are the ones on top, and then waits itself.

The order is what makes one comparison enough per pop, and the pops are what maintain the order. Nothing is sorted and nothing is searched.

![Diagram: Values wait in decreasing order](diagrams/monotonic-decreasing-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values wait in decreasing order"]
 A --> B["A greater value pops them"]
 B --> C["Each position is pushed once"]
 C --> D["Popped once at most"]
```

</details>

## Recognition and preconditions

Use this when each position needs the first greater value or position to one side, or a count that depends on what a value beats.

- The answer depends on the future, so either walk from the side the answer lies on, or carry the waiters while walking the other way.
- The comparison has to be strict when equal values must not answer each other, which is most of the time.
- The stack holds positions when the answer is a place, and counts or values when the question is only a number.
- Each position is pushed once, so the total pops are bounded by the length and the pass is linear.

## Template implementation

The row's own pass: a stack of positions, a pop for every waiter the arriving value beats, and a push for the arrival.

```java
    public static NgResult stack(int[] a) {
        int n = a.length;
        int[] answers = new int[n];
        java.util.Arrays.fill(answers, -1);
        Deque<Integer> waiting = new ArrayDeque<>();
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = 0; i < n; i++) {
            reads++;
            while (!waiting.isEmpty() && a[waiting.peek()] < a[i]) {
                answers[waiting.pop()] = i;
                pops++;
            }
            waiting.push(i);
            pushes++;
        }
        return new NgResult(answers, reads, pushes, pops);
    }
```

## Complexity and when to choose it

One read, one push and at most one pop per position, so the time is the length of the array and the space is the largest number of waiters, which is the length for a falling array.

Choose it when the question is about the first greater value to the right. Choose a pass from the other side for the previous greater value, a second stack for the second greater value, and an increasing stack when the question is about smaller values instead.

## Where it goes wrong

- Popping with greater than or equal, which answers positions that should stay unanswered.
- Comparing the arriving value with the whole stack instead of the top, which is quadratic and unnecessary.
- Recording the value instead of the position when the answer has to say where.
- Keeping a waiter that has been answered, which leaves stale positions on the stack.
- Assuming the inner loop makes the pass quadratic, when each pop is paid for by a push.
