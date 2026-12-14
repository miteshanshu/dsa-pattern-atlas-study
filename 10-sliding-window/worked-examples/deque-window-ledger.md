# Deque Window Ledger

[Sliding Window](../README.md) | [Repository root](../../README.md)

## The array and the rule

`nums = 1 3 -1 -3 5 3 6 7`, `k = 3`, indices 0 to 7. Each row below is one arrival. The deque is listed from front to back, and the value in brackets is what that index holds.

![Diagram: Deque Window Ledger](../diagrams/deque-window-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["i 0..3: build 1, 2, 3 deque"] --> B
 B["i 4: expire 1, pop 3 and 2"] --> C
 C["i 5: append 5 behind 4"] --> D
 D["i 6: pop 5 and 4"] --> E
 E["i 7: pop 6, answer 7"]
```

</details>

[Editable diagram](../diagrams/deque-window-ledger.mmd).

Row by row, with the deque written front to back and each value in brackets:

- **i 0, value 1.** Nothing expires, nothing is popped. Deque: 0 [1]. No answer yet.
- **i 1, value 3.** Nothing expires. Pop 0 [1]. Deque: 1 [3]. No answer yet.
- **i 2, value -1.** Nothing expires or pops. Deque: 1 [3], 2 [-1]. Window 0 answer: 3 at index 1.
- **i 3, value -3.** Nothing expires or pops. Deque: 1 [3], 2 [-1], 3 [-3]. Window 1 answer: 3 at index 1.
- **i 4, value 5.** Expire 1 [3]. Pop 3 [-3] and 2 [-1]. Deque: 4 [5]. Window 2 answer: 5 at index 4.
- **i 5, value 3.** Nothing expires or pops. Deque: 4 [5], 5 [3]. Window 3 answer: 5 at index 4.
- **i 6, value 6.** Nothing expires. Pop 5 [3] and 4 [5]. Deque: 6 [6]. Window 4 answer: 6 at index 6.
- **i 7, value 7.** Nothing expires. Pop 6 [6]. Deque: 7 [7]. Window 5 answer: 7 at index 7.

## Reading the hard rows

Row 1 is the first pop. Index 0 holds 1, index 1 holds 3, and 3 is later and larger, so 1 can never win. Row 3 shows a full deque: three indices, values 3, -1, -3, strictly falling. That is as long as the deque can get with `k = 3`.

Row 4 is the only expiry. The front is index 1 and `4 - 3 = 1`, so it leaves. Then the new value 5 is larger than the remaining two entries, and both are popped. One arrival removed three indices. That is fine, because each of them was appended once.

Row 5 keeps 5 in front and appends 3 behind it. Index 5 might matter later, once 5 leaves the window. Row 6 shows it does not: 6 pops both.

## Totals

Pops: row 1 has one, row 4 has two, row 6 has two, row 7 has one. That is six. Expiries: one, at row 4. The real trace reports pops of 1, 0, 2, 0, 2 and 1 for the six windows, and the single expiry sits on window 2. The first pop happens before the first window finishes, so it is charged to window 0.

## The demo

`MonotonicWindowDemo` prints the same facts window by window: start, winner index, maximum, pops, expiries and the deque. The six winner indices are 1, 1, 4, 4, 6 and 7. If my ledger and the program ever disagree, the program is the one with a test, and I fix the ledger.

## Check the ledger yourself

Cover the deque and answer parts of each bullet and run rows 4 to 7 on paper. If the deque after row 4 is not just index 4, check whether the earlier values were popped with a strict comparison. Then repeat with `k = 2` and see where the first expiry lands.

## A second ledger with ties

Run `2 2 1 2 2` with `k = 2`. The answers are `2 2 2 2`.

- **i 0, value 2.** Deque: 0 [2]. No answer yet.
- **i 1, value 2.** Equal to the tail, so nothing is popped. Deque: 0 [2], 1 [2]. Window 0 answer: 2 at index 0.
- **i 2, value 1.** Expire 0, since `2 - 2 = 0`. Deque: 1 [2], 2 [1]. Window 1 answer: 2 at index 1.
- **i 3, value 2.** Expire 1, since `3 - 2 = 1`. Pop 2 [1]. Deque: 3 [2]. Window 2 answer: 2 at index 3.
- **i 4, value 2.** Nothing expires, and the equal 3 is kept. Deque: 3 [2], 4 [2]. Window 3 answer: 2 at index 3.

The totals are one pop and two expiries, and the check `5 = 1 + 2 + 2` holds because the final deque has two indices. Row i 2 shows that expiry can happen at the same step as an append. Row i 4 shows the earlier of two equal values staying in front.
