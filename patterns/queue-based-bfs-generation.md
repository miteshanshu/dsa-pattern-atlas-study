[Patterns](../README.md) | [Repository root](../README.md)

# Queue-Based BFS Generation

## Central idea and why it works

A queue hands out values in the order they arrived, so if every value taken appends its own children to the back, the values come out level by level: the seed first, then its children, then their children. That is breadth-first order, and it turns a queue into a generator rather than a search.

The rules:

- Seed the line with the smallest value, which is the root of the whole family.
- Take one value at a time and write it down before generating anything from it.
- Append every child of that value at the back, so the children wait behind everything already in the line.
- Stop when the count is reached, not when the line is empty, because the line always holds the next level.
- Keep the line holding one level plus the next, which is why its size stays small.

## Complexity and when to choose it

Every value is enqueued once and dequeued once, so generating `n` values costs `n` dequeues and about `2n` enqueues, which is linear. The line holds at most one level plus the level being built, so the space is proportional to the widest level rather than to `n`.

Choose it when the values have a natural family tree, such as binary strings, lock states or word ladders, and the answer is the values in breadth-first order. Choose a plain loop when the values can be counted out directly, because a loop needs no line at all.

## Template implementation

The row's engine: seed the line, then take one value and append its two children until the count is reached.

```java
    public List<String> generate(int count) {
        if (count < 1) {
            throw new IllegalArgumentException("count must be at least one");
        }
        line.enqueue("1");
        while (produced.size() < count) {
            String value = line.dequeue();
            produced.add(value);
            line.enqueue(value + "0");
            line.enqueue(value + "1");
        }
        return List.copyOf(produced);
    }
```

## Where it goes wrong

- Writing a value down after generating its children, which mixes the levels.
- Appending children at the front, which turns the order into a depth-first walk.
- Stopping when the line empties, which never happens while children keep being added.
- Generating children for values beyond the count, which leaves the line larger than it needs to be.
- Forgetting the seed, which produces nothing at all.
- Using the line when a loop would do, which adds a container for no gain.

![Diagram: the pattern in three steps](diagrams/queue-based-bfs-generation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One seed value"]
 A --> B["Children appended behind"]
 B --> C["Answers in level order"]
```

</details>
