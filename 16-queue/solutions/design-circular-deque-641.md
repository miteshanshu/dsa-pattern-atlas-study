[Queue](../README.md) | [Repository root](../../README.md)

# 641. Design Circular Deque

## What the problem asks

A class keeps `k` cells and answers nine calls: insert at the front, insert at the back, delete at the front, delete at the back, the front value, the rear value, empty and full. The front and the rear answer `-1` when the deque is empty, and both inserts answer `false` when it is full.

The official contract is at https://leetcode.com/problems/design-circular-deque/ and its example takes `1` and `2` at the back and `3` at the front into three cells, refuses `4` at the front, answers `2` as the rear, reports full, deletes the rear, takes `4` at the front and answers `4` as the front. The official output for those ten calls is `null, true, true, true, false, 2, true, true, true, 4`.

## Three hints, in order

- Both ends have to be cheap, so a value must not shift and an index must move instead.
- The front insert has to move the head back before it writes, and the back insert has to write at the free cell before the size grows.
- Two indices alone cannot tell full from empty, so keep the size and let the tail be `(head + size) % k` without storing it.

## The solution

```java
    public boolean insertFront(int value) {
        if (isFull()) {
            return false;
        }
        head = (head - 1 + values.length) % values.length;
        values[head] = value;
        size++;
        return true;
    }
```

The head moves back first, because the cell it lands on is the only cell that can take the value without overwriting the front.

```java
    public boolean insertLast(int value) {
        if (isFull()) {
            return false;
        }
        values[(head + size) % values.length] = value;
        size++;
        return true;
    }
```

The back insert writes at `(head + size) % k`, which is the tail without a tail field, and the size is the only state that moves. A delete at the back then costs nothing but the size, because the back value is the cell at `(head + size - 1) % k`.

## What it costs

- Every call is constant time: one write, one read, or one modulo.
- The space is `k` integers, whatever the deque holds.
- A full deque refuses an insert at either end, and a delete at either end frees one cell.

## What the tests check

- The official example, call by call, against the published output.
- A second script that fills from both ends, refuses a write while full, frees the back, inserts at the front and reads the rear.
- Sixty random scripts of sixty calls against a plain deque, checking every answer including the two `-1` cases.


![Diagram: a head, a size and both ends](../diagrams/dq-solution-641.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keep a head and a size"]
 A --> B["insertFront moves the head back"]
 B --> C["Both inserts refuse when full"]
```

</details>
