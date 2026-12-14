[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: Five Values, Two Reversals

## The script

Both lines start empty with four cells and take `1` to `5`. The stack way runs on the first line and the recursion way on the second, and the two are compared call for call.

## The stack way, step by step

- The line reads `1 2 3 4 5` from front to back.
- The first drain takes `1`, then `2`, `3`, `4` and `5`, pushing each onto the stack. The line is empty and the stack's top is `5`.
- The second drain pops `5` and enqueues it, then `4`, `3`, `2` and `1`. The line reads `5 4 3 2 1`.
- The counters are ten enqueues, five dequeues, five pushes and five pops, with a peak of five.

## The recursion way, step by step

- The outer call takes `1` and calls itself on `2 3 4 5`.
- That call takes `2` and calls itself on `3 4 5`, and so on until the call on the empty line returns at once.
- On the way back the innermost call enqueues `5`, then `4`, `3`, `2` and `1`.
- The counters are the same ten enqueues and five dequeues, and the deepest call is five frames.

## Reading the two columns

Both ways dequeue five times and enqueue ten times, because five values entered at the start and five entered during the reversal. The difference is what holds the values while they wait: the stack way holds them in a second container, and the recursion way holds them in the call frames.

## The two problems, traced

The game problem takes numbers from either end and asks whether the first player can finish level or ahead.

- On `1 5 2`, taking the `2` leaves `1 5`, where the second player takes the `5` and the first is left with `1`. The first player's lead is `2 - 5 + 1`, which is negative, so the answer is false.
- On `1 5 233 7`, the `7` and the `233` are the two big values, and taking the `7` first lets the first player answer the `233` with the `1`, so the lead is positive and the answer is true.

The decoding problem reads one digit or two digits at a time and counts the readings.

- `12` reads as `1` then `2`, or as `12`, so two readings.
- `226` reads as `2 2 6`, `22 6` or `2 26`, so three.
- `06` starts with a zero, which no letter stands for, so zero readings.


![Diagram: five values, two reversals](../diagrams/rv-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Line reads 1 2 3 4 5"]
 A --> B["Five dequeues and five pushes"]
 B --> C["The line reads 5 4 3 2 1"]
```

</details>
