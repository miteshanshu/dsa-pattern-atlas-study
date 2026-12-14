[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: Three Values, One Turn

## The script

Both stacks start empty with two cells each. The script is: offer `1`, `2`, `3`, poll, offer `4`, peek, then poll until the queue is empty.

## Call by call

- Offer `1`, `2`, `3`. Each is a push into the inbox, which grows from two cells to four. The outbox is untouched. Size three.
- Poll. The outbox is empty, so the queue turns the inbox over: `3` goes first, then `2`, then `1`, which leaves `1` on top of the outbox. The poll answers `1`, and the transfer count is three. Size two.
- Offer `4`. It pushes into the inbox, which is empty. Size three: one in the inbox and two in the outbox.
- Peek. It answers `2` from the top of the outbox and changes nothing. Size three.
- Poll. It answers `2`. Size two.
- Poll. It answers `3`, and the outbox is empty. Size one, all in the inbox.
- Poll. The outbox is empty, so the queue turns the inbox over, which is a single value, and answers `4`. The transfer count is four. The queue is empty.

## What the counters say

- Four offers and four polls.
- One peek.
- Four transfers, which is one per value, so no value crossed twice.
- The inbox reports four pushes, four pops and a peak of three.
- The outbox reports four pushes, four pops, one peek and a peak of three.

## Reading the two stacks at the end

Both stacks are empty, and the four values came out as `1`, `2`, `3`, `4`. The blocks held them in two different orders on the way, and neither order was the queue's order: the inbox held them newest first and the outbox held them oldest first.

## The two problems, traced

The word check is asked whether `aabcbc` can be reduced to nothing by removing `abc` wherever it appears.

- Push `a`, `a`, `b`. The top three are not `abc`, so nothing is removed.
- Push `c`. The top three are `abc`, so they come off and the stack is back to `a`.
- Push `b`, then `c`, and the top three are `abc` again, so the stack empties. The answer is true.

The string length problem removes `AB` or `CD` instead, and asks for what is left of `ABFCACDB`.

- `A` and `B` pair off and leave `F`, then `C` and `A` do not pair, so `A` stays.
- `C` and `D` pair off, and `B` is left on the stack.
- What remains is `F` and `C`, so the answer is `2`.


![Diagram: the lesson in three steps](../diagrams/tq-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Offer 1, 2, 3 into the inbox"]
 A --> B["The first poll moves three values"]
 B --> C["Offer 4 and poll the rest"]
```

</details>
