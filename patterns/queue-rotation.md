[Patterns](../README.md) | [Repository root](../README.md)

# Queue Rotation

## Central idea and why it works

A queue gives out the value that went in first, and a stack gives out the value that went in last. When only queue operations are allowed, the newest value sits at the back where nothing can take it, so it has to be brought to the front before it can leave.

Rotation is that move: take the value at the front and put it at the back, once per place. Each rotation shifts the line by one and keeps the relative order of everything else, so `n - 1` rotations bring the last value to the front with the rest still in order behind it.

The rules:

- Rotate `n - 1` times, never `n`, so the value you want is at the front when you stop.
- Rotate before every removal, because a push has put a newer value at the back since the last one.
- Put the value back after a read, so a peek leaves the structure unchanged.
- Decide once whether the ordering work happens at push time or at removal time, and keep it there.

## Complexity and when to choose it

Rotation costs one move per place shifted, so a removal after `n` values costs `n - 1` moves and the total for a run of removals is quadratic in the number of values. A push is a single enqueue when the cost is paid at removal time.

Choose it when only queue operations are available, when the cost can be placed on the rarer operation, or when a fixed order has to be applied to a sequence by walking a line of positions, as in a card reveal. Choose a stack or a deque when the language allows one, since both give the newest value without any moving.

## Template implementation

The row's engine: a pop that rotates the queue until the newest value reaches the front, then removes it.

```java
    public int pop() {
        if (queue.isEmpty()) {
            throw new IllegalStateException("pop on an empty stack");
        }
        rotate(queue.size() - 1);
        pops++;
        return queue.removeFirst();
    }
```

## Where it goes wrong

- Rotating `n` times, which restores the original order and returns the oldest value.
- Rotating only once, which works for two values and fails for three.
- Reading with a rotation but not putting the value back, which turns a read into a removal.
- Paying the cost at both ends, rotating on push and again on pop, which doubles the work for nothing.
- Counting the removal as a rotation, which reports a move that never happened.

![Diagram: the pattern in four steps](diagrams/queue-rotation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A queue gives out the oldest"]
 A --> B["A stack needs the newest"]
 B --> C["Rotate to bring it forward"]
 C --> D["Rotate on pop or on push"]
```

</details>
