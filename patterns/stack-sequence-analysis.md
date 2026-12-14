# Charge stack transfers over the whole queue sequence

## Central idea

Store incoming items on one stack and ready-to-remove items on another. Transfer incoming items only when the outgoing stack is empty.

## Why it works

A transfer reverses insertion order, putting the oldest queued item on top. Each inserted item crosses from incoming to outgoing at most once before removal.

## Recognition clues

An expensive loop pops many items, but those items cannot be popped again from the same lifecycle stage without new insertions paying for them.

## Preconditions

The stacks are private and no operation moves items back into incoming. The FIFO proof depends on leaving existing outgoing items ahead of newer incoming ones.

## Typical problem types

Queues built from stacks, multipop sequence reasoning and a foundation for monotonic-stack amortised proofs.

## Template implementation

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

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/AmortisedPatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

Add 10 and 20. The first peek transfers both, exposing 10. Add 30 while outgoing still has 10 and 20. Remove 10 then 20; only now transfer 30.

## Step-by-step dry run

Transfer count moves from 0 to 2 on the first peek, stays 2 across repeated peeks and two removals, then becomes 3 when 30 is needed. Every added item crosses once.

## Pattern-specific diagram

![Diagram: stack sequence analysis](diagrams/stack-sequence-analysis.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["incoming top: 20,10"] --> B["transfer only if outgoing empty"]
 B --> C["outgoing top: 10,20"]
 C --> D["add 30 to incoming; keep<br/>outgoing order"]
 D --> E["remove 10,20; then transfer 30"]
```

</details>

[Editable source](diagrams/stack-sequence-analysis.mmd).

## Complexity

For m queue operations from empty state, total stack pushes/pops are O(m). A single transfer-triggering peek or remove may take Theta(q) for q pending items. ArrayDeque stack operations themselves have amortised constant cost, so total remains O(m). Retained capacity is O(q_peak), not necessarily current queue size after draining.

## Common variants

With abstract constant-cost stacks, potential 2*incoming.size pays for the two stack actions per moved item. With ArrayDeque, also account for its geometric backing-array expansions.

## Common mistakes

Transferring on every peek, moving incoming above old outgoing items, or calling amortised analysis a random-input average.

## Failure conditions

Empty peek/remove throw NoSuchElementException. A strict worst-case latency requirement is not met by this bulk-transfer implementation.

## Alternative patterns

Use ArrayDeque directly for ordinary production FIFO behaviour. Use a different real-time queue design if the contract needs a strict per-operation bound.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/implement-queue-using-stacks.md).

## Related patterns

[Related reasoning guide](dynamic-array-expansion.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)
