# Implement Queue using Stacks

Easy | LeetCode 232 | [Official statement](https://leetcode.com/problems/implement-queue-using-stacks/)

## Contract

Implement FIFO queue push, pop, peek and empty using stack operations. The official statement guarantees valid pop/peek calls and asks in its follow-up for amortised constant time. The repository adapter supplies those exact operation names.

## Pattern recognition

One stack stores new arrivals and another stores the next removals in reverse arrival order. A bulk reversal is useful only when it is not repeated for the same items.

## Straightforward baseline

A costly design can move all stored values on every insertion or removal, giving linear work per operation. The lazy two-stack design delays movement until the outgoing stack is empty.

## Hints in increasing detail

1. Which end of a stack is accessible?

2. Reversing the incoming stack puts the oldest arrival on top of another stack.

3. Do that transfer only when outgoing is empty, never above older outgoing items.

## Original solution

Push new values on incoming. Before pop or peek, transfer incoming into outgoing only if outgoing is empty. Pop or inspect outgoing. empty checks both stacks. MyQueue delegates push to add and pop to remove.

## Why it is correct

Outgoing contains older queued items in removal order. Incoming contains newer items. As long as outgoing is nonempty, its top must be next. Once it empties, reversing all incoming items exposes the oldest remaining arrival.

## Dry run

Push 10 and 20. peek transfers both and returns 10. Push 30 without disturbing outgoing. pop returns 10, then 20. Only then does the next operation transfer 30. Repeated peeks do not repeat the first transfer.

## Java implementation

```java
  public static final class TwoStackQueue {
    private final Deque<Integer> incoming = new ArrayDeque<>();
    private final Deque<Integer> outgoing = new ArrayDeque<>();
    private long transfers;

    public void add(int value) {
      incoming.push(value);
    }

    public int remove() {
      ensureOutgoing();
      return outgoing.pop();
    }

    public int peek() {
      ensureOutgoing();
      return outgoing.peek();
    }

    public boolean isEmpty() {
      return incoming.isEmpty() && outgoing.isEmpty();
    }

    public long transfers() {
      return transfers;
    }

    private void ensureOutgoing() {
      if (outgoing.isEmpty()) {
        while (!incoming.isEmpty()) {
          outgoing.push(incoming.pop());
          transfers++;
        }
      }
      if (outgoing.isEmpty()) throw new NoSuchElementException("empty queue");
    }
  }
```

The [complete implementation](../02-time-and-space-complexity/src/main/java/atlas/complexity/AmortisedPatterns.java) includes all imports, validation and helpers. This is an excerpt, not a standalone class.

### Judge-style repository adapter

```java
  public static final class MyQueue {
    private final AmortisedPatterns.TwoStackQueue queue = new AmortisedPatterns.TwoStackQueue();

    public void push(int value) {
      queue.add(value);
    }

    public int pop() {
      return queue.remove();
    }

    public int peek() {
      return queue.peek();
    }

    public boolean empty() {
      return queue.isEmpty();
    }
  }
```

[Complete adapters](../02-time-and-space-complexity/src/main/java/atlas/complexity/PracticeAdapters.java) are compiled and tested within this repository. They delegate to the implementation above. An isolated judge submission must also include those algorithm/helper bodies and use the judge's required class name; the adapter alone is not a self-contained submission.

## Complexity and tradeoffs

An individual transfer-triggering operation can be Theta(q) for q pending items. Across m operations from empty state, every item crosses at most once, yielding O(m) total stack actions. ArrayDeque stack operations are themselves amortised constant-time. Retained capacity is O(q_peak), even after the logical queue shrinks.

## Boundaries and failure modes

The library throws NoSuchElementException on empty pop/peek, although the judge promises valid calls. Tests compare long seeded mixed sequences with ArrayDeque FIFO behaviour and verify the transfer count never exceeds insertions. This amortised guarantee does not promise strict per-operation latency.

## Run the checks

`mvn -pl 02-time-and-space-complexity -am test` runs the compiled implementations, judge-style adapters, boundary cases and independent oracles. [JUnit source](../02-time-and-space-complexity/src/test/java/atlas/complexity/ComplexityPatternsTest.java).

## Sources

Problem identity, difficulty and contract were checked against the official statement and question metadata on 22 November 2026. See topic-scoped reference checks.

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
