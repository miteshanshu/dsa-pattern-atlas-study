[Queue](../README.md) | [Repository root](../../README.md)

# Practice: Two Reads of the Top

## What the two problems ask

- 636, Exclusive Time of Functions, gives a log of function starts and ends on one thread and asks for the time each function spent running with nothing else on top of it.
- 1957, Delete Characters to Make Fancy String, asks for the shortest string with no three equal letters in a row.

Both are stack problems in disguise, and both look only at the top of what has been kept so far.

## Why they belong to this row

- In 636 the open function calls form a stack, and a log line only ever touches the top frame: a start opens a new one, an end closes the current one.
- In 1957 the survivors form a block whose last two cells decide whether the next letter is kept.
- Neither needs a search, a second pass or a map, which is the same shape as the rotation: one container and one rule about its end.

## How to approach 636

- Walk the log in order and keep the id of every open frame on a stack.
- Between two log lines, the function on top of the stack was the one running, so the gap belongs to it.
- A start adds the gap to the frame below and opens a new frame; an end adds the gap plus one, because the end timestamp counts as a full unit, and closes the frame.
- The answer is one number per function id, summed over every call it made.

## How to approach 1957

- Read the string once and keep the letters that survive.
- A letter is refused only when the last two kept letters are both equal to it, because that would make three in a row.
- Everything else is kept, and the kept block at the end is the answer.

## What the tests check

- All official examples of both problems.
- Random scripts against a plain stack, and random strings against a slow removal for 1957.
- Random log sequences against an interval model that computes each frame's own length by subtracting its children's.

## What to say about the cost

- 636 is one pass over the log with one push and one pop per line, so linear in the number of lines.
- 1957 is one pass over the string with one append per kept letter, so linear in its length.
- Neither uses more space than the deepest nesting, or the longest run of survivors.


![Diagram: two reductions, one accounting](../diagrams/rs-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["636 keeps open frames"]
 A --> B["1957 keeps survivors"]
 B --> C["Both read only the top"]
```

</details>
