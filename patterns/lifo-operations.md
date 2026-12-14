# LIFO Operations

[Stack](../15-stack/README.md) | [Main lesson](../15-stack/notes/02-push-pop-and-peek.md) | [Root](../README.md)

## Central idea and why it works

A last in first out structure keeps one end that changes and three calls that work on it. Push adds at that end, pop removes from it and hands the value back, and peek reads it without changing anything. The rule the three calls produce is that the value pushed most recently is the value that comes back first, and every use of a stack in this repository is that rule applied to a different question about when to pop.

The reason the structure is worth having is what it refuses. The second value from the top is not reachable without removing the top, the bottom is not reachable without emptying the stack, and nothing inside can be reordered. That refusal is what makes the top cheap to read and cheap to change, and it is why a stack answers the questions that only ever need the most recent thing.

![Diagram: Push, pop and peek](diagrams/lifo-operations.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Push, pop and peek"]
 A --> B["One end changes"]
 B --> C["Last in, first out"]
 C --> D["A guard for the empty case"]
 D --> E["Constant time each"]
```

</details>

## Recognition and preconditions

Use these three calls when the question is about the most recent thing that has not been dealt with: an opener waiting for its closer, a value waiting for a larger one, a directory waiting to be closed by a double period, a character waiting for its cancelling neighbour.

- The work has to happen at one end. If the question needs both ends, the structure is a deque, and if it needs the oldest thing it is a queue.
- The empty case has to be decided before the loop is written: throw, answer a sentinel, or guard with a size check.
- A peek has to be followed by the pop it decided, on the same state of the stack, or the decision is made about a value that is no longer on top.
- The answer usually needs the stack read from the bottom to the top at the end, which is a reversal of the pop order.

## Template implementation

The template is the chain stack's three calls from this chapter. The counters are this repository's, and the guard is the throwing form.

```java
    @Override
    public void push(int value) {
        head = new Node(value, head);
        writes += 2;
        size++;
    }

    @Override
    public int pop() {
        if (size == 0) {
            throw new IllegalStateException("pop from an empty stack");
        }
        int value = head.value;
        reads++;
        head = head.next;
        writes++;
        size--;
        return value;
    }

    @Override
    public int peek() {
        if (size == 0) {
            throw new IllegalStateException("peek at an empty stack");
        }
        reads++;
        return head.value;
    }
```

## Complexity and when to choose it

Each of the three calls is constant time and does not depend on how many values are held: two writes to push on a chain, one write to pop, one read to peek. On an array the same calls are one write each until the block fills, and then a growth copies every value held.

Choose the calls whenever the rule is about the most recent value. Choose an array stack when the stack is built once and read in order, and a chain stack when a copy at a growth is unacceptable or the depth is unknown.

## Where it goes wrong

- Popping or peeking an empty stack without deciding what that means, which either crashes or answers a value that was never pushed.
- Peeking to compare and then popping a different value, which happens when the stack changed between the two calls.
- Reading the stack from the top when the answer needs the bottom to the top, which reverses the answer.
- Popping everything to reach a value deeper in the stack and forgetting to push back what was removed.
- Counting a peek as a removal, which loses the value that was being compared.
