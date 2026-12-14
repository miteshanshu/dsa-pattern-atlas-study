[Queue](../README.md) | [Repository root](../../README.md)

# What Each Call Promises

## The shape

`FifoQueue` keeps a bounded ring, a head index and a size, and it answers the four calls with three different kinds of answer: a boolean for an offer, a value for a poll and a peek, and a number for the size. The point of the class is not the storage, which the row before this one already built twice, but the answers.

## The answers, one by one

- An offer answers `true` when the value was taken and `false` when the queue was full. The caller can act on that without inspecting the size first.
- A poll answers the oldest value and removes it. On an empty queue it throws, because there is no value to answer with.
- A peek answers the oldest value and leaves it in place. On an empty queue it throws for the same reason.
- A size answers how many values are waiting, and a capacity answers how many could wait at once. They are different numbers whenever the queue is not full.

## Why a refusal is better than a sentinel

A queue that answers `-1` for an empty poll mixes two different facts into one number: the queue was empty, and the value `-1` was removed. Any caller holding `-1` as real data is then wrong in a way no test can see.

An exception, or a boolean on the offer, keeps the two facts apart. The tests check both: an empty poll must refuse, and a queue that legitimately holds a value the caller chose must answer with it.

## The counting

`FifoStats` reports five numbers rather than one total:

- the offers that were accepted,
- the offers that were refused,
- the polls,
- the peeks,
- the peak size the queue reached.

Splitting accepted offers from refusals is what makes the counts a description of what happened rather than a rough total. A run of ten offers with two refusals is eight values accepted, and a single number of ten would hide the two that never entered.

## What it costs

Every call is constant time. An offer writes one cell and moves the size, a poll moves the head, and a peek reads one cell. The peak is kept as a running maximum, so it costs one comparison per accepted offer and nothing at read time.

## Where it goes wrong

- Returning a sentinel from an empty poll, which cannot be told apart from real data.
- Growing the block on a refused offer, which silently turns a bounded queue into an unbounded one.
- Counting refused offers as accepted ones, which reports values that never entered.
- Reading the capacity as the size, which reports a full queue as soon as it is created.
- Forgetting that a peek is not a poll, so the value is removed twice or never.
- Letting the size drift from the head, so the ring wraps onto a cell that still holds a waiting value.


![Diagram: the contract in three answers](../diagrams/fifo-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["An offer answers taken or refused"]
 A --> B["A poll answers the oldest value"]
 B --> C["An empty queue refuses both"]
```

</details>
