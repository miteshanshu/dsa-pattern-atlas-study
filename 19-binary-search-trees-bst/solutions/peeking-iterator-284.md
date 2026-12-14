[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 284. Peeking Iterator

## The statement

Given an iterator with `next` and `hasNext`, build one that also has `peek`, which returns the next value without consuming it.

## Hints

1. A peek is the next value seen early, so the iterator has to remember it.
2. One remembered value is enough, because a second peek without a next asks the same question.
3. Every later call has to respect it: `next` hands it back, and `hasNext` counts it.

## The solution

```java
/**
 * 284. Peeking Iterator.
 *
 * <p>A peek is the next value seen without consuming it, so the iterator remembers one value and
 * hands it back on the following next. The remembered value is the whole cost of the feature.</p>
 */
public final class Q284 {

    private final Iterator<Integer> source;
    private Integer held;

    /** Wraps an iterator so that its next value can be seen first. */
    public Q284(Iterator<Integer> source) {
        this.source = source;
    }

    /** Whether a value remains, including the remembered one. */
    public boolean hasNext() {
        return held != null || source.hasNext();
    }

    /** The next value, without consuming it. */
    public int peek() {
        if (held == null) {
            held = source.next();
        }
        return held;
    }

    /** The next value, consumed. */
    public int next() {
        if (held != null) {
            int value = held;
            held = null;
            return value;
        }
        return source.next();
    }
}
```

## What it costs

One reference and one comparison per call. The source is read only when the remembered value is empty, so no value is read twice.

## On the official examples

- The values 1, 2 and 3 answer peek 1, next 1, peek 2, next 2, then next 3, and then nothing remains.
- A single value can be peeked twice and consumed once.
- An empty source reports that nothing remains, without a peek.

## What to watch

- Storing a new value on every peek, which loses the first one.
- Forgetting the remembered value in hasNext, which reports the end one value early.
- Asking the source for a value in next when one is already remembered, which skips it.

## Where to read next

[173](../solutions/binary-search-tree-iterator-173.md) is the iterator this one wraps.

![Diagram: one remembered value](../diagrams/it-solution-284.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Peek with nothing remembered] --> B[Read the source once]
  B --> C[Next hands the remembered value back]
  C --> D[HasNext counts the remembered value]
```

</details>
