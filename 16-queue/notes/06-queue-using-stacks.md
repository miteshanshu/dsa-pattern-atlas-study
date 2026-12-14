[Queue](../README.md) | [Repository root](../../README.md)

# Queue Using Stacks

## The row and what it asks

Every row so far kept a queue in a container built for it: a block with two indices, a ring, a deque, a heap. This row has only stacks, and a stack is the one container that answers the wrong end. The question is how to get first in, first out out of two containers that are last in, first out.

The answer is two stacks and one rule about when to move values between them. The row's single mapped technique is the Two-Stack Amortised Method, and the word amortised is the whole argument: a single poll can be expensive, but the expense is paid once per value rather than once per call.

## The guide this row creates

The technique had no guide, so this row creates [Two-Stack Amortised Method](../../patterns/two-stack-amortised-method.md): the page, its diagram and a template implementation taken from the row's own engine.

## The two stacks

- The inbox takes every offer, which is a push and costs one step.
- The outbox holds the values that are ready to leave, with the oldest on top.
- A poll reads the outbox, and only when the outbox is empty does the queue turn the whole inbox over into it.
- The turn is a full drain of the inbox, one push per value, which puts the oldest value on top of the outbox.

Nothing is ever moved twice, because a value that has crossed into the outbox stays there until it leaves. That single fact is what makes the expensive poll cheap on average.

## The lesson

The stacks start empty with two cells each.

- Offers of `1`, `2` and `3` push into the inbox, which grows to hold them. The size is three and the outbox is empty.
- The first poll finds the outbox empty, turns the inbox over, and answers `1`. The turn moved three values, so the transfer count is three.
- An offer of `4` pushes into the inbox, which is now empty again.
- A peek answers `2` from the top of the outbox and changes nothing. The size is three: one value in the inbox and two in the outbox.
- The remaining polls answer `2`, `3` and then `4`, and the last of them turns one value over, so the transfer count ends at four.
- The counts are four offers, four polls, one peek and four transfers, with four pushes and four pops in each stack.

Four values, four transfers. Each value crossed the stacks exactly once, which is the amortised statement in numbers.

## What the answer has to keep true

- The order out is the order in, across any number of turns.
- The outbox is turned only when it is empty, because a turn on a partly full outbox would put the newer values on top.
- A poll and a peek refuse on an empty queue rather than answering a sentinel.
- The transfer count never exceeds the offer count, because no value crosses twice.
- The queue agrees with a library deque on hundreds of random scripts, in the tests and in the native harness.

## Where this goes next

The next row turns the trick around: two queues make a stack, and the expensive operation becomes the offer rather than the poll.


![Diagram: two stacks and one rule](../diagrams/06-queue-using-stacks.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Offers go into the inbox"]
 A --> B["A poll turns the inbox over once"]
 B --> C["The outbox serves until it empties"]
```

</details>
