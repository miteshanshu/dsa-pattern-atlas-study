[Stack](../README.md) | [Repository root](../../README.md)

# 225. Implement Stack using Queues

## What the problem asks

Build a class with `push`, `pop`, `top` and `empty` that behaves like a stack and uses only queue operations: push to the back, peek or pop from the front, size, and is empty. At most a hundred calls are made, and every call to `pop` and `top` is valid.

The official contract is at https://leetcode.com/problems/implement-stack-using-queues/ and the example pushes `1`, pushes `2`, asks for the top, pops, and asks whether the stack is empty, which gives `2`, `2` and `false`.

The follow-up asks whether one queue is enough. It is, and the class here is that version.

## Three hints, in order

- A queue can only add at the back and remove at the front, so the newest value has to be walked to the front before it can leave.
- Walking the queue around is a rotation, and one rotation moves every value one place without changing their order.
- A queue of `n` values needs `n - 1` rotations to put the newest value at the front.

## The solution

```java
    public void push(int x) {
        queue.addLast(x);
    }

    public int pop() {
        rotate(queue.size() - 1);
        return queue.removeFirst();
    }

    public int top() {
        rotate(queue.size() - 1);
        int value = queue.removeFirst();
        queue.addLast(value);
        return value;
    }

    public boolean empty() {
        return queue.isEmpty();
    }
```

`push` is a single enqueue. `pop` rotates until the newest value is at the front and removes it. `top` does the same but puts the value back at the back, which restores the order the queue had before the call. `empty` asks the queue.

## Complexity

A push is constant time. A pop and a top are `n - 1` rotations plus one removal, which is linear in the number of values held, so a run of removals is quadratic in the number of pushes. The space is one entry per value.

## Where it goes wrong

- Rotating `n` times instead of `n - 1`, which returns the oldest value instead of the newest.
- Forgetting the put-back in `top`, which removes the value the caller only wanted to read.
- Rotating on an empty queue, which the problem rules out but a defensive version should still guard.
- Adding at the front with a deque method that a queue does not have, which breaks the problem's only rule.

![Diagram: the stack built from one queue](../diagrams/qs-solution-225.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Push enqueues at the back"]
 A --> B["Pop rotates size minus one"]
 B --> C["Take the front"]
 C --> D["Empty asks the queue"]
```

</details>
