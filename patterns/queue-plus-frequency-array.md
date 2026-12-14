[Patterns](../README.md) | [Repository root](../README.md)

# Queue + Frequency Array

## Central idea and why it works

A stream asks a question about everything seen so far, and the answer changes with every new value. One structure cannot hold both halves of that: the counts need random access by value, and the order of arrivals needs a line.

So keep two structures and let each do one job:

- A frequency array counts every value that has arrived, in one slot per value.
- A line holds the values in arrival order, including the ones that have already repeated.
- After each arrival, trim the front of the line while its count is above one, because a value that has repeated can never be the answer again.
- The front of the line is then the oldest value that has appeared exactly once, which is the answer.
- When the line is empty, nothing has appeared exactly once, and the answer is a marker such as `#`.

The trimming is what keeps the two structures honest. The array knows a value has repeated, and the line is where that fact removes it.

## Why trimming the front is enough

A repeated value sitting in the middle of the line is not in the way, because it will be trimmed when it reaches the front. And a value can only stop being unique by repeating, which raises its count and marks it for trimming at the front.

So one pass over the front after each arrival is enough, and the work never needs a scan of the whole line.

## Complexity and when to choose it

Each arrival costs one bump in the array and one enqueue. Each character is dequeued at most once over the whole stream, so the total trimming cost over `n` arrivals is at most `n` dequeues. That makes the whole stream linear, with `O(n)` time and `O(alphabet)` space for the counts plus the line's length for the arrivals.

Choose it when a stream asks for the first value that is still unique, or the first value that has repeated, or the count of distinct values so far. Choose a plain array scan when the whole input is available at once and the answer is needed only at the end, because a recount per step is quadratic.

## Template implementation

The row's engine: bump the count, enqueue the arrival, then trim the front while its count is above one.

```java
    public char feed(char value) {
        table.bump(value);
        line.enqueue(value);
        fed++;
        while (!line.isEmpty() && table.count(line.front()) > 1) {
            line.dequeue();
        }
        return line.isEmpty() ? '#' : line.front();
    }
```

## Where it goes wrong

- Trimming only one value per arrival, which leaves a second repeated value at the front.
- Dropping a value from the line when its count first rises, without checking whether it is at the front, which loses an answer that was still valid.
- Answering the front without trimming first, which reports a value that has already repeated.
- Forgetting the empty case, so a stream where everything repeats returns a stale character.
- Resetting the counts between arrivals, which turns the linear pass into a recount per step.
- Using a map for a small fixed alphabet, which costs more than an array of twenty-six slots.

![Diagram: count, then trim](diagrams/queue-plus-frequency-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A count table"]
 A --> B["A line of arrivals"]
 B --> C["Trim then answer"]
```

</details>
