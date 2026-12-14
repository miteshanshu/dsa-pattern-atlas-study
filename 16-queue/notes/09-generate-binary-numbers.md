[Queue](../README.md) | [Repository root](../../README.md)

# Generate Binary Numbers

## The row and what it asks

Every row so far used the queue to hold values that were already there. This row uses it to make values: the binary numbers from `1` upwards, in order, without ever converting an integer.

The trick is that a binary string's children are its own text with `0` or `1` added, and a queue hands values out in the order they arrived. So the seed `1` produces `10` and `11`, `10` produces `100` and `101`, and the line keeps the answers coming out level by level, which is exactly numeric order.

## The guide this row creates

The technique had no guide, so this row creates [Queue-Based BFS Generation](../../patterns/queue-based-bfs-generation.md): the page, its diagram and a template implementation taken from the row's own generator.

## The one rule

- The line starts with `1`, which is the only one-digit binary number.
- Each value taken is written down as the next answer, and then its two children are appended at the back.
- The children are always longer, so they sort after everything already in the line, which is why the answers stay in order.
- The loop stops when the count is reached, and the line still holds the next level, which is why it is never empty.

## The lesson

The line starts empty with two cells and is asked for six numbers.

- The seed `1` goes in, and the first dequeue writes `1` and appends `10` and `11`.
- The next two dequeues write `10` and `11` and append `100`, `101`, `110` and `111`.
- Three more dequeues write `100`, `101` and `110`, which is six answers, and the loop stops with seven values still waiting.
- The counters read six produced, thirteen enqueues, six dequeues and a peak of seven, which is one seed plus two children for each of six values.

The straight loop over the integers writes the same six strings, which is the check the tests and the harness make.

## What the answer has to keep true

- The answers are in numeric order, and each one is a valid binary string starting with `1`.
- Every answer's parent, its text without the last digit, is an earlier answer.
- The count is honoured exactly, and the line keeps the next level rather than being emptied.
- A count below one is refused rather than answered with an empty list.
- The generator agrees with the integer conversions on hundreds of counts, in the tests and in the native harness.

## Where this goes next

The next row keeps the line and adds a frequency array: the first character in a stream that has not repeated is the front of a line that is trimmed from the front while its count is above one.


![Diagram: one seed, two children each](../diagrams/09-generate-binary-numbers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The line starts with 1"]
 A --> B["Each value taken appends its children"]
 B --> C["The answers come out in order"]
```

</details>
