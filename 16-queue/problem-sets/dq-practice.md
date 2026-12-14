[Queue](../README.md) | [Repository root](../../README.md)

# Practice: The Deque as a Class and a Ticket Line

## How these were chosen

Both problems are free on LeetCode, neither had been used in either repository, and both are answered by a deque whose ends are used in different ways: one asks for the circular deque itself as a class, and one replays a line where a buyer who is not finished goes to the back.

## 641. Design Circular Deque

The class keeps `k` cells and answers nine calls: insert at the front, insert at the back, delete at the front, delete at the back, the front value, the rear value, empty and full. The two value calls answer `-1` when the deque is empty, and both inserts answer whether the value was taken.

- The official example takes `1` and `2` at the back and `3` at the front into three cells, refuses `4` at the front, answers `2` as the rear, reports full, deletes the rear, takes `4` at the front and answers `4` as the front.
- A front insert moves the head back before it writes, and a back insert writes at `(head + size) % k` before it moves anything, which is the same asymmetry the row's engine has.
- A delete at the back needs no index arithmetic at all, because the back value is found from the size rather than from a stored tail.

Read the solution: [641. Design Circular Deque](../solutions/design-circular-deque-641.md).

## 2073. Time Needed to Buy Tickets

People stand in a line, each wants a number of tickets, one ticket takes one second, and a person who still wants more goes to the back. The question is when the person at position `k` finishes.

- The official examples answer `6` for `2`, `3`, `2` with `k` at two, and `8` for `5`, `1`, `1`, `1` with `k` at zero.
- A deque of positions replays it exactly: take the front, count a second, drop one ticket, and send the person to the back unless they are done.
- The line is used at both ends, which is what makes it a deque problem rather than an array problem: the front is served and the back is where a survivor returns.

Read the solution: [2073. Time Needed to Buy Tickets](../solutions/time-needed-to-buy-tickets-2073.md).

## How to work them

Write the index expressions first and check them on paper: the cell one behind the head, the cell one behind the tail, and the cell at head plus size. Then run the official examples before the random cases. For 641, say where the head and the size are after every call. For 2073, write the line out after each second for the first official example, including the moment a finished buyer leaves.


![Diagram: two problems, two uses of the ends](../diagrams/dq-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["641 is a deque as a class"]
 A --> B["2073 queues the ticket holders"]
 B --> C["Both read from either end"]
```

</details>
