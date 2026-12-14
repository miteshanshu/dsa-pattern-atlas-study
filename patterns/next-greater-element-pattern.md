# Next Greater Element Pattern

[Stack](../15-stack/README.md) | [Main lesson](../15-stack/notes/10-daily-temperatures.md) | [Root](../README.md)

## Central idea and why it works

A stack of positions whose values decrease from the bottom to the top holds exactly the positions still waiting for a greater value, with the smallest waiter on top. An arriving value answers every waiter it beats, which are the ones on top, and then waits itself.

The order is what makes one comparison enough per pop, and the pops are what maintain the order. Nothing is sorted and nothing is searched. What changes from row to row is only the payload: a position answers where, a distance answers how long, and a count answers how many subarrays the position owns.

![Diagram: A boundary to the right](diagrams/next-greater-element-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A boundary to the right"]
 A --> B["Keep the waiters"]
 B --> C["A warmer day pops"]
 C --> D["The distance is the answer"]
```

</details>

## Complexity and when to choose it

One read, one push and at most one pop per position, so the time is the length of the array and the space is the largest number of waiters, which is the length for a falling array.

Choose it when the question is about the first greater value to the right and the answer is a position, a distance or a count. Choose the increasing stack for smaller values, a pass from the other side for the previous greater value, and a stack of pairs when the answer is how far back a value reaches.

## Template implementation

```java
    public static TempResult stack(int[] temperatures) {
        int n = temperatures.length;
        int[] waits = new int[n];
        Deque<Integer> waiting = new ArrayDeque<>();
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = 0; i < n; i++) {
            reads++;
            while (!waiting.isEmpty() && temperatures[waiting.peek()] < temperatures[i]) {
                int day = waiting.pop();
                waits[day] = i - day;
                pops++;
            }
            waiting.push(i);
            pushes++;
        }
        return new TempResult(waits, reads, pushes, pops);
    }
```

## Where it goes wrong

- Popping with greater than or equal when the question asks for a strictly greater value, which answers an equal position that should keep waiting.
- Comparing the arriving value with the whole stack instead of the top, which is quadratic.
- Keeping the position when the answer is a distance and never converting it, which reports an index where a wait was asked for.
- Answering a waiter that was popped but not beaten, which leaves the stack out of order and later answers wrong.
- Reading the answer after the push instead of at the pop, which loses the day that was just beaten.

