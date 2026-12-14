[Stack](../README.md) | [Repository root](../../README.md)

# The contract of push, pop and peek

## Three calls, one end

A stack has one end that changes, and all three calls work on it. Push writes at the top, pop reads the top and then moves the top down, and peek reads the top and stops. Nothing else in the structure is reachable from the outside, which is what makes the three calls short enough to describe completely.

That completeness is worth stating plainly, because most structures cannot be described this way. An array needs an index and a range, a queue needs two ends, and a map needs a key. A stack needs nothing but the top.

![Diagram: What each call promises](../diagrams/ls-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["What each call promises"]
 A --> B["Push returns nothing"]
 B --> C["Pop returns the top and removes it"]
 C --> D["Peek returns the top and keeps it"]
 D --> E["Empty has no top"]
 E --> F["Guard the empty case"]
```

</details>

## Push changes the size and answers nothing

A push is the only call that adds. It writes the new value at the top and increases the size by one, and it has no return value because there is nothing it could usefully say: the value it just stored is already in the caller's hand.

The compiled stack writes the node's link and the head, which is two writes, and the row counts both. An array stack would count one write, which is the difference the previous row measured.

## Pop changes the size and answers the old top

A pop reads the top value, moves the top to what was underneath it, and decreases the size by one. The value it returns is the value that was on the top before the call, which is why the same value is never returned twice.

The read and the write are both necessary and neither is avoidable. A pop that read the value without moving the top would return the same value forever, and a pop that moved the top without reading would lose the value.

## Peek changes nothing

A peek reads the top value and returns it. The size is the same after the call as before it, the contents are the same, and calling it again answers the same value.

Peek exists because the alternative is a pop and a push back, which is two writes and a window in which the stack is missing a value. Every place in this chapter that needs to compare a new value with the value on top uses a peek.

## Empty has no top

The three calls are total only while the stack holds something. On an empty stack a push still works, because a push adds rather than reads, but a pop and a peek have nothing to answer.

There are two honest ways to handle that, and the row writes both.

- Refuse the call. The compiled stack throws an exception, and the caller is expected to check the size first. This is the form to use when a pop on an empty stack is a bug in the caller.
- Answer a sentinel. The script replay checks the size and records none, and the script continues. This is the form to use when the sequence of calls is data that may be wrong, as it is in a script or in a stream of input.

The form that is never honest is answering a value that was never pushed, which is what a stack that reads a slot past its size does.

## Where the guard belongs

The guard belongs where the empty case is known to be possible, and nowhere else. A solution that pops inside a loop guarded by a size check does not need a second check inside the pop, and a solution that pops on the strength of an input promise does not need a check at all.

The practice problems show both. The star in 2390 is promised to always have a letter to remove, so the pop is unguarded. The first letter of 1544 has nothing above it to compare with, so the guard is a size check before the top is read.

## What the tests check

- Push then peek twice answers the same value twice and leaves the size at two.
- Pop returns the values in the reverse of the push order.
- Pop and peek on an empty stack both throw.
- The guarded form answers the fallback instead of throwing.
- The script replay's answers match a library deque on the lesson and on three hundred random scripts.
