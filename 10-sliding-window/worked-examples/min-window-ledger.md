# Min Window Ledger

[Sliding Window](../README.md) | [Repository root](../../README.md)

## The array and the rule

`nums = 1 3 -1 -3 5 3 6 7`, `k = 3`, indices 0 to 7. Each row is one arrival. The deque is listed from front to back, with each value in brackets.

![Diagram: Min Window Ledger](../diagrams/min-window-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["i 0..1: build 0, 1"] --> B
 B["i 2: pop 1 and 0"] --> C
 C["i 3: pop 2"] --> D
 D["i 5: pop 4; i 6: expire 3"] --> E
 E["i 7: append, answer 3"]
```

</details>

[Editable diagram](../diagrams/min-window-ledger.mmd).

- **i 0, value 1.** Deque: 0 [1]. No answer yet.
- **i 1, value 3.** Nothing popped, since 1 is not larger than 3. Deque: 0 [1], 1 [3]. No answer yet.
- **i 2, value -1.** Pop 1 [3] and 0 [1]. Deque: 2 [-1]. Window 0 answer: -1 at index 2.
- **i 3, value -3.** Pop 2 [-1]. Deque: 3 [-3]. Window 1 answer: -3 at index 3.
- **i 4, value 5.** Nothing expires or pops. Deque: 3 [-3], 4 [5]. Window 2 answer: -3 at index 3.
- **i 5, value 3.** Pop 4 [5]. Deque: 3 [-3], 5 [3]. Window 3 answer: -3 at index 3.
- **i 6, value 6.** Expire 3 [-3], since 6 - 3 = 3. Nothing pops. Deque: 5 [3], 6 [6]. Window 4 answer: 3 at index 5.
- **i 7, value 7.** Nothing expires or pops. Deque: 5 [3], 6 [6], 7 [7]. Window 5 answer: 3 at index 5.

## Reading the hard rows

Row 2 is the first double pop. Both stored values are larger than -1 and older, so neither can win again. Row 6 is the only expiry: index 3 was the front for three windows, and it leaves exactly when the window moves past it. That is the step people forget to check.

## Totals

4 pops (2 at row 2, 1 at row 3, 1 at row 5), 1 expiry, and a final deque of 3 indices. 8 = 4 + 1 + 3. The answers are `-1 -3 -3 -3 3 3`.

## The demo

`MonotonicWindowMinDemo` prints one record per window for this array, then the totals `popped=4 expired=1`. Its six step lines match the answer rows above: winners 2, 3, 3, 3, 5, 5.

## Check the ledger yourself

Write the deque after each arrival on paper. Then check three things: the values in brackets never fall from left to right, every index is at least `i - 2`, and the front matches the brute force minimum of the three numbers.

## A second ledger with ties

`nums = 2 2 1 2 2`, `k = 2`.

- **i 0, value 2.** Deque: 0 [2].
- **i 1, value 2.** Equal value, so nothing pops. Deque: 0 [2], 1 [2]. Answer: 2 at index 0.
- **i 2, value 1.** Expire 0, then pop 1 [2]. Deque: 2 [1]. Answer: 1 at index 2.
- **i 3, value 2.** Nothing pops. Deque: 2 [1], 3 [2]. Answer: 1 at index 2.
- **i 4, value 2.** Expire 2, since 4 - 2 = 2. Deque: 3 [2], 4 [2]. Answer: 2 at index 3.

The answers are `2 1 1 2`. Winner indices are 0, 2, 2 and 3.
