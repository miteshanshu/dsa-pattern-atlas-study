[Queue](../README.md) | [Repository root](../../README.md)

# 622. Design Circular Queue

## What the problem asks

A class keeps `k` cells and answers six calls: enqueue at the back, dequeue from the front, the front value, the rear value, empty and full. The front and the rear answer `-1` when the queue is empty.

The official contract is at https://leetcode.com/problems/design-circular-queue/ and its example takes `1`, `2` and `3` into three cells, refuses `4`, answers `3` as the rear, reports full, dequeues, takes `4` and answers `4` as the rear.

## Three hints, in order

- The values must not shift, so a poll moves an index rather than the values.
- Two indices alone cannot tell full from empty, so keep the size as well.
- The rear is the cell before the tail, and the tail is the head plus the size, both taken modulo `k`.

## The solution

```java
    public boolean enQueue(int value) {
        if (isFull()) {
            return false;
        }
        values[(head + size) % values.length] = value;
        size++;
        return true;
    }
```

The offer writes at `(head + size) % k`, which is the tail without keeping a tail field, and the size is the only state that moves.

```java
    public int Rear() {
        return isEmpty() ? -1 : values[(head + size - 1) % values.length];
    }
```

The rear is one cell behind the tail, and the tail is `head + size`, so the whole expression is `(head + size - 1) % k`. On an empty queue the answer is `-1` before the arithmetic is reached, which is why the emptiness test comes first.

## What it costs

- Every call is constant time: one write, one read, or one modulo.
- The space is `k` integers, whatever the queue holds.
- A full queue refuses an offer, and a dequeue frees one cell for the next offer.

## What the tests check

- The full official example, call by call.
- Sixty random scripts of fifty calls against a plain list, checking every answer including the two `-1` cases.

![Diagram: a head, a size and a rear](../diagrams/ri-solution-622.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keep a head and a size"]
 A --> B["The rear is the cell before the tail"]
 B --> C["A full queue refuses"]
```

</details>
